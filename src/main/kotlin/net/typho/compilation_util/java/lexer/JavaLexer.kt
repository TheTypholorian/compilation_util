package net.typho.compilation_util.java.lexer

import net.typho.compilation_util.java.JPath
import net.typho.compilation_util.java.parser.JavaParser
import net.typho.compilation_util.java.parser.JpValue
import net.typho.compilation_util.java.parser.JpVisitor
import net.typho.compilation_util.java.parser.KeywordType
import net.typho.standard_util.collection.parsingIterator
import net.typho.standard_util.string.subView
import kotlin.io.path.Path
import kotlin.io.path.absolute
import kotlin.io.path.readText

open class JavaLexer {
    companion object {
        @JvmStatic
        fun Char.isJavaPunctuation() = !isWhitespace() && !isLetterOrDigit() && this != '"' && this != '_'

        @JvmStatic
        fun main(args: Array<String>) {
            val name = "JavaTest.java"
            val input = Path("").absolute().parent.resolve("compilation_util").resolve("tests").resolve(name).readText()

            val file = JavaLexer().process(input)
            JavaParser().readFile(file, object : JpVisitor {
                override fun visitPackage(
                    keyword: JpValue<KeywordType>,
                    path: JpValue<JPath>
                ) {
                    println("Package $keyword $path")
                }

                override fun visitImport(
                    keyword: JpValue<KeywordType>,
                    path: JpValue<JPath>
                ) {
                    println("Import $keyword $path")
                }

                override fun visitError(error: JpValue<String>) {
                    println("Error $error")
                }
            })

            /*
            tokens.forEach { println(it) }
            println()
            println(file)
            println()

            val path = Path("C:\\Users\\evan\\Desktop\\extracted\\jars")
            val libPath = Path("").absolute().parent.resolve(Path("compilation_util\\test_lib\\build\\libs\\test_lib-1.0.0.jar"))
            val jars = (path.listDirectoryEntries().plusElement(libPath)).map { ClassLookup.Jar(it.toFile()) }
            val lookup = MultiClassLookup.Supplier(jars)
            JavaAnalyzer.analyze(file, lookup)
             */
        }
    }

    @JvmOverloads
    fun process(input: CharSequence, output: MutableList<JlToken> = mutableListOf()): JlFile {
        val iterator = input.parsingIterator()

        while (iterator.hasNext()) {
            iterator.skipUntil { index, char -> !char.isWhitespace() } ?: break

            if (iterator.peek().isJavaPunctuation()) { // Slashes are a special character
                if (iterator.currentMatches("//")) {
                    val startIndex1 = iterator.index
                    iterator.index += 2
                    val startIndex2 = iterator.index

                    iterator.skipUntil { index, char -> char == '\n' }

                    val endIndex = iterator.index

                    output.add(JlComment(iterator.text.subView(startIndex1..endIndex), iterator.text.subView(startIndex2..endIndex), false))
                } else if (iterator.currentMatches("/*")) {
                    val startIndex1 = iterator.index
                    iterator.index += 2
                    val startIndex2 = iterator.index

                    iterator.skipUntil { index, char -> iterator.currentMatches("*/") }

                    val endIndex2 = iterator.index
                    iterator.index += 2
                    val endIndex1 = iterator.index

                    output.add(JlComment(iterator.text.subView(startIndex1..endIndex1), iterator.text.subView(startIndex2..endIndex2), true))
                } else {
                    output.add(JlPunctuation(iterator.text, iterator.index))
                    iterator.next()
                }

                continue
            }

            if (iterator.peek().isDigit()) {
                val startIndex = iterator.index
                iterator.skipUntilOrEnd { index, char ->
                    val char = char.lowercaseChar() // TODO read numbers properly here
                    !(char.isDigit() || char == 'x' || char == 'p' || char == 'L' || char == '.' || char == '-' || char == '+' || char == '_' || char in 'a'..'f')
                }
                val endIndex = iterator.index
                output.add(JlNumber(iterator.text.subView(startIndex..endIndex)))

                continue
            }

            val fork = iterator.fork()
            val wordStart = fork.index
            val word = fork.takeUntilOrEnd { index, char -> char.isWhitespace() || char.isJavaPunctuation() }
            val wordEnd = fork.index

            if (word.isBlank()) {
                continue
            }

            when {
                word[0] == '"' || word[0] == '\'' -> {
                    val quote = word[0]

                    if (iterator.currentMatches("\"\"\"")) {
                        val startIndex1 = iterator.index
                        iterator.index += 3
                        val startIndex2 = iterator.index

                        var escaped = false
                        iterator.skipUntil { index, char ->
                            if (char == '\\') {
                                escaped = true
                                false
                            } else if (escaped) {
                                escaped = false
                                false
                            } else {
                                iterator.currentMatches("\"\"\"")
                            }
                        } ?: output.add(JlError(iterator.text.subView(startIndex1..iterator.index), "Unterminated string")).also { break }

                        val endIndex2 = iterator.index
                        iterator.index += 3
                        val endIndex1 = iterator.index

                        output.add(JlText(iterator.text.subView(startIndex1..endIndex1), iterator.text.subView(startIndex2..endIndex2), "\"\"\""))
                    } else {
                        val startIndex1 = iterator.index++
                        val startIndex2 = iterator.index

                        var escaped = false
                        iterator.skipUntil { index, char ->
                            if (char == '\n') {
                                output.add(JlError(iterator.text.subView(startIndex1..iterator.index), "Unterminated string"))
                                false
                            } else if (char == '\\') {
                                escaped = true
                                false
                            } else if (escaped) {
                                escaped = false
                                false
                            } else {
                                char == quote
                            }
                        } ?: output.add(JlError(iterator.text.subView(startIndex1..iterator.index), "Unterminated string")).also { break }

                        val endIndex2 = iterator.index++
                        val endIndex1 = iterator.index

                        output.add(JlText(iterator.text.subView(startIndex1..endIndex1), iterator.text.subView(startIndex2..endIndex2), quote.toString()))
                    }
                }
                else -> {
                    output.add(JlIdentifier(iterator.text.subView(wordStart..wordEnd)))
                    fork.merge()
                }
            }
        }

        return JlFile(input, output)
    }
}