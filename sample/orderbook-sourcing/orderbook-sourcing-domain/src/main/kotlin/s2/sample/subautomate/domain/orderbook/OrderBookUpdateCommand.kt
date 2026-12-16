package s2.sample.subautomate.domain.orderbook

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import s2.sample.subautomate.domain.model.OrderBookId

@Serializable
@SerialName("OrderBookUpdateCommand")
data class OrderBookUpdateCommand(
    val name: String,
    override val id: OrderBookId
) : OrderBookCommand
