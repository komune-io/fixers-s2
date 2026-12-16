package s2.sample.multiautomate.endable

data class EndableCreatedEvent(
    override val id: EndableLoopId,
    override val type: EndableLoopState,
    val tt: String,
) : EndableLoopEvent
