package s2.dsl.automate.extention

import s2.dsl.automate.S2State

sealed class DoorState(override val position: Int) : S2State {
    object Shut : DoorState(0)
    object Ajar : DoorState(1)
}
