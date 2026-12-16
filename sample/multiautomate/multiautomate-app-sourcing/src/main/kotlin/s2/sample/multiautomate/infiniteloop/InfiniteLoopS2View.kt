package s2.sample.multiautomate.infiniteloop

import org.springframework.stereotype.Service
import s2.sample.multiautomate.infiniteloop.entity.InfiniteLoopEntity
import s2.sourcing.dsl.view.View

@Service
class InfiniteLoopS2View : View<InfiniteLoopEvent, InfiniteLoopEntity> {
    override suspend fun evolve(event: InfiniteLoopEvent, model: InfiniteLoopEntity?): InfiniteLoopEntity? =
        when (event) {
            is InfiniteCreatedEvent -> InfiniteLoopEntity(id = event.id, step = 0, state = event.type.position)
            is InfiniteStepEvent -> model?.let {
                InfiniteLoopEntity(id = it.id, step = it.step + 1, state = it.state)
            }
            else -> model
        }
}
