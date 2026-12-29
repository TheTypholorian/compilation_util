package net.typho.compilation_util.java.parser

abstract class JpNode(
    @JvmField
    val range: IntRange,
    @JvmField
    val children: List<JpNode>
) {
    inline fun <reified N : JpNode> children() = children.asSequence().filterIsInstance<N>()

    fun <N : JpNode> children(cls: Class<N>) = children.asSequence().filterIsInstance(cls)

    abstract override fun toString(): String
}