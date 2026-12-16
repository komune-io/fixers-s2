package s2.automate.core.appevent

import s2.dsl.automate.Msg
import s2.dsl.automate.S2State
import s2.dsl.automate.model.WithS2State

/**
 * Notification when transition ended.
 */
// Not a data class: printing an event must not print the command or the entity it carries.
@Suppress("UseDataClass")
class AutomateTransitionEnded<STATE, ENTITY>(
    val from: STATE,
    val to: STATE,
    val msg: Msg,
    val entity: ENTITY,
) : AppEvent
        where STATE : S2State, ENTITY : WithS2State<STATE>
