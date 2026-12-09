# Rayl Terms of Use

Last updated: December 9, 2026

These terms govern your use of the **Rayl** mobile applications for Android and
iOS ("Rayl"), published by **ALN S.A. de C.V.**, a company organized under the
laws of El Salvador (registered address: `[INSERT REGISTERED ADDRESS IN EL SALVADOR]`;
NIT / registration number: `[INSERT NIT / REGISTRATION NUMBER]`) ("ALN", "we",
"us", or "our"). Rayl incorporates open-source software developed by **Nicola
Susca** and open-source contributors. For questions, complaints, or claims
regarding Rayl, contact [rayl@nicolasusca.com](mailto:rayl@nicolasusca.com).

By accepting these terms in the app, or by downloading or using Rayl, you agree
to these terms; if you do not agree, do not install or use Rayl. Data handling
is described in the Privacy Policy at
<https://github.com/NicolaLS/rayl/blob/main/distribution/privacy.md>.

## Self-custodial software

Rayl is open-source software for paying with Bitcoin over Lightning. It comes
with a built-in self-custodial wallet ("Rayl's wallet"), and you can instead
connect a wallet you already have, such as a Blink account, a Nostr Wallet
Connect (NWC) wallet, or a Spark wallet.

- For Rayl's built-in wallet, only you control your funds. We do not hold or
  custody funds in Rayl's built-in wallet or in any external wallet you connect,
  cannot access, freeze, reverse, or recover them, and have no Rayl account for
  you.
- We are not a bank, payment intermediary, exchange, or money transmitter, and
  do not provide financial, tax, or legal advice.
- Breez, the Spark network and its operators, your wallet provider, Nostr
  relays, Lightning-address and LNURL services, and network operators are
  independent services governed by their own terms. Rayl depends on them to
  work, and they may be unavailable, delay payments, or change. You must comply
  with all applicable third-party terms of agreement when using Rayl (including
  your wireless data service agreement and the terms of any wallet or network
  service you use).
- If you are under the age of legal majority in your jurisdiction, you may use
  Rayl only with the permission of a parent or legal guardian who agrees to
  these terms on your behalf. Rayl is not directed at children under 13.
- You represent and warrant that you are not located in a country or territory
  that is subject to a U.S. Government embargo, that has been designated by the
  U.S. Government as a "terrorist supporting" country, or where self-custodial
  Bitcoin software is prohibited, and that you are not listed on any U.S.
  Government, EU, UN, or Salvadoran list of prohibited or restricted parties.
  You are responsible for complying with all laws that apply to you (including
  tax and local regulations).

## Rayl's wallet and your recovery phrase

Rayl's wallet is created automatically on the Spark network through the Breez
SDK when you set up the app, without requiring you to back up your recovery
phrase during setup. Its key is a 12-word recovery phrase generated on your
device and stored only on that device.

- **Rayl does not back up your wallet.** Your recovery phrase exists only on
  your device unless you back it up yourself. Device and cloud backups (such as
  iCloud or Android Backup) do not back up your wallet key. You are solely
  responsible for backing up your recovery phrase before funding the wallet; you
  can view it anytime in **Settings → Details → Recovery phrase** (with Rayl
  selected as your active wallet) and import it into any compatible Spark
  wallet.
- **If you lose access without a backup, your funds are lost for good.**
  Deleting the app, clearing its data, resetting or changing phones, losing the
  device, local storage or keystore failure, or starting a new wallet may
  permanently lose access to your funds unless you have kept your recovery
  phrase. We cannot recover your recovery phrase or your funds.
- **Keep your recovery phrase private.** Anyone who has your recovery phrase
  can open the wallet and spend its funds. You are responsible for keeping your
  device, screen, and clipboard secure when viewing or copying it.
- Spark is new technology run by independent operators (including Lightspark)
  who take part in every transfer, and is governed by Spark's own terms. It may
  have defects, and its operators or Breez may be unavailable; recovering funds
  in that event may require external recovery tools or an on-chain unilateral
  exit, which incurs Bitcoin network fees and is outside our control.
- Keep only amounts you are prepared to lose and plan to spend.

