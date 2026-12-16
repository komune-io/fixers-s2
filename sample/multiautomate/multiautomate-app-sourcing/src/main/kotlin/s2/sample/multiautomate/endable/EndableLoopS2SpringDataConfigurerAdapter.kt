package s2.sample.multiautomate.endable

import org.springframework.context.annotation.Configuration
import s2.sample.multiautomate.endable.entity.EndableLoopEntity
import s2.spring.sourcing.data.S2SourcingSpringDataAdapter

@Configuration
class EndableLoopS2SpringDataConfigurerAdapter(
    endableLoopS2Aggregate: EndableLoopS2Aggregate,
    endableLoopS2View: EndableLoopS2View
) : S2SourcingSpringDataAdapter<
        EndableLoopEntity, EndableLoopState, EndableLoopEvent, EndableLoopId, EndableLoopS2Aggregate
>(endableLoopS2Aggregate, endableLoopS2View) {

    override fun automate() = endableLoopS2()
    override fun entityType() = EndableLoopEvent::class
}
