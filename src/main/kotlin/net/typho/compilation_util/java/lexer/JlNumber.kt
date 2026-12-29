package net.typho.compilation_util.java.lexer

import net.typho.standard_util.string.CharView

class JlNumber(
    range: CharView
) : JlToken(range) {
    override fun copyWithOffset(offset: Int, text: CharSequence) = JlNumber(
        this.text.offset(offset, text)
    )
}