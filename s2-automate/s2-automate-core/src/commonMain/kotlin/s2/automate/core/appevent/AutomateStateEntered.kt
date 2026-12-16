package s2.automate.core.appevent

import s2.dsl.automate.S2State

/**
 * Notification when state is entered.
 */
data class AutomateStateEntered(
    val state: S2State,
) : AppEvent
