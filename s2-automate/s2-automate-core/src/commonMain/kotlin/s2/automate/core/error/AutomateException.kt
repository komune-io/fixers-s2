package s2.automate.core.error

import kotlin.coroutines.ExperimentalStdlibCoroutineSupportApi
import kotlin.coroutines.debug.StackTraceRecoverable
import s2.dsl.automate.S2Error

// The `errors` field keeps the coroutine stack trace recovery from copying it through a constructor,
// so the copy is explicit, with the original as its cause.
@OptIn(ExperimentalStdlibCoroutineSupportApi::class)
class AutomateException(
    val errors: List<S2Error>,
    cause: Throwable? = null
) : Exception(
    errors.toString(),
    cause
), StackTraceRecoverable<AutomateException> {
    override fun copyForStackTraceRecovery(): AutomateException = AutomateException(errors, this)
}
