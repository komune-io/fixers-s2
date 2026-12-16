package s2.dsl.automate

import org.assertj.core.api.Assertions
import org.junit.jupiter.api.Test
import s2.dsl.automate.builder.s2Sourcing

class S2AutomateTest {


    @Test
    fun `build automate`() {
        val s2CatalogueDraft = s2Sourcing {
            name = "CatalogueDraft"
            init<CatalogueDraftCreateCommand, CatalogueDraftCreatedEvent> {
                to = CatalogueDraftState.DRAFT
                role = CatalogueDraftRole.Issuer
            }
            transaction<CatalogueDraftSubmitCommand, CatalogueDraftSubmittedEvent> {
                from = CatalogueDraftState.DRAFT
                to = CatalogueDraftState.SUBMITTED
                role = CatalogueDraftRole.Issuer
            }
            transaction<CatalogueDraftRequestUpdateCommand, CatalogueDraftRequestedUpdateEvent> {
                froms += CatalogueDraftState.SUBMITTED
                froms += CatalogueDraftState.REJECTED
                to = CatalogueDraftState.UPDATE_REQUESTED
                role = CatalogueDraftRole.Issuer
            }
            transaction<CatalogueDraftRejectCommand, CatalogueDraftRejectedEvent> {
                froms += CatalogueDraftState.DRAFT
                froms += CatalogueDraftState.SUBMITTED
                froms += CatalogueDraftState.UPDATE_REQUESTED
                to = CatalogueDraftState.REJECTED
                role = CatalogueDraftRole.Issuer
            }
            transaction<CatalogueDraftValidateCommand, CatalogueDraftValidatedEvent> {
                froms += CatalogueDraftState.DRAFT
                froms += CatalogueDraftState.SUBMITTED
                froms += CatalogueDraftState.UPDATE_REQUESTED
                froms += CatalogueDraftState.REJECTED
                to = CatalogueDraftState.VALIDATED
                role = CatalogueDraftRole.Issuer
            }
        }
        val draft = s2CatalogueDraft.getAvailableTransitions(CatalogueDraftState.DRAFT).map { it.action.name }
        Assertions.assertThat(draft).hasSize(3).containsExactlyInAnyOrder(
            CatalogueDraftSubmitCommand::class.simpleName,
            CatalogueDraftRejectCommand::class.simpleName,
            CatalogueDraftValidateCommand::class.simpleName
        )

    }
}
