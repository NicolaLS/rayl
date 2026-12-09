import CoreImage.CIFilterBuiltins
import SwiftUI
import Shared

private func raylShellStage(_ value: String) -> NativeShellStage {
    switch value {
    case "tabs": return .tabs
    case "onboarding", "problem": return .onboarding
    default: return .loading
    }
}

private func makeRaylShellAdapter(_ experience: RaylIosExperience) -> NativeShellAdapter {
    NativeShellAdapter(
        initialStage: { raylShellStage(experience.stage()) },
        initialSelectedTab: experience.selectedTab,
        selectTab: { experience.selectTab(tab: $0) },
        observeStage: { observer in
            experience.observeStage { observer.send(raylShellStage($0)) }
        },
        observeSelectedTab: { observer in
            experience.observeSelectedTab(onChange: observer.send)
        },
        observeTheme: { observer in
            experience.observeTheme(onChange: observer.send)
        },
        observeTabTitles: { observer in
            experience.observeTabTitles(onChange: observer.send)
        },
        nativeScanView: {
            AnyView(NativePaymentScanView(
                controller: experience.scanController(),
                recentController: experience.recentController()
            ))
        },
        nativeHubView: {
            AnyView(NativePaymentHubView(controller: experience.hubController()))
        },
        nativeSettingsView: {
            AnyView(
                NativeSettingsView(
                    controller: experience.settingsController(),
                    // Back from adding a card returns to Wallets with Add a card open.
                    openedOnAppear: experience.cardsController().reopensAddCard()
                        ? AnyView(NativeWalletCardsAddAgain(controller: experience.cardsController()))
                        : nil,
                    leadingContent: AnyView(
                        NativeWalletCardsEntry(
                            controller: experience.cardsController(),
                            balance: AnyView(
                                RaylWalletSettingsActions(
                                    controller: experience.walletSettingsController(),
                                    balanceOnly: true
                                )
                            ),
                            payingContent: AnyView(
                                RaylWalletSettingsActions(controller: experience.walletSettingsController())
                            )
                        )
                    )
                )
            )
        },
        // Rayl's wallet terms and passkey setup, or a failed exit.
        nativeOnboardingView: {
            AnyView(RaylOnboardingStageView(experience: experience))
        }
    )
}

struct RaylExperienceView: View {
    private let adapter: NativeShellAdapter

    init(experience: RaylIosExperience) {
        adapter = makeRaylShellAdapter(experience)
    }

    var body: some View {
        NativeAppShell(adapter: adapter)
    }
}

@MainActor
private final class RaylStageModel: ObservableObject {
    @Published private(set) var stage: String
    private var cancel: (() -> Void)?

    init(experience: RaylIosExperience) {
        stage = experience.stage()
        cancel = experience.observeStage { [weak self] in self?.stage = $0 }
    }

    deinit { cancel?() }
}

private struct RaylOnboardingStageView: View {
    let experience: RaylIosExperience
    @StateObject private var model: RaylStageModel

    init(experience: RaylIosExperience) {
        self.experience = experience
        _model = StateObject(wrappedValue: RaylStageModel(experience: experience))
    }

    var body: some View {
        if model.stage == "problem" {
            RaylProblemView(experience: experience)
        } else {
            RaylOnboardingView(controller: experience.onboardingController())
        }
    }
}

@MainActor
private final class RaylOnboardingModel: ObservableObject {
    @Published private(set) var snapshot: RaylNativeOnboardingSnapshot?

    let controller: RaylNativeOnboardingController
    private var cancel: (() -> Void)?

    init(controller: RaylNativeOnboardingController) {
        self.controller = controller
        cancel = controller.observe { [weak self] in self?.snapshot = $0 }
    }

    deinit { cancel?() }
}

/// Rayl's wallet terms and key setup, on the shared onboarding views the external wallets use too.
private struct RaylOnboardingView: View {
    @StateObject private var model: RaylOnboardingModel

    init(controller: RaylNativeOnboardingController) {
        _model = StateObject(wrappedValue: RaylOnboardingModel(controller: controller))
    }

