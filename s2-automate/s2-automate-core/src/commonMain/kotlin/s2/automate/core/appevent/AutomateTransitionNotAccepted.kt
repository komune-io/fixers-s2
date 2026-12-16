package s2.automate.core.appevent

import s2.dsl.automate.Msg
import s2.dsl.automate.S2State

/**
 * Notification when command was not accepted.
 */
// Not a data class: printing an event must not print the command or the entity it carries.
@Suppress("UseDataClass")
class AutomateTransitionNotAccepted(
    val from: S2State?,
    val msg: Msg,
) : AppEvent
