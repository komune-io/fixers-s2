package s2.sample.multiautomate.endable

data class EndableStepEvent(
    override val id: EndableLoopId,
    override val type: EndableLoopState,
) : EndableLoopEvent
