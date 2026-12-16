package s2.automate.core.appevent

import s2.dsl.automate.Msg
import s2.dsl.automate.S2State

/**
 * Notification when transition started.
 */
// Not a data class: printing an event must not print the command or the entity it carries.
@Suppress("UseDataClass")
class AutomateTransitionStarted(
    val from: S2State,
    val msg: Msg,
) : AppEvent
