package net.typho.compilation_util.java.lexer

import net.typho.standard_util.string.CharView

class JlIdentifier(
    range: CharView
) : JlToken(range) {
    override fun copyWithOffset(offset: Int, text: CharSequence) = JlIdentifier(range = this.text.offset(offset, text))
}