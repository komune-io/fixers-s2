package s2.sample.multiautomate.infiniteloop

data class InfiniteStepEvent(
    override val id: InfiniteLoopId,
    override val type: InfiniteLoopState
) : InfiniteLoopEvent
