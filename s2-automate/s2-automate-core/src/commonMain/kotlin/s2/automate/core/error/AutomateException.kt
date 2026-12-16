package s2.automate.core.error

import s2.dsl.automate.S2Error

// The coroutine stack trace recovery cannot copy it (the `errors` field), and the fix,
// `kotlin.coroutines.debug.StackTraceRecoverable`, is a JVM-only experimental stdlib API this
// common class cannot implement.
@Suppress("MissingStackTraceRecoverable")
class AutomateException(
    val errors: List<S2Error>,
    cause: Throwable? = null
) : Exception(
    errors.toString(),
    cause
)
