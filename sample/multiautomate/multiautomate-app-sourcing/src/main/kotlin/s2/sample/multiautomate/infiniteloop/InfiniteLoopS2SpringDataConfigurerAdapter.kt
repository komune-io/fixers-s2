package s2.sample.multiautomate.infiniteloop

import org.springframework.context.annotation.Configuration
import s2.sample.multiautomate.infiniteloop.entity.InfiniteLoopEntity
import s2.spring.sourcing.data.S2SourcingSpringDataAdapter

@Configuration
class InfiniteLoopS2SpringDataConfigurerAdapter(
    infiniteLoopS2Aggregate: InfiniteLoopS2Aggregate,
    infiniteLoopS2View: InfiniteLoopS2View
) : S2SourcingSpringDataAdapter<
        InfiniteLoopEntity, InfiniteLoopState, InfiniteLoopEvent, InfiniteLoopId, InfiniteLoopS2Aggregate
        >(infiniteLoopS2Aggregate, infiniteLoopS2View) {

    override fun automate() = infiniteLoopS2()
    override fun entityType() = InfiniteLoopEvent::class
}
