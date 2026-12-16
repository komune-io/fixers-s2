package s2.automate.core.appevent

import s2.dsl.automate.Msg

/**
 * Notification when transition happened.
 */
// Not a data class: printing an event must not print the command or the entity it carries.
@Suppress("UseDataClass")
class AutomateTransitionError(
    val msg: Msg,
    val exception: Exception,
) : AppEvent
