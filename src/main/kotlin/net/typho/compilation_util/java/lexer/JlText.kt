package net.typho.compilation_util.java.lexer

import net.typho.standard_util.string.CharView

class JlText(
    range: CharView,
    @JvmField
    val contentsRange: CharView,
    @JvmField
    val quoteType: String
) : JlToken(range) {
    override fun copyWithOffset(offset: Int, text: CharSequence) = JlText(
        this.text.offset(offset, text),
        contentsRange.offset(offset),
        quoteType
    )
}