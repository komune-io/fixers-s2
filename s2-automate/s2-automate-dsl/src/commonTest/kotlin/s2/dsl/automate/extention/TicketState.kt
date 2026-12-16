package s2.dsl.automate.extention

import s2.dsl.automate.S2State

enum class TicketState(override val position: Int) : S2State {
    Open(0), Closed(1)
}
