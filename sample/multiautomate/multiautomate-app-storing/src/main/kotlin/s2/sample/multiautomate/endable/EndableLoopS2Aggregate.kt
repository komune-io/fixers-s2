package s2.sample.multiautomate.endable

import org.springframework.stereotype.Service
import s2.sample.multiautomate.endable.entity.EndableLoopEntity
import s2.spring.automate.executor.S2AutomateExecutorSpring

@Service
class EndableLoopS2Aggregate : S2AutomateExecutorSpring<EndableLoopState, EndableLoopId, EndableLoopEntity>()
