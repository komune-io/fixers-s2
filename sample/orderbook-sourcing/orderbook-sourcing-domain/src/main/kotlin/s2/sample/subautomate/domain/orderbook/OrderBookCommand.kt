package s2.sample.subautomate.domain.orderbook

import f2.dsl.fnc.F2Function
import kotlinx.serialization.Serializable
import s2.dsl.automate.S2Command
import s2.sample.subautomate.domain.model.OrderBookId

@Serializable
sealed interface OrderBookCommand : S2Command<OrderBookId>

typealias OrderBookDecide<COMMAND, EVENT> = F2Function<COMMAND, EVENT>

//interface OrderBookEvolve<EVENT : OrderBookEvent> : Evolve<OrderBook, EVENT>