## External wallets

- You are responsible for the wallet credentials you connect (a Blink API key,
  an NWC connection, or a Spark recovery phrase), the permissions and spending
  limits you grant, and keeping them safe.
- We do not audit, endorse, or guarantee any external wallet provider (including
  Blink, NWC providers, or third-party Spark wallets). Some external wallets you
  connect may be custodial services operated by third parties; we have no
  visibility into or responsibility for them.
- Your wallet provider governs your account and funds there. Removing a wallet
  from Rayl does not revoke its credentials at the provider.

## Payments, fees, and Auto Pay

- **Review payment details carefully:** Check the recipient and amount before
  you pay. Amounts in your display currency are estimates based on exchange
  rates, not guaranteed quotes.
- **Fees:** Rayl adds no fees of its own. Your wallet, Spark, and the Lightning
  network may charge network or routing fees, which Rayl does not show before
  paying. After a payment, Rayl shows the fee your wallet reports, or "unknown"
  when the wallet doesn't report one.
- **Auto Pay:** Depending on your confirmation settings (which you configure
  during setup and can change anytime in Settings), scanning or opening a
  payment request below your threshold pays it without asking. To confirm every
  payment, set "Confirm payments" to "Always" in Settings.
- **Payments are final:** Lightning payments are generally irreversible. A
  timeout or an unknown status does not prove that a payment failed; check
  your wallet before you retry, to avoid paying twice. Closing Rayl or changing
  wallets does not cancel a payment in progress.

## Payment Hub and third-party widgets

Rayl's Payment Hub may include experimental widgets or shortcuts that connect
to independent third-party services or merchants.

- **No affiliation:** Unless expressly stated otherwise, ALN is not affiliated
  with, endorsed by, or partnered with those third parties. Third-party names
  and trademarks belong to their respective owners and are used only to
  identify their services.
- **Direct relationship:** Any order, top-up, or payment made through a widget
  is strictly between you and that third party under its own terms. We are not a
  party to the transaction and are not responsible for fulfillment, pricing,
  service quality, refunds, or disputes.
- **Availability:** Third-party widgets may stop working, change, or be
  disabled or removed at any time without notice.

## Availability, updates, and discontinuation

Rayl is provided as a free utility. We may modify, suspend, geo-restrict, or
discontinue the distribution or availability of Rayl (in whole or in part, and
in any jurisdiction) at any time, with or without notice, and without liability
to you. We are not obligated to provide updates, bug fixes, or support. Because
Rayl's built-in wallet is self-custodial, your 12-word recovery phrase is
designed to let you access and move your funds in a compatible Spark wallet—or
via external recovery or unilateral-exit tools—even if Rayl is discontinued or
unavailable, subject to the availability of the Spark network, its operators,
third-party wallets, and the Bitcoin network.

## License, open-source code, and app stores

Subject to your compliance with these terms, ALN grants you a limited,
non-exclusive, non-transferable, revocable license to download, install, and use
the compiled Rayl application on devices that you own or control solely for your
personal, non-commercial use.

Rayl's underlying source code is available at
<https://github.com/NicolaLS/rayl> under the MIT License. These terms do not
restrict your rights to inspect, modify, or redistribute that source code under
its open-source license. However, these terms—not the open-source license—govern
your use of the compiled Rayl applications published by ALN on the Apple App
Store, Google Play, Zapstore, or as standalone release packages, and grant you
no rights to use ALN's or Rayl's corporate name, trademarks, or branding.

Downloads from Google Play are also subject to Google Play's terms of service.
Neither Apple nor Google operates your wallet or provides payment services
through Rayl.

### Apple App Store terms

If you download or use Rayl from the Apple App Store, these terms apply as a
custom End-User License Agreement (EULA) between you and ALN, and the following
additional terms apply:

- **Acknowledgement:** You and ALN acknowledge that these terms are concluded
  between you and ALN only, and not with Apple Inc. ("Apple"). ALN, not Apple,
  is solely responsible for Rayl and its content. These terms do not provide
  usage rules for Rayl that conflict with the Apple Media Services Terms and
  Conditions.
