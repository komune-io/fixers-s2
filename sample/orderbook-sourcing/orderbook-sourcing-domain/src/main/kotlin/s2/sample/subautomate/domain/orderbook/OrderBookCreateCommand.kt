package s2.sample.subautomate.domain.orderbook

import kotlinx.serialization.Serializable
import s2.dsl.automate.S2InitCommand

@Serializable
data class OrderBookCreateCommand(
    val name: String
) : S2InitCommand
