package s2.sample.subautomate.domain.orderbook

import kotlinx.serialization.Serializable
import s2.dsl.automate.Evt
import s2.dsl.automate.model.WithS2Id
import s2.dsl.automate.model.WithS2State
import s2.sample.subautomate.domain.OrderBookState
import s2.sample.subautomate.domain.model.OrderId

@Serializable
sealed interface OrderBookEvent : Evt, WithS2Id<OrderId>, WithS2State<OrderBookState>
