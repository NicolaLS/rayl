# Rayl Privacy Policy

Last updated: December 9, 2026

This policy covers **Rayl** for Android and iOS, published by **ALN S.A. de
C.V.**, a company organized under the laws of El Salvador (registered address:
`[INSERT REGISTERED ADDRESS IN EL SALVADOR]`; NIT / registration number:
`[INSERT NIT / REGISTRATION NUMBER]`) ("ALN", "we", "us", or "our"). Rayl
incorporates open-source software developed by **Nicola Susca** and open-source
contributors. For privacy questions or requests, contact
[rayl@nicolasusca.com](mailto:rayl@nicolasusca.com) or open an issue at
<https://github.com/NicolaLS/rayl/issues>. Please do not send API keys,
connection secrets, recovery phrases, or payment preimages. Use of Rayl is also
governed by our Terms of Use at
<https://github.com/NicolaLS/rayl/blob/main/distribution/terms.md>.

Rayl is an open-source app for paying with Bitcoin over Lightning. It comes with
a built-in self-custodial wallet ("Rayl's wallet"), and you can instead connect
a wallet you already have: a Blink account, a wallet through Nostr Wallet
Connect (NWC), or a Spark wallet.

There is no Rayl account. Rayl contains no advertising, tracking, third-party
analytics, or crash-reporting SDKs, and it sends no logs to us. The one
exception is the code scanner in the Google Play Android build, Google ML Kit,
which sends Google technical diagnostics as described under
[Network requests and third parties](#network-requests-and-third-parties). The
only data Rayl sends to us is the anonymous usage data described below, which
you can turn off, and any feedback message you choose to send. We do not operate
a wallet, payment processor, or Nostr relay, and never receive your wallet keys,
recovery phrase, balance, or payment history.

## Anonymous usage data

To find problems and keep Rayl fast, release builds send anonymous usage data to
the Rayl backend, which we operate. You can turn it off at any time in
**Settings → Privacy → Share anonymous usage data**; turning it off also
discards anything buffered and not yet sent.

- **What is sent:** counts and timings. Specifically: app launches and startup
  timings (such as time to the first camera frame and time until Rayl's wallet
  is ready); camera scanner timings, frame count, and frame dimensions when a
  code is decoded; that a payment was made, with which kind of wallet, how it
  was started and confirmed, whether it succeeded or what category of error it
  hit, and how long each step took; which onboarding steps were completed; when
  an external wallet was connected or removed (and which kind); which setting
  was changed (for confirmation mode, whether it was set to "Always" or
  "Below a threshold"; for all other settings, including the threshold amount,
  never the value); that a top-up or package was ordered through a Hub widget,
  and for a payment whose invoice came from a Hub widget, which service it was
  for, such as Claro or PPQ.AI (not the phone number, the product, or the
  price); that a feature the Hub offers before it exists, such as paying a
  particular biller, was shown or tapped, once per installation; and that the
  prompt to turn usage data off was shown (sent before you answer it), and that
  it was kept on or turned on again (never that it was turned off: from then on
  nothing is sent). Each batch also carries the platform (`android` or `ios`),
  the app version, the major operating system version, and the device model
  (such as `"Pixel 8"` or `"iPhone15,2"`).
- **What is never sent:** amounts, invoices, payment hashes, addresses,
  balances, keys, Lightning addresses, contact names, error messages, what a
  scanned code contains, or any identifier of you, your device, or your
  installation. The data cannot hold free text, so these cannot be included by
  accident. The complete list of what can be sent is public at
  <https://github.com/NicolaLS/rayl/blob/main/core/rayl-api/src/commonMain/kotlin/xyz/lilsus/raylsuite/core/raylapi/TelemetryCatalog.kt>.
- **How it is stored:** in a Postgres database we run with our hosting provider
  (Railway). We do not log or store your IP address (it is held only briefly in
  memory for about a minute for rate limiting, with IPv6 addresses truncated to
  `/64`), and we record only the hour in which a batch arrived. Individual event
  records are deleted after 90 days; daily totals and timing percentiles (p50,
  p75, p90), without device models or operating system versions, are kept.
- **Who sees it:** only us. It is not shared with or sold to anyone, and it is
  not used for advertising.

Rayl 1.1 and earlier, and debug, E2E, and benchmark builds, do not send usage
data.

## Feedback you choose to send

The Hub's "Add widget" screen offers a form to tell us which widget is missing
or to share an idea or problem. Nothing is sent unless you press **Send**. We
receive only what you wrote, the kind of message you chose, whether you use
Android or iOS, the time it arrived, and the email or handle you typed if you
chose to add one. We do not receive your app version, device model, wallet,
contacts, or payments with it, and we do not log or store your IP address (it is
used only briefly in memory for rate limiting as described above). Please do not
write secrets in the message. Feedback is stored in the same database as the
usage data above, readable only by us, and kept until we delete it. Ask us at
the contact address above to delete a message and we will, if you tell us
roughly when you sent it and what it said.

## Information stored on your device

Rayl stores the following information on your device to provide the features
you use:

- **Rayl's wallet:** Rayl generates a 12-word recovery phrase on your device
  when you set the wallet up and stores it locally, encrypted with AES-256-GCM
  via the Android Keystore (outside Auto Backup) or in the iOS Keychain; it is
  not sent anywhere or backed up by Rayl. The wallet software (the Breez SDK)
  keeps the wallet's data on the device, including your balance, payment
  history, and the invoices you create to receive funds.
- **Cards (external wallets):** For each card you add, its Blink API key, NWC
  connection URI, or Spark recovery phrase (and passphrase, if you set one) is
  stored in Android Keystore-encrypted app storage on Android or in the Keychain
  on iOS, separate from every other card. For a Spark card, the Breez SDK also
  keeps the wallet's data on the device. Rayl also keeps each card's name and
  the public key that identifies its wallet, so a wallet isn't added twice. Only
  the wallet that pays is connected. Removing a card, or cancelling its setup,
  deletes that card's stored credentials and data. While a card pays, Rayl's
  wallet key and data stay on the device so you can pay with it again.
- **Contacts and Payment Hub widgets:** Contact names, Lightning addresses,
  widget layouts, preset amounts, payment comments, and the local payment
  counts and times used for Favorites and Recents are stored in local app
  storage. When you connect a Blink account, Rayl imports your Blink contact
  aliases and Lightning addresses into the Hub. Rayl does not access your
  device's address book.
- **PPQ.AI API keys:** Each PPQ.AI widget you add to the Hub stores its own
  ppq.ai API key in Android Keystore-encrypted app storage on Android or the
  Keychain on iOS, separate from the Hub layout data. Removing a PPQ.AI widget
  deletes that widget's stored API key from the device.
- **Claro phone number:** If you add a Claro widget, the Salvadoran phone number
  you enter is stored in local app storage with the widget and is removed with
  it. Rayl keeps nothing about an order you place through it.
- **Recent payments in Rayl:** Up to ten payment results shown in Rayl are kept
  in memory and are cleared when the app process ends or you change wallets.
  The wallet's own payment history is stored as described above.
- **Preferences and cached flags:** Theme, language, display currency,
  payment-confirmation settings, vibration settings, whether to offer saving new
  Lightning addresses, your usage-data choice, the last fetched list of disabled
  Hub widgets, and markers that keep one-time usage events (such as "onboarding
  completed") from being sent twice are stored locally.
- **Camera and clipboard:** Camera frames are used only to scan QR codes on the
  device and are never saved or uploaded. Clipboard text is read only when you
  paste, and Rayl writes to the clipboard only when you tap copy (such as for an
  invoice, preimage, or recovery phrase). When you paste wallet credentials
  during setup, Rayl clears the clipboard after saving if it still holds the
  pasted text.

Android cloud backup and device-to-device transfer are turned off for all of
Rayl's data (`allowBackup="false"` and exclusion rules covering all local
storage). On iOS, Rayl's Keychain items are device-only (`ThisDeviceOnly`): they
are never synced via iCloud Keychain or restored to another device. Because iOS
Keychain items can survive uninstalling an app, the key of Rayl's wallet stays
in the Keychain if you delete the app, so reinstalling Rayl on the same device
opens the same wallet. External wallet card credentials left in the Keychain by
an earlier installation are deleted on startup before any wallet is connected.
If you delete the app on iOS without removing a PPQ.AI widget first, that
widget's Keychain entry may remain on the device until the device is erased.

## Network requests and third parties

Rayl contacts only the services needed for the features you use. Each service
sees standard network information such as your IP address, and processes it
under its own terms and privacy policy.

- **Breez and Spark (Rayl's wallet and Spark wallets):** The Breez SDK connects
  to Breez's services and to the services that run Spark, such as the Spark
  operators, Lightning service providers, and Bitcoin blockchain data services,
  to show your balance, send and receive payments, and keep the wallet in
  sync. These services see payment details such as amounts, invoices, and
  addresses. Breez may keep an encrypted copy of wallet data so the wallet
  stays the same across devices and apps that open it. Payments through Spark
  should not be considered private.
- **Blink:** When you use Blink, Rayl sends your API key and requests to
  `api.blink.sv` to retrieve wallet details, import Blink contacts, and submit
  or check payments. Blink processes your account under its
  [Privacy Policy](https://www.blink.sv/en/privacy-policy) and
  [Terms and Conditions](https://www.blink.sv/en/terms-conditions).
- **Nostr Wallet Connect (NWC):** When you use NWC, Rayl sends encrypted
  requests to the relays named in your connection URI. Those relays and your
  wallet service process them under their own terms.
- **Rayl backend:** Rayl contacts our backend (hosted on Railway) to request
  aggregated Bitcoin exchange rates for your display currency, the last 24 hours
  of prices for the Hub's exchange rate widget, and the list of Hub widgets that
  are temporarily turned off. It also sends the backend the anonymous usage data
  described above unless you turned that off, and the feedback described above
  when you send it. These requests contain no wallet credentials, contacts,
  payment history, or user identifiers.
- **ppq.ai (PPQ.AI widget only):** If you add a PPQ.AI widget, Rayl sends that
  widget's ppq.ai API key to `api.ppq.ai` to show your credit balance and to
  request a Lightning invoice when you top up. ppq.ai processes your account
  under its own terms and privacy policy.
- **Claro El Salvador (Claro widget only):** If you add a Claro widget, Rayl
  sends the phone number you entered to Claro El Salvador
  (`api.paquetes2.miclaro.com.sv`) to list its eligible top-ups and packages,
  and—together with the product you choose—to request a Lightning invoice.
  Claro's payment provider, BTCPaths (`pl.btcpaths.com`), issues that invoice,
  and Rayl contacts it once to fetch it. Both process the order under their own
  terms and privacy policies.
- **Lightning addresses and LNURL:** Paying a Lightning address or LNURL
  contacts the domain it names to request an invoice, including the amount and
  any comment you enter. Wallet credentials are never sent to these services.
- **Google ML Kit (Google Play Android builds only):** The Google Play Android
  build uses Google ML Kit for on-device barcode scanning, which sends technical
  SDK diagnostics (such as device and app metadata, an installation identifier,
  timings, and error codes) to Google. Camera images and scanned codes stay on
  your device. See
  [ML Kit's data disclosure](https://developers.google.com/ml-kit/android-data-disclosure)
  and [Google's Privacy Policy](https://policies.google.com/privacy). Standalone
  and Zapstore Android APKs built with `-Prayl.scanner=zxing` use the
  open-source `zxing-cpp` scanner on-device with no Google SDK, and the iOS app
  uses Apple's scanner.
- **Invoices you share:** An invoice you create to receive funds contains the
  amount and payment details. Anyone you share it with can read them.
- **External links:** Links such as wallet dashboards, service signup pages,
  support pages, or these documents open in your browser under the destination's
  privacy policy.

We do not sell personal data, use advertising, or track you across apps or
websites. Bitcoin and Lightning payments may be visible to the services that
route them, and on-chain transactions are public and permanent.

## Deletion and your choices

- **Cards:** Remove a card in **Settings → Wallets** (or in **Settings →
  Details** for the active card) to delete its credentials and data from the
  device. This does not delete your account at the provider or revoke a Blink
  API key or NWC connection; use the provider's controls for that.
- **Rayl's wallet:** Rayl does not offer to delete Rayl's wallet from within the
  app, except to start a new one when the device can no longer read its key (or
  via a debug-only action in debug builds). On Android, clearing Rayl's storage
  or uninstalling Rayl deletes the key and wallet data from the device. On iOS,
  deleting the app deletes the wallet data, while the key stays in the device's
  Keychain until the device is erased. In either case, once the key is removed
  from the device, the wallet can only be opened again with its recovery phrase
  (shown in **Settings → Details → Recovery phrase** when Rayl is your active
  wallet); without that phrase, nobody can open the wallet or recover its funds.
- **Contacts and widgets:** Delete them in the Hub. Removing a PPQ.AI widget
  deletes that widget's stored API key from the device; it does not revoke the
  key at ppq.ai.
- **Usage data:** Turn off **Settings → Privacy → Share anonymous usage data**
  at any time to stop sending usage data and clear any unsent events.
- **Everything else:** Clearing Rayl's storage on Android or deleting the app
  on iOS erases Rayl's local app data (subject to the iOS Keychain behavior
  described above).

Because the usage data is anonymous, we cannot tell which records came from you,
so we hold no personal data about you from usage data and usually have nothing
to access, correct, or delete. You can still contact us with any privacy
question or request (including deleting a feedback message you sent). For data
held by Breez, Blink, ppq.ai, Claro, or another third-party service, contact
that service. Data recorded on Bitcoin, Spark, or Nostr networks cannot be
deleted by us.

## Children

Rayl is not directed at children under 13, and we do not knowingly collect
personal information from them.

## Changes

We may update this policy and the date above when Rayl's data practices change.
The current version is always published at
<https://github.com/NicolaLS/rayl/blob/main/distribution/privacy.md>, and we
will provide in-app notice for material changes.
