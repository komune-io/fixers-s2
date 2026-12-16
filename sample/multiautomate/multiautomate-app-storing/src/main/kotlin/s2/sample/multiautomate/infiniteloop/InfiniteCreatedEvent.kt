package s2.sample.multiautomate.infiniteloop

data class InfiniteCreatedEvent(
    override val id: InfiniteLoopId,
    override val type: InfiniteLoopState
) : InfiniteLoopEvent
