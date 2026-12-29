package net.typho.compilation_util.java.lexer

data class JlFile(
    @JvmField
    val text: CharSequence,
    @JvmField
    val tokens: List<JlToken>
) {
    fun lastChar(): IntRange {
        if (text.isEmpty()) {
            @Suppress("EmptyRange")
            return 0 until 0
        }

        return text.length - 1 until text.length
    }
}