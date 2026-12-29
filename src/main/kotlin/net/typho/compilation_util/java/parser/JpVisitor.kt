package net.typho.compilation_util.java.parser

import net.typho.compilation_util.java.JPath

interface JpVisitor {
    fun visitPackage(keyword: JpValue<KeywordType>, path: JpValue<JPath>) {
    }

    fun visitImport(keyword: JpValue<KeywordType>, path: JpValue<JPath>) {
    }

    fun visitError(error: JpValue<String>) {
    }
}