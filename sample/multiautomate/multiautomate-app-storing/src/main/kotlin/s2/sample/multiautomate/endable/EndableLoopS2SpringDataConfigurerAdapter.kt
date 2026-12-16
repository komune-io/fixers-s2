package s2.sample.multiautomate.endable

import org.springframework.context.annotation.Configuration
import s2.sample.multiautomate.endable.entity.EndableLoopEntity
import s2.sample.multiautomate.endable.entity.EndableLoopRepository
import s2.spring.automate.data.S2SpringDataReactiveConfigurerAdapter

@Configuration
class EndableLoopS2SpringDataConfigurerAdapter(
    repository: EndableLoopRepository,
    private val endableLoopS2Aggregate: EndableLoopS2Aggregate,
) : S2SpringDataReactiveConfigurerAdapter<
        EndableLoopState, EndableLoopId, EndableLoopEntity, EndableLoopS2Aggregate
        >(repository) {
    override fun automate() = endableLoopS2()

    override fun executor(): EndableLoopS2Aggregate = endableLoopS2Aggregate
}
