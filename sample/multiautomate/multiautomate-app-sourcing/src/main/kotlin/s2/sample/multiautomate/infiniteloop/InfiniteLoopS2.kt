package s2.sample.multiautomate.infiniteloop

import s2.dsl.automate.S2Automate
import s2.dsl.automate.builder.s2

typealias InfiniteLoopId = String

fun infiniteLoopS2(): S2Automate {
    return s2 {
        name = "InfiniteLoopS2"
        init<InfiniteCreateCommand> {
            to = InfiniteLoopState.Running
            role = InfiniteLoopRole.User()
        }
        transaction<InfiniteStepCommand> {
            from = InfiniteLoopState.Running
            to = InfiniteLoopState.Running
            role = InfiniteLoopRole.User()
        }
    }
}
