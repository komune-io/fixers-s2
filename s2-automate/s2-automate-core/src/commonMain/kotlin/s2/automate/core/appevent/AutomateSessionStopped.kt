package s2.automate.core.appevent

/**
 * Notification when automate stops.
 */
data class AutomateSessionStopped<AUTOMATE>(
    val automate: AUTOMATE,
) : AppEvent
