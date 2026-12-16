package s2.automate.core.storing.snap

import kotlinx.coroutines.CompletableDeferred

data class RetryTask<ENTITY, EVENT>(
    val event: EVENT,
    val result: CompletableDeferred<Result<Pair<ENTITY, EVENT>>>,
    val persist: suspend (EVENT) -> Pair<ENTITY, EVENT>,
)
