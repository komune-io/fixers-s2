package s2.automate.core.appevent

import s2.dsl.automate.Msg

/**
 * Notification when init transition started.
 */
// Not a data class: printing an event must not print the command or the entity it carries.
@Suppress("UseDataClass")
class AutomateInitTransitionStarted(
    val msg: Msg,
) : AppEvent
