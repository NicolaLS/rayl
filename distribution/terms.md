# Rayl Terms of Use

Last updated: December 9, 2026

These terms govern your use of the **Rayl** mobile applications for Android and
iOS ("Rayl"), published by **ALN S.A. de C.V.**, a company organized under the
laws of El Salvador ("ALN", "we", "us", or "our"). Rayl incorporates
open-source software developed by **Nicola Susca** and open-source contributors.
For questions, contact [rayl@nicolasusca.com](mailto:rayl@nicolasusca.com). By
downloading or using Rayl, you agree to these terms; if you do not agree, do
not install or use Rayl. Data handling is described in the
[Privacy Policy](privacy.md).

## Self-custodial software

Rayl is open-source software for paying with Bitcoin over Lightning. It comes
with a built-in self-custodial wallet ("Rayl's wallet"), and you can instead
connect a wallet you already have, such as a Blink account, a Nostr Wallet
Connect (NWC) wallet, or a Spark wallet.

- Only you control your funds. We do not hold or custody funds,
  cannot access, freeze, reverse, or recover them, and have no Rayl account for
  you.
- We are not a bank, payment intermediary, exchange, or money
  transmitter, and do not provide financial, tax, or legal advice.
- Breez, the Spark network and its operators, your wallet provider, Nostr
  relays, Lightning-address and LNURL services, and network
  operators are independent services governed by their own terms. Rayl depends
  on them to work, and they may be unavailable, delay payments, or change.
- You represent and warrant that you are at least 18 years old (or the age of
  legal majority in your jurisdiction), are not located in a country or
  territory subject to a U.S. Government embargo or where self-custodial Bitcoin
  software is prohibited, and are not on any U.S., EU, UN, or Salvadoran
  sanctions or restricted-party list. You are responsible for complying with all
  laws that apply to you (including tax and local regulations).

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
  device, local storage or keystore failure, or starting a new wallet loses the
  funds permanently unless you have kept your recovery phrase. We cannot recover
  your recovery phrase or your funds.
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
- **Auto Pay:** Depending on your confirmation settings, scanning or opening a
  payment request below your threshold pays it without asking. To confirm
  every payment, set "Confirm payments" to "Always" in Settings.
- **Payments are final:** Lightning payments are generally irreversible. A
  timeout or an unknown status does not prove that a payment failed; check
  your wallet before you retry, to avoid paying twice. Closing Rayl or changing
  wallets does not cancel a payment in progress.

## Availability, updates, and discontinuation

Rayl is provided as a free utility. We may modify, suspend, geo-restrict, or
discontinue the distribution or availability of Rayl (in whole or in part, and
in any jurisdiction) at any time, with or without notice, and without liability
to you. We are not obligated to provide updates, bug fixes, or support. Because
Rayl's built-in wallet is self-custodial, you can access and move your funds at
any time using your 12-word recovery phrase in any compatible Spark wallet even
if Rayl is discontinued or unavailable.

## Open-source license and app stores

Rayl's underlying source code is available at
<https://github.com/NicolaLS/rayl> under its open-source license. These terms do
not restrict your rights to inspect, modify, or redistribute that source code
under its open-source license. However, these terms—not the open-source
license—govern your use of the compiled Rayl applications published by ALN on
the Apple App Store and Google Play, and grant you no rights to use ALN's or
Rayl's corporate name, trademarks, or branding.

In addition to these terms, downloads from the Apple App Store are subject to
Apple's [Standard End User License Agreement](https://www.apple.com/legal/internet-services/itunes/dev/stdeula/)
and App Store terms, and downloads from Google Play are subject to Google Play's
terms. Neither Apple nor Google operates your wallet or provides payment
services through Rayl.

## Disclaimer of warranties, limitation of liability, and indemnity

To the maximum extent permitted by applicable law, Rayl is provided "AS IS" and
"AS AVAILABLE", without warranties of any kind, whether express, implied, or
statutory (including merchantability, fitness for a particular purpose, and
non-infringement). You use Rayl at your own risk.

To the maximum extent permitted by applicable law, neither **ALN S.A. de C.V.**,
**Nicola Susca**, nor any of their respective officers, directors, employees,
affiliates, or contributors is liable under any legal theory (whether in
contract, tort, negligence, or otherwise) for any direct, indirect, incidental,
special, consequential, or punitive damages, or for any loss of funds, profits,
or data arising from your use of or inability to use Rayl. This includes lost or
inaccessible funds, an unbacked-up, lost, or exposed recovery phrase, device
loss or local storage failure, software defects, unavailable or faulty
third-party services (such as Breez, Spark, or your wallet provider), Auto Pay
payments, exchange-rate estimates, incorrect payment details, or unauthorized
access to your device, recovery phrase, clipboard, or credentials. Because Rayl
is provided free of charge, in any case where liability cannot be fully
excluded, their combined total aggregate liability to you will not exceed zero
US dollars (USD $0) or the minimum amount required by applicable law.

To the extent permitted by applicable law, you agree to indemnify and hold
harmless ALN S.A. de C.V., Nicola Susca, and their respective officers,
directors, employees, affiliates, and contributors from any claims, losses, or
expenses arising from your use of Rayl or your breach of these terms. Nicola
Susca and open-source contributors are intended third-party beneficiaries of
this section and may enforce it directly.

Nothing in these terms excludes or limits consumer rights, warranties, or
liability that cannot be excluded or limited under applicable law. If any
provision of these terms is held invalid or unenforceable, the remaining
provisions remain in full force and effect.

## Governing law

These terms are governed by the laws of El Salvador, without regard to
conflict-of-law principles. Any dispute arising out of or relating to these
terms or Rayl is subject to the exclusive jurisdiction of the competent courts
of El Salvador, except where mandatory consumer-protection laws in your
jurisdiction require otherwise.

To the maximum extent permitted by applicable law, any dispute or claim arising
out of or relating to these terms or Rayl must be brought on an individual
basis only—not as a plaintiff or class member in any class, collective,
consolidated, or representative proceeding—and must be filed within one (1) year
after the claim arises, or it is permanently barred.

## Changes

We may update these terms and the date above. The current version is always in
Rayl's source repository, and continuing to use Rayl after a change means you
accept it.
