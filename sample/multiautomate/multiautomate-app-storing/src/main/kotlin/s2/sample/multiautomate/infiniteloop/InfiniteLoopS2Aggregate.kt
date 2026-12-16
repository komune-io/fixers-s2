package s2.sample.multiautomate.infiniteloop

import org.springframework.stereotype.Service
import s2.sample.multiautomate.infiniteloop.entity.InfiniteLoopEntity
import s2.spring.automate.executor.S2AutomateExecutorSpring

@Service
class InfiniteLoopS2Aggregate : S2AutomateExecutorSpring<InfiniteLoopState, InfiniteLoopId, InfiniteLoopEntity>()
