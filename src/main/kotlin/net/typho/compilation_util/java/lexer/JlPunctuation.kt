package net.typho.compilation_util.java.lexer

import net.typho.standard_util.string.CharView

class JlPunctuation(
    text: CharSequence,
    @JvmField
    val index: Int
) : JlToken(CharView(text, index..index + 1)) {
    val char: Char
        get() = text.text[index]

    override fun copyWithOffset(offset: Int, text: CharSequence) = JlPunctuation(
        text,
        index + offset
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is JlPunctuation) return false

        if (index != other.index) return false

        return true
    }

    override fun hashCode(): Int {
        return index
    }
}