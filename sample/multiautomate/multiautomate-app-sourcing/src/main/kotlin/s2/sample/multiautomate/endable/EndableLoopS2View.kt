package s2.sample.multiautomate.endable

import org.springframework.stereotype.Service
import s2.sample.multiautomate.endable.entity.EndableLoopEntity
import s2.sourcing.dsl.view.View

@Service
class EndableLoopS2View : View<EndableLoopEvent, EndableLoopEntity> {
    override suspend fun evolve(event: EndableLoopEvent, model: EndableLoopEntity?): EndableLoopEntity? =
        when (event) {
            is EndableCreatedEvent -> EndableLoopEntity(id = event.id, step = 0, state = event.type.position)
            is EndableStepEvent -> model?.copy(step = model.step + 1)
            is EndableEndedEvent -> model?.copy(step = model.step + 1, state = EndableLoopState.Ended.position)
            else -> model
        }
}
