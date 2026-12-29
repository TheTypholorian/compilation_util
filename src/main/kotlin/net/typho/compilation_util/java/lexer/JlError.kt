package net.typho.compilation_util.java.lexer

import net.typho.standard_util.string.CharView

class JlError(
    range: CharView,
    @JvmField
    val message: String
) : JlToken(range) {
    override fun copyWithOffset(offset: Int, text: CharSequence) = JlError(
        this.text.offset(offset, text),
        message
    )

    override fun toString(): String {
        return "${javaClass.simpleName}($text): $message"
    }
}