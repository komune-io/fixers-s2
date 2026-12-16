package s2.dsl.automate

enum class CatalogueDraftState(override val position: Int): S2State {
    DRAFT(0),
    SUBMITTED(1),
    UPDATE_REQUESTED(2),
    VALIDATED(3),
    REJECTED(4)
}
