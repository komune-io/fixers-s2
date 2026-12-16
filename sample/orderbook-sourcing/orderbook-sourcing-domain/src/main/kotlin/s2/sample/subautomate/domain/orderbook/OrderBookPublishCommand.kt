package s2.sample.subautomate.domain.orderbook

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import s2.sample.subautomate.domain.model.OrderBookId

@Serializable
@SerialName("OrderBookPublishCommand")
data class OrderBookPublishCommand(override val id: OrderBookId) : OrderBookCommand
