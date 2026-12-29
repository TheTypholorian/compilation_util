package net.typho.compilation_util.java.lexer

import net.typho.standard_util.string.CharView

class JlComment(
    range: CharView,
    @JvmField
    val contentsRange: CharView,
    @JvmField
    val inline: Boolean
) : JlToken(range) {
    override fun copyWithOffset(offset: Int, text: CharSequence) = JlComment(
        this.text.offset(offset, text),
        contentsRange.offset(offset),
        inline
    )
}