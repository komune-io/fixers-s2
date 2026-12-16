package s2.automate.core.fixtures

import s2.automate.core.context.InitTransitionAppliedContext
import s2.automate.core.context.InitTransitionContext
import s2.automate.core.context.TransitionAppliedContext
import s2.automate.core.context.TransitionContext
import s2.automate.core.guard.GuardVerifier
import s2.dsl.automate.Cmd
import s2.dsl.automate.S2Automate

/** Guard that always passes — used for non-guard failure scenarios. */
class PassthroughGuard<EVENT> : GuardVerifier<TestState, String, TestEntity, EVENT, S2Automate> {

    override suspend fun evaluateInit(context: InitTransitionContext<S2Automate>) = Unit

    override suspend fun <COMMAND : Cmd> evaluateTransition(
        context: TransitionContext<TestState, String, TestEntity, S2Automate, COMMAND>
    ) = Unit

    override suspend fun verifyInitTransition(
        context: InitTransitionAppliedContext<TestState, String, TestEntity, EVENT, S2Automate>
    ): InitTransitionAppliedContext<TestState, String, TestEntity, EVENT, S2Automate> = context

    override suspend fun verifyTransition(
        context: TransitionAppliedContext<TestState, String, TestEntity, EVENT, S2Automate>
    ): TransitionAppliedContext<TestState, String, TestEntity, EVENT, S2Automate> = context
}