- **Scope of license:** The license granted to you for Rayl on iOS is limited to
  a non-transferable license to use Rayl on any Apple-branded products that you
  own or control and as permitted by the Usage Rules set forth in the Apple
  Media Services Terms and Conditions, except that Rayl may be accessed and used
  by other accounts associated with you via Family Sharing or volume
  purchasing.
- **Maintenance and support:** ALN is solely responsible for providing any
  maintenance and support services with respect to Rayl, as specified in these
  terms or as required under applicable law. You and ALN acknowledge that Apple
  has no obligation whatsoever to furnish any maintenance and support services
  with respect to Rayl.
- **Warranty:** ALN is solely responsible for any product warranties, whether
  express or implied by law, to the extent not effectively disclaimed. In the
  event of any failure of Rayl to conform to any applicable warranty, you may
  notify Apple, and Apple will refund the purchase price for Rayl (if any) to
  you; to the maximum extent permitted by applicable law, Apple will have no
  other warranty obligation whatsoever with respect to Rayl, and any other
  claims, losses, liabilities, damages, costs, or expenses attributable to any
  failure to conform to any warranty are ALN's sole responsibility.
- **Product claims:** You and ALN acknowledge that ALN, not Apple, is
  responsible for addressing any claims by you or any third party relating to
  Rayl or your possession and/or use of Rayl, including: (i) product liability
  claims; (ii) any claim that Rayl fails to conform to any applicable legal or
  regulatory requirement; and (iii) claims arising under consumer protection,
  privacy, or similar legislation.
- **Intellectual property rights:** You and ALN acknowledge that, in the event
  of any third-party claim that Rayl or your possession and use of Rayl
  infringes that third party's intellectual property rights, ALN, not Apple, is
  solely responsible for the investigation, defense, settlement, and discharge
  of any such intellectual property infringement claim.
- **Legal compliance:** You confirm the U.S. Government embargo, "terrorist
  supporting" country, and restricted-party representations set out under
  "Self-custodial software" above.
- **Developer name and address:** Questions, complaints, or claims with respect
  to Rayl should be directed to ALN S.A. de C.V., `[INSERT REGISTERED ADDRESS IN
  EL SALVADOR]`, [rayl@nicolasusca.com](mailto:rayl@nicolasusca.com).
- **Third-party terms of agreement:** You must comply with applicable
  third-party terms of agreement when using Rayl (for example, your wireless
  data service agreement).
- **Third-party beneficiary:** You and ALN acknowledge and agree that Apple, and
  Apple's subsidiaries, are third-party beneficiaries of these terms, and that,
  upon your acceptance of these terms, Apple will have the right (and will be
  deemed to have accepted the right) to enforce these terms against you as a
  third-party beneficiary thereof.

## Disclaimer of warranties, limitation of liability, and indemnity

TO THE MAXIMUM EXTENT PERMITTED BY APPLICABLE LAW, RAYL IS PROVIDED "AS IS" AND
"AS AVAILABLE", WITHOUT WARRANTIES OF ANY KIND, WHETHER EXPRESS, IMPLIED, OR
STATUTORY (INCLUDING IMPLIED WARRANTIES OF MERCHANTABILITY, FITNESS FOR A
PARTICULAR PURPOSE, TITLE, AND NON-INFRINGEMENT). YOU USE RAYL AT YOUR OWN RISK.

