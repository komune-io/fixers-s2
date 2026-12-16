package s2.sample.subautomate.domain.orderbook

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import s2.sample.subautomate.domain.OrderBookState
import s2.sample.subautomate.domain.model.OrderId

@Serializable
@SerialName("OrderBookPublishedEvent")
data class OrderBookPublishedEvent(
    val id: OrderId,
    val state: OrderBookState
) : OrderBookEvent {
    override fun s2Id() = id
    override fun s2State() = state
}