    var body: some View {
        if let snapshot = model.snapshot {
            switch snapshot.stage {
            case "agreement":
                NativeOnboardingAgreementView(
                    title: snapshot.agreementTitle,
                    body: snapshot.agreementBody,
                    checkboxTitle: snapshot.agreementCheckboxTitle,
                    actionTitle: snapshot.agreementNextTitle,
                    hasAgreed: snapshot.hasAgreed,
                    isWorking: snapshot.isWorking,
                    message: snapshot.message,
                    secondaryActionTitle: snapshot.withoutPasskeyTitle,
                    privacyTitle: snapshot.privacyTitle,
                    privacyPolicyUrl: snapshot.privacyPolicyUrl,
                    termsTitle: snapshot.termsTitle,
                    termsUrl: snapshot.termsUrl,
                    onAgreementChanged: model.controller.setAgreement,
                    action: model.controller.accept,
                    secondaryAction: model.controller.continueWithoutPasskey
                )
            case "accounts":
                RaylAccountsView(snapshot: snapshot, controller: model.controller)
            default:
                ProgressView()
            }
        } else {
            ProgressView()
        }
    }
}

/// The passkey already holds accounts, maybe from other apps: share one, or start Rayl's own.
private struct RaylAccountsView: View {
    let snapshot: RaylNativeOnboardingSnapshot
    let controller: RaylNativeOnboardingController

    var body: some View {
        NavigationStack {
            List {
                Section {
                    ForEach(snapshot.accounts, id: \.self) { account in
                        RaylOnboardingRow(title: account, subtitle: nil) {
                            controller.choose(account: account)
                        }
                        .disabled(snapshot.isWorking)
                        .accessibilityIdentifier("rayl_account_\(account)")
                    }
                    if let newAccountTitle = snapshot.newAccountTitle {
                        Button {
                            controller.createAccount()
                        } label: {
                            Label(newAccountTitle, systemImage: "plus")
                        }
                        .disabled(snapshot.isWorking)
                        .accessibilityIdentifier("rayl_account_new")
                    }
                } header: {
                    Text(snapshot.accountsBody)
                        .textCase(nil)
                } footer: {
                    if snapshot.isWorking {
                        ProgressView()
                            .frame(maxWidth: .infinity)
                    } else if let message = snapshot.message {
                        Text(message)
                            .foregroundStyle(.red)
                    }
                }
            }
            .navigationTitle(snapshot.accountsTitle)
            .toolbar {
                ToolbarItem(placement: .cancellationAction) {
                    Button {
                        controller.back()
                    } label: {
                        Image(systemName: "chevron.backward")
                    }
                    .disabled(snapshot.isWorking)
                }
            }
        }
    }
}

private struct RaylOnboardingRow: View {
    private var hasBadge: Bool {
        if case .none = badge { return false }
        return true
    }

    let title: String
    let subtitle: String?
    var badge: Badge = .none
    let action: () -> Void

    enum Badge {
        case none
        /// The app's `wallet_<id>` image for the wallet, or else the title's initial.
        case wallet(id: String)
    }

    var body: some View {
        Button(action: action) {
            HStack(spacing: 14) {
                if case .wallet(let id) = badge {
                    if let icon = UIImage(named: "wallet_\(id)") {
                        Image(uiImage: icon)
                            .resizable()
                            .scaledToFit()
                            .frame(width: 44, height: 44)
                            .accessibilityHidden(true)
                    } else {
                        Text(String(title.prefix(1)))
                            .font(.headline)
                            .foregroundStyle(.tint)
                            .frame(width: 44, height: 44)
                            .background(Color.accentColor.opacity(0.12), in: Circle())
                            .accessibilityHidden(true)
                    }
                }
                VStack(alignment: .leading, spacing: 4) {
                    Text(title)
                        .foregroundStyle(.primary)
                    if let subtitle {
                        Text(subtitle)
                            .font(.footnote)
                            .foregroundStyle(.secondary)
                    }
                }
                Spacer()
                Image(systemName: "chevron.right")
                    .font(.caption.weight(.semibold))
                    .foregroundStyle(.tertiary)
            }
            .padding(.vertical, hasBadge ? 8 : 0)
            .contentShape(Rectangle())
        }
        .buttonStyle(.plain)
    }
}

@MainActor
private final class RaylProblemModel: ObservableObject {
    @Published private(set) var snapshot: RaylProblemSnapshot?
    private var cancel: (() -> Void)?

    init(experience: RaylIosExperience) {
        cancel = experience.observeProblem { [weak self] in self?.snapshot = $0 }
    }

    deinit { cancel?() }
}

private struct RaylProblemView: View {
    let experience: RaylIosExperience
    @StateObject private var model: RaylProblemModel

    init(experience: RaylIosExperience) {
        self.experience = experience
        _model = StateObject(wrappedValue: RaylProblemModel(experience: experience))
    }

