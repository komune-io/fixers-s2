package s2.sample.multiautomate.endable

data class EndableEndedEvent(
    override val id: EndableLoopId,
    override val type: EndableLoopState,
) : EndableLoopEvent
