package dev.detekt.rules.style

/**
 * Used by [UnusedImportSpec] as a library class: the test snippets see the compiled test classes on the classpath,
 * so this internal enum is not visible to them. The entry with a body is compiled to its own class.
 */
internal enum class InternalEnumWithEntryBody {
    PLAIN,
    WITH_BODY {
        override fun toString() = "with body"
    },
}
