package s2.sample.multiautomate.endable

import s2.dsl.automate.S2Event
import s2.dsl.automate.model.WithS2Id

interface EndableLoopEvent : S2Event<EndableLoopState, EndableLoopId>, WithS2Id<EndableLoopId> {
    override fun s2Id() = id
}
