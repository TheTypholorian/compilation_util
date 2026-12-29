package net.typho.compilation_util.java.lexer

import net.typho.standard_util.string.CharView

sealed class JlToken(
    @JvmField
    val text: CharView
) {
    abstract fun copyWithOffset(offset: Int, text: CharSequence = this.text.text): JlToken

    override fun toString(): String {
        return "${javaClass.simpleName}($text)"
    }

    @Suppress("UNCHECKED_CAST")
    inline fun <reified T : JlToken> cast(): T {
        if (this !is T) {
            throw ClassCastException("Cannot cast $this to ${T::class.simpleName}")
        }

        return this
    }
}