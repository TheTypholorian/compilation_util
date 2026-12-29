package net.typho.compilation_util.java.parser

import net.typho.standard_util.collection.StringNamed

class KeywordType(
    override val name: String
) : StringNamed {
    override fun toString() = name

    companion object {
        @JvmField
        val ABSTRACT = KeywordType("abstract")
        @JvmField
        val ASSERT = KeywordType("assert")
        @JvmField
        val BOOLEAN = KeywordType("boolean")
        @JvmField
        val BREAK = KeywordType("break")
        @JvmField
        val BYTE = KeywordType("byte")
        @JvmField
        val CASE = KeywordType("case")
        @JvmField
        val CATCH = KeywordType("catch")
        @JvmField
        val CHAR = KeywordType("char")
        @JvmField
        val CLASS = KeywordType("class")
        @JvmField
        val CONTINUE = KeywordType("continue")
        @JvmField
        val CONST = KeywordType("const")
        @JvmField
        val DEFAULT = KeywordType("default")
        @JvmField
        val DO = KeywordType("do")
        @JvmField
        val DOUBLE = KeywordType("double")
        @JvmField
        val ELSE = KeywordType("else")
        @JvmField
        val ENUM = KeywordType("enum")
        @JvmField
        val EXPORTS = KeywordType("exports")
        @JvmField
        val EXTENDS = KeywordType("extends")
        @JvmField
        val FALSE = KeywordType("false")
        @JvmField
        val FINAL = KeywordType("final")
        @JvmField
        val FINALLY = KeywordType("finally")
        @JvmField
        val FLOAT = KeywordType("float")
        @JvmField
        val FOR = KeywordType("for")
        @JvmField
        val GOTO = KeywordType("goto")
        @JvmField
        val IF = KeywordType("if")
        @JvmField
        val IMPLEMENTS = KeywordType("implements")
        @JvmField
        val IMPORT = KeywordType("import")
        @JvmField
        val INSTANCE = KeywordType("instance")
        @JvmField
        val INT = KeywordType("int")
        @JvmField
        val INTERFACE = KeywordType("interface")
        @JvmField
        val LONG = KeywordType("long")
        @JvmField
        val MODULE = KeywordType("module")
        @JvmField
        val NATIVE = KeywordType("native")
        @JvmField
        val NEW = KeywordType("new")
        @JvmField
        val NON_SEALED = KeywordType("non_sealed") // the dash turns 1 token into 3, so I changed it to an underscore
        @JvmField
        val NULL = KeywordType("null")
        @JvmField
        val OPEN = KeywordType("open")
        @JvmField
        val OPENS = KeywordType("opens")
        @JvmField
        val PACKAGE = KeywordType("package")
        @JvmField
        val PERMITS = KeywordType("permits")
        @JvmField
        val PRIVATE = KeywordType("private")
        @JvmField
        val PROTECTED = KeywordType("protected")
        @JvmField
        val PROVIDES = KeywordType("provides")
        @JvmField
        val PUBLIC = KeywordType("public")
        @JvmField
        val RECORD = KeywordType("record")
        @JvmField
        val REQUIRES = KeywordType("requires")
        @JvmField
        val RETURN = KeywordType("return")
        @JvmField
        val SEALED = KeywordType("sealed")
        @JvmField
        val SHORT = KeywordType("short")
        @JvmField
        val STATIC = KeywordType("static")
        @JvmField
        val STRICTFP = KeywordType("strictfp")
        @JvmField
        val SUPER = KeywordType("super")
        @JvmField
        val SWITCH = KeywordType("switch")
        @JvmField
        val SYNCHRONIZED = KeywordType("synchronized")
        @JvmField
        val THIS = KeywordType("this")
        @JvmField
        val THROW = KeywordType("throw")
        @JvmField
        val THROWS = KeywordType("throws")
        @JvmField
        val TO = KeywordType("to")
        @JvmField
        val TRANSIENT = KeywordType("transient")
        @JvmField
        val TRANSITIVE = KeywordType("transitive")
        @JvmField
        val TRUE = KeywordType("true")
        @JvmField
        val TRY = KeywordType("try")
        @JvmField
        val USES = KeywordType("uses")
        @JvmField
        val VAR = KeywordType("var")
        @JvmField
        val VOID = KeywordType("void")
        @JvmField
        val VOLATILE = KeywordType("volatile")
        @JvmField
        val WHEN = KeywordType("when")
        @JvmField
        val WITH = KeywordType("with")
        @JvmField
        val WHILE = KeywordType("while")
        @JvmField
        val YIELD = KeywordType("yield")
    }
}