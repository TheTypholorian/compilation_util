package net.typho.compilation_util.java.parser

data class JpValue<V>(
    @JvmField
    val value: V,
    @JvmField
    val range: IntRange
) {
    override fun toString(): String {
        return "$value@$range"
    }
}