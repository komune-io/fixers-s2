package s2.automate.core.appevent

/**
 * Notification when automate starts.
 */
data class AutomateSessionStarted<AUTOMATE>(
    val automate: AUTOMATE,
) : AppEvent
