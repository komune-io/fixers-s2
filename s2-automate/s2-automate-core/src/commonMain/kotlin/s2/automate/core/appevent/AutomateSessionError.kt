package s2.automate.core.appevent

import s2.dsl.automate.S2Automate

/**
 * Notification when automate enters error.
 */
data class AutomateSessionError(
    val automate: S2Automate,
    val exception: Exception,
) : AppEvent