    var body: some View {
        VStack(spacing: 16) {
            if let snapshot = model.snapshot {
                Text(snapshot.message)
                    .multilineTextAlignment(.center)
                Button(snapshot.retryTitle) { experience.retry() }
                    .buttonStyle(.borderedProminent)
            } else {
                ProgressView()
            }
        }
        .padding(24)
        .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}

@MainActor
private final class RaylWalletSettingsModel: ObservableObject {
    @Published private(set) var snapshot: RaylNativeWalletSettingsSnapshot?

    let controller: RaylNativeWalletSettingsController
    private var cancel: (() -> Void)?

    init(controller: RaylNativeWalletSettingsController) {
        self.controller = controller
        cancel = controller.observe { [weak self] in self?.snapshot = $0 }
    }

    deinit { cancel?() }
}

private struct RaylWalletSettingsActions: View {
    @StateObject private var model: RaylWalletSettingsModel
    @State private var confirmsErase = false
    @State private var confirmsNewPocket = false
    /// The balance row for the wallet block at the top of Settings; otherwise Rayl's own
    /// settings on its page.
    private let balanceOnly: Bool

    init(controller: RaylNativeWalletSettingsController, balanceOnly: Bool = false) {
        _model = StateObject(wrappedValue: RaylWalletSettingsModel(controller: controller))
        self.balanceOnly = balanceOnly
    }

    // Separate views become separate list rows; buttons sharing one row would share one tap target.
    var body: some View {
        if let snapshot = model.snapshot {
            if balanceOnly {
                balanceRow(snapshot)
                    .sheet(
                        isPresented: Binding(
                            get: { (model.snapshot?.fundingStage ?? "idle") != "idle" },
                            set: { if !$0 { model.controller.resetFunding() } }
                        )
                    ) {
                        RaylFundingSheet(model: model)
                    }
            }
            if !balanceOnly && snapshot.pocketLost {
                Button(role: .destructive) {
                    confirmsNewPocket = true
                } label: {
                    detail(
                        snapshot.startNewPocketTitle,
                        snapshot.startNewPocketBody,
                        systemImage: "arrow.counterclockwise"
                    )
                }
                .disabled(snapshot.isSubmitting)
                .accessibilityIdentifier("rayl_start_new_pocket")
                .alert(snapshot.startNewPocketConfirmTitle, isPresented: $confirmsNewPocket) {
                    Button(snapshot.cancelTitle, role: .cancel) {}
                    Button(snapshot.startTitle, role: .destructive) {
                        model.controller.startNewPocket()
                    }
                } message: {
                    Text(snapshot.startNewPocketConfirmBody)
                }
            }
            if !balanceOnly && snapshot.canErase {
                Button(role: .destructive) {
                    confirmsErase = true
                } label: {
                    detail(snapshot.eraseTitle, snapshot.eraseBody, systemImage: "trash")
                }
                .disabled(snapshot.isSubmitting)
                .alert(snapshot.eraseTitle, isPresented: $confirmsErase) {
                    Button(snapshot.cancelTitle, role: .cancel) {}
                    Button(snapshot.eraseConfirmTitle, role: .destructive) {
                        model.controller.erasePocket()
                    }
                } message: {
                    Text(snapshot.eraseBody)
                }
            }
        } else {
            ProgressView()
        }
    }

    @ViewBuilder
    private func balanceRow(_ snapshot: RaylNativeWalletSettingsSnapshot) -> some View {
        if snapshot.keyUnreadable {
            Button { model.controller.setUpAgain() } label: { balance(snapshot) }
        } else if snapshot.pocketFailed {
            Button { model.controller.retryPocket() } label: { balance(snapshot) }
        } else {
            Button { model.controller.addFunds() } label: { balance(snapshot) }
                .accessibilityIdentifier("rayl_balance")
        }
    }

    // The shared balance row, so it looks the same whichever wallet is active.
    private func balance(_ snapshot: RaylNativeWalletSettingsSnapshot) -> some View {
        NativeWalletBalanceLabel(
            title: snapshot.balanceTitle,
            balance: snapshot.balance,
            action: snapshot.keyUnreadable
                ? snapshot.setUpAgainTitle
                : (snapshot.pocketFailed ? snapshot.retryTitle : snapshot.addFundsTitle),
            enabled: true
        )
    }

