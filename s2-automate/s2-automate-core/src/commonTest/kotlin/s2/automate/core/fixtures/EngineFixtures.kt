package s2.automate.core.fixtures

import f2.dsl.fnc.operators.BATCH_DEFAULT_CONCURRENCY
import s2.automate.core.appevent.publisher.AppEventPublisher
import s2.automate.core.appevent.publisher.AutomateEventPublisher
import s2.automate.core.config.S2BatchProperties
import s2.automate.core.context.AutomateContext
import s2.automate.core.engine.S2AutomateEngineImpl
import s2.automate.core.engine.S2AutomateOutcomeEngineImpl
import s2.automate.core.guard.GuardVerifier
import s2.automate.core.persist.AutomatePersister
import s2.dsl.automate.S2Automate
import s2.dsl.automate.builder.s2

/**
 * Shared domain fixtures for the engine/evolver tests: a two-state automate
 * (Created → Active), its commands/events, and passthrough stub doubles.
 *
 * Tests whose fixtures differ semantically (extra fields, other automate wiring,
 * counting doubles) keep their own local declarations.
 */

fun testAutomate(automateName: String = "TestAutomate"): S2Automate = s2 {
    name = automateName
    init<CreateCmd> {
        to = TestState.Created
        role = TestRole
    }
    transaction<DoCmd> {
        from = TestState.Created
        to = TestState.Active
        role = TestRole
    }
}

/**
 * Variant of [testAutomate] whose `DoCmd` transition loops back to [TestState.Created]:
 * used to pin that a self-transition neither exits nor enters a state.
 */
fun selfTransitionAutomate(automateName: String = "SelfTransitionAutomate"): S2Automate = s2 {
    name = automateName
    init<CreateCmd> {
        to = TestState.Created
        role = TestRole
    }
    selfTransaction<DoCmd> {
        states += TestState.Created
        role = TestRole
    }
}

fun <EVENT> makeEngine(
    persister: AutomatePersister<TestState, String, TestEntity, EVENT, S2Automate>,
    guard: GuardVerifier<TestState, String, TestEntity, EVENT, S2Automate> = PassthroughGuard(),
    publisher: AppEventPublisher = NoopPublisher(),
    automate: S2Automate = testAutomate(),
    batch: S2BatchProperties = S2BatchProperties(size = 10, concurrency = BATCH_DEFAULT_CONCURRENCY),
): S2AutomateEngineImpl<TestState, String, TestEntity, EVENT> = S2AutomateEngineImpl(
    automateContext = AutomateContext(automate, batch),
    guardExecutor = guard,
    persister = persister,
    publisher = AutomateEventPublisher<TestState, String, TestEntity, S2Automate>(publisher),
)

fun <EVENT> makeOutcomeEngine(
    persister: AutomatePersister<TestState, String, TestEntity, EVENT, S2Automate>,
    guard: GuardVerifier<TestState, String, TestEntity, EVENT, S2Automate> = PassthroughGuard(),
    publisher: AppEventPublisher = NoopPublisher(),
    automate: S2Automate = testAutomate(),
    batch: S2BatchProperties = S2BatchProperties(size = 10, concurrency = BATCH_DEFAULT_CONCURRENCY),
): S2AutomateOutcomeEngineImpl<TestState, String, TestEntity, EVENT> = S2AutomateOutcomeEngineImpl(
    automateContext = AutomateContext(automate, batch),
    guardExecutor = guard,
    persister = persister,
    publisher = AutomateEventPublisher<TestState, String, TestEntity, S2Automate>(publisher),
)
