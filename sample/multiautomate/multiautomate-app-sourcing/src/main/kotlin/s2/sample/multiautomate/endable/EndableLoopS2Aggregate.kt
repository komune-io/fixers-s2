package s2.sample.multiautomate.endable

import org.springframework.stereotype.Service
import s2.sample.multiautomate.endable.entity.EndableLoopEntity
import s2.spring.automate.sourcing.S2AutomateDeciderSpring

@Service
class EndableLoopS2Aggregate
    : S2AutomateDeciderSpring<EndableLoopEntity, EndableLoopState, EndableLoopEvent, EndableLoopId>()
