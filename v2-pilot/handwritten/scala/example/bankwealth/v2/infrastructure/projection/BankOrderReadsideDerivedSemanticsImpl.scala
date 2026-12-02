// Handwritten derived-field semantics isolation zone for BankOrderView.
// Bound by GeneratedBindingsModule; truthsrc generate-v2 will never overwrite this file.
package example.bankwealth.v2.infrastructure.projection

import example.bankwealth.v2.application.readmodels.bank_order_readside.{BankOrderView, BankOrderReadsideDerivedSemantics}
import example.bankwealth.v2.domain.entities.FundOrderEntity

final class BankOrderReadsideDerivedSemanticsImpl extends BankOrderReadsideDerivedSemantics {
  override def derivePaymentCompleted(current: BankOrderView, event: Any): Boolean = {
    // @cloze:start(readside:bank-order-view:paymentCompleted)
    event match {
      case _: FundOrderEntity.FundPurchaseSettlementRequested => true
      case _: FundOrderEntity.FundTASharesConfirmed           => true
      case _                                                  => current.paymentCompleted
    }
    // @cloze:end(readside:bank-order-view:paymentCompleted)
  }
  override def deriveTaFinalized(current: BankOrderView, event: Any): Boolean = {
    // @cloze:start(readside:bank-order-view:taFinalized)
    event match {
      case _: FundOrderEntity.FundTASharesConfirmed => true
      case _                                        => current.taFinalized
    }
    // @cloze:end(readside:bank-order-view:taFinalized)
  }
}
