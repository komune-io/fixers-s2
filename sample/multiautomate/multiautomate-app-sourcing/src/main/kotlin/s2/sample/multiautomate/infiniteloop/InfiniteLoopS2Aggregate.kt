package s2.sample.multiautomate.infiniteloop

import org.springframework.stereotype.Service
import s2.sample.multiautomate.infiniteloop.entity.InfiniteLoopEntity
import s2.spring.automate.sourcing.S2AutomateDeciderSpring

@Service
class InfiniteLoopS2Aggregate
    : S2AutomateDeciderSpring<InfiniteLoopEntity, InfiniteLoopState, InfiniteLoopEvent, InfiniteLoopId>()
