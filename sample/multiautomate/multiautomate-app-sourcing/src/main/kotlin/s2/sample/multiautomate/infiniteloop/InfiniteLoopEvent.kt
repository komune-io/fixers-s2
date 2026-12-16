package s2.sample.multiautomate.infiniteloop

import s2.dsl.automate.S2Event
import s2.dsl.automate.model.WithS2Id

interface InfiniteLoopEvent : S2Event<InfiniteLoopState, InfiniteLoopId>, WithS2Id<InfiniteLoopId> {
    override fun s2Id() = id
}