    private func detail(_ title: String, _ body: String, systemImage: String) -> some View {
        VStack(alignment: .leading, spacing: 4) {
            Label(title, systemImage: systemImage)
            Text(body)
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
    }
}


/// Add funds, open for as long as funding is: the invoice to scan, copy, or open in a wallet app on
/// this phone, then the amount that arrived.
private struct RaylFundingSheet: View {
    @ObservedObject var model: RaylWalletSettingsModel
    /// The sheet is as tall as what it shows, so the short "funds added" does not fill the screen.
    @State private var contentHeight: CGFloat = 0

    var body: some View {
        ScrollView {
            if let snapshot = model.snapshot {
                content(snapshot)
                    .padding(24)
                    .frame(maxWidth: 520)
                    .frame(maxWidth: .infinity)
                    .onGeometryChange(for: CGFloat.self) { $0.size.height } action: {
                        contentHeight = $0
                    }
            }
        }
        .scrollBounceBehavior(.basedOnSize)
        .presentationDetents([contentHeight > 0 ? .height(contentHeight) : .medium])
        .presentationDragIndicator(.visible)
    }

    @State private var copiedInvoice = false

    @ViewBuilder
    private func content(_ snapshot: RaylNativeWalletSettingsSnapshot) -> some View {
        VStack(spacing: 20) {
            if snapshot.fundingStage == "received" {
                Image(systemName: "checkmark.circle.fill")
                    .font(.system(size: 64))
                    .foregroundStyle(.tint)
                Text(snapshot.fundsAdded)
                    .font(.title2.bold())
                if let amount = snapshot.fundsAddedAmount {
                    Text(amount)
                        .font(.headline)
                        .foregroundStyle(.secondary)
                }
                Button(snapshot.doneTitle) { model.controller.resetFunding() }
                    .buttonStyle(.borderedProminent)
            } else if snapshot.fundingStage == "failed" {
                title(snapshot)
                Text(snapshot.invoiceFailed)
                    .multilineTextAlignment(.center)
                Button(snapshot.retryTitle) { model.controller.addFunds() }
                    .buttonStyle(.borderedProminent)
            } else if let invoice = snapshot.invoice {
                title(snapshot)
                Text(snapshot.addFundsBody)
                    .multilineTextAlignment(.center)
                RaylQRCode(value: invoice.uppercased())
                    .accessibilityIdentifier("rayl_funding_qr")
                Text(snapshot.waitingForPayment)
                    .foregroundStyle(.secondary)
                if let url = Self.walletURL(invoice) {
                    Button(snapshot.openInWalletTitle) { UIApplication.shared.open(url) }
                        .buttonStyle(.borderedProminent)
                }
                Button(copiedInvoice ? snapshot.copiedTitle : snapshot.copyInvoiceTitle) {
                    UIPasteboard.general.string = invoice
                    copiedInvoice = true
                    Task {
                        try? await Task.sleep(nanoseconds: 2_000_000_000)
                        copiedInvoice = false
                    }
                }
                .buttonStyle(.bordered)
            } else {
                title(snapshot)
                ProgressView()
                    .frame(width: 240, height: 240)
            }
        }
    }

    private func title(_ snapshot: RaylNativeWalletSettingsSnapshot) -> some View {
        Text(snapshot.addFundsTitle)
            .font(.title2.bold())
    }

    /// The `lightning:` link for a wallet app on this phone, or nil when none is installed. Rayl
    /// does not register the scheme itself; asking needs it in `LSApplicationQueriesSchemes`.
    private static func walletURL(_ invoice: String) -> URL? {
        guard let url = URL(string: "lightning:\(invoice)"),
              UIApplication.shared.canOpenURL(url)
        else { return nil }
        return url
    }
}

private struct RaylQRCode: View {
    private static let ciContext = CIContext()

    let value: String
    @State private var image: UIImage?

    init(value: String) {
        self.value = value
        _image = State(initialValue: Self.render(value))
    }

    var body: some View {
        Group {
            if let image {
                Image(uiImage: image)
                    .interpolation(.none)
                    .resizable()
                    .scaledToFit()
                    .frame(width: 240, height: 240)
                    .accessibilityHidden(true)
            }
        }
        .onChange(of: value) { _, newValue in
            image = Self.render(newValue)
        }
    }

    private static func render(_ value: String) -> UIImage? {
        let filter = CIFilter.qrCodeGenerator()
        filter.message = Data(value.utf8)
        filter.correctionLevel = "M"
        guard let output = filter.outputImage?.transformed(by: CGAffineTransform(scaleX: 10, y: 10)),
              let image = ciContext.createCGImage(output, from: output.extent)
        else { return nil }
        return UIImage(cgImage: image)
    }
}
