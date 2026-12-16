package s2.sample.subautomate.domain

import kotlinx.serialization.Serializable
import s2.dsl.automate.S2State

@Serializable
enum class OrderBookState(override var position: Int): S2State {
    Created(0),
    Published(1),
    Closed(2)
}
