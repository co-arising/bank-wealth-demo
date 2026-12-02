// LOCKED ReadSide Projection TCK for bank-order-view — auto-generated from canonical-v2.json.
package example.bankwealth.v2.application.readmodels.bank_order_readside

import org.scalatest.funsuite.AnyFunSuite
import example.bankwealth.v2.domain.values._
import example.bankwealth.v2.domain.entities.FundOrderEntity
import example.bankwealth.v2.infrastructure.projection.BankOrderReadsideDerivedSemanticsImpl

final class BankOrderReadsideProjectionTckSpec extends AnyFunSuite {
  private val projector = new BankOrderReadsideProjector(new BankOrderReadsideDerivedSemanticsImpl())

  private def cancelOnClozeNotImplemented[A](body: => A): A =
    try body
    catch {
      case e: UnsupportedOperationException if Option(e.getMessage).exists(_.contains("CLOZE_NOT_IMPLEMENTED")) =>
        cancel(e.getMessage)
    }

  test("ReadSide bank-order-view projects FundOrder.CashRequestSourceRecorded") {
    val base = BankOrderView()
    val e = FundOrderEntity.CashRequestSourceRecorded(principal = "sample_principal", clientRequestId = "sample_clientRequestId")
    val projected = cancelOnClozeNotImplemented(projector.applyEvent(base, e))
    assert(projected.isDefined, "bank-order-view must handle FundOrder.CashRequestSourceRecorded")
    val updated = projected.get
    assert(updated.principal == (e.principal), "column principal must match canonical projection for CashRequestSourceRecorded")
    assert(updated.clientRequestId == (e.clientRequestId), "column clientRequestId must match canonical projection for CashRequestSourceRecorded")
  }

  test("ReadSide bank-order-view projects FundOrder.FundPurchaseSettlementRequested") {
    val base = BankOrderView()
    val e = FundOrderEntity.FundPurchaseSettlementRequested(principal = "sample_principal", clientRequestId = "sample_clientRequestId")
    val projected = cancelOnClozeNotImplemented(projector.applyEvent(base, e))
    assert(projected.isDefined, "bank-order-view must handle FundOrder.FundPurchaseSettlementRequested")
    val updated = projected.get
    assert(updated.principal == (e.principal), "column principal must match canonical projection for FundPurchaseSettlementRequested")
    assert(updated.clientRequestId == (e.clientRequestId), "column clientRequestId must match canonical projection for FundPurchaseSettlementRequested")
  }

  test("ReadSide bank-order-view projects FundOrder.FundTASharesConfirmed") {
    val base = BankOrderView()
    val e = FundOrderEntity.FundTASharesConfirmed(shares = 42L, nav = BigDecimal("123.45"))
    val projected = cancelOnClozeNotImplemented(projector.applyEvent(base, e))
    assert(projected.isDefined, "bank-order-view must handle FundOrder.FundTASharesConfirmed")
    val updated = projected.get
  }

  test("ReadSide bank-order-view projects FundOrder.IndependentRefundRequested") {
    val base = BankOrderView()
    val e = FundOrderEntity.IndependentRefundRequested(orderId = "sample_orderId")
    val projected = cancelOnClozeNotImplemented(projector.applyEvent(base, e))
    assert(projected.isDefined, "bank-order-view must handle FundOrder.IndependentRefundRequested")
    val updated = projected.get
  }

  test("ReadSide bank-order-view ignores unmatched events") {
    assert(projector.applyEvent(BankOrderView(), "unmatched-readside-event").isEmpty)
  }
}
