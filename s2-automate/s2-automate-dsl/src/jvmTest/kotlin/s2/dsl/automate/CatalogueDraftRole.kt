package s2.dsl.automate

enum class CatalogueDraftRole(val value: String): S2Role {
    Issuer("Issuer");
    override fun toString() = value
}