SUBJECT TO THE STATUTORY CARVE-OUTS BELOW AND TO THE MAXIMUM EXTENT PERMITTED BY
APPLICABLE LAW, NEITHER ALN S.A. DE C.V., NICOLA SUSCA, NOR ANY OF THEIR
RESPECTIVE OFFICERS, DIRECTORS, EMPLOYEES, AFFILIATES, OR CONTRIBUTORS IS LIABLE
UNDER ANY LEGAL THEORY (WHETHER IN CONTRACT, TORT, NEGLIGENCE, OR OTHERWISE) FOR
ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, CONSEQUENTIAL, OR PUNITIVE DAMAGES,
OR FOR ANY LOSS OF FUNDS, PROFITS, OR DATA ARISING FROM YOUR USE OF OR INABILITY
TO USE RAYL. THIS INCLUDES LOST OR INACCESSIBLE FUNDS, AN UNBACKED-UP, LOST, OR
EXPOSED RECOVERY PHRASE, DEVICE LOSS OR LOCAL STORAGE FAILURE, SOFTWARE DEFECTS,
UNAVAILABLE OR FAULTY THIRD-PARTY SERVICES (SUCH AS BREEZ, SPARK, OR YOUR WALLET
PROVIDER), AUTO PAY PAYMENTS, EXCHANGE-RATE ESTIMATES, INCORRECT PAYMENT
DETAILS, OR UNAUTHORIZED ACCESS TO YOUR DEVICE, RECOVERY PHRASE, CLIPBOARD, OR
CREDENTIALS. BECAUSE RAYL IS PROVIDED FREE OF CHARGE, IN ANY CASE WHERE
LIABILITY CANNOT BE FULLY EXCLUDED, THEIR COMBINED TOTAL AGGREGATE LIABILITY TO
YOU WILL NOT EXCEED ZERO US DOLLARS (USD $0) OR THE MINIMUM AMOUNT REQUIRED BY
APPLICABLE LAW.

Nothing in these terms excludes or limits liability for fraud, willful
misconduct (*dolo*), gross negligence, death or personal injury caused by
negligence, or any other consumer rights, warranties, or liability that cannot
be excluded or limited under applicable law.

To the extent permitted by applicable law, you agree to indemnify and hold
harmless ALN S.A. de C.V., Nicola Susca, and their respective officers,
directors, employees, affiliates, and contributors from any third-party claims,
losses, or expenses arising from your breach of these terms, your unlawful use
of Rayl, or your violation of any third-party rights. Nicola Susca and
open-source contributors are intended third-party beneficiaries of this section
and may enforce it directly.

## Governing law

These terms are governed by the laws of El Salvador, without regard to
conflict-of-law principles. Any dispute arising out of or relating to these
terms or Rayl is subject to the exclusive jurisdiction of the competent courts
of El Salvador, except where mandatory consumer-protection laws in your
jurisdiction require otherwise.

## Disputes and claims

To the maximum extent permitted by applicable law (and except where prohibited
by mandatory consumer-protection or prescription laws in your jurisdiction), any
dispute or claim arising out of or relating to these terms or Rayl must be
brought on an individual basis only—not as a plaintiff or class member in any
class, collective, consolidated, or representative proceeding—and must be filed
within one (1) year after the claim arises, or it is permanently barred.

## Termination and general terms

- **Termination:** You may stop using Rayl at any time by uninstalling the app.
  We may suspend or terminate your license to use the compiled Rayl applications
  if you materially breach these terms. Termination does not affect your ability
  to access self-custodial funds using your recovery phrase.
- **Survival:** The provisions on self-custody risks, external wallets,
  disclaimers, limitation of liability, indemnity, governing law, disputes and
  claims, Apple App Store third-party beneficiary rights, and general terms
  survive termination.
- **Entire agreement:** Together with the Privacy Policy, these terms are the
  entire agreement between you and ALN regarding your use of the compiled Rayl
  applications and supersede any earlier version of these terms (without
  affecting your separate rights to Rayl's source code under the MIT License).
- **Assignment:** You may not assign or transfer these terms without our prior
  written consent. We may assign or transfer these terms (for example, in a
  corporate reorganization or transfer of Rayl to another publisher).
- **Severability:** If any provision of these terms is held invalid or
  unenforceable, the remaining provisions remain in full force and effect.
- **Language:** If we provide a translation of these terms, the English version
  governs to the extent permitted by applicable law, except where mandatory
  local law (including Salvadoran consumer law) requires the Spanish version to
  prevail.

## Changes

We may update these terms and the date above. The current version is always
published at
<https://github.com/NicolaLS/rayl/blob/main/distribution/terms.md>. For material
changes, we will provide notice in the app (for example, when you update or open
Rayl). Continuing to use Rayl after notice of a change—or accepting the updated
terms in the app where prompted—means you accept the updated terms; if you do
not agree, stop using and uninstall Rayl.
