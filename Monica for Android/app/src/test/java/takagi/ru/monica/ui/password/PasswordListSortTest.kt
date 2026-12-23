package takagi.ru.monica.ui.password

import org.junit.Assert.assertEquals
import org.junit.Test
import takagi.ru.monica.data.PasswordEntry
import takagi.ru.monica.data.PasswordListSort
import takagi.ru.monica.data.PasswordPageContentType
import java.util.Date

class PasswordListSortTest {

    private fun entry(id: Long, title: String, created: Long, updated: Long) = PasswordEntry(
        id = id,
        title = title,
        username = "",
        password = "",
        website = "",
        createdAt = Date(created),
        updatedAt = Date(updated)
    )

    private fun sortedGroupKeys(sort: PasswordListSort): List<String> {
        val groups = linkedMapOf(
            "a" to listOf(entry(1, "Beta", 200, 500)),
            "b" to listOf(entry(2, "Alpha", 100, 300)),
            "c" to listOf(entry(3, "Gamma", 300, 100))
        )
        return buildPasswordPageListItems(
            selectedContentTypes = setOf(PasswordPageContentType.PASSWORD),
            groupedPasswords = groups,
            supplementaryItems = emptyList(),
            groupMode = "title",
            sort = sort
        ).map { it.key }
    }

    @Test fun `default sort keeps grouped order`() {
        assertEquals(listOf("group:a", "group:b", "group:c"), sortedGroupKeys(PasswordListSort.DEFAULT))
    }

    @Test fun `title sort orders groups alphabetically`() {
        assertEquals(listOf("group:b", "group:a", "group:c"), sortedGroupKeys(PasswordListSort.TITLE_ASC))
        assertEquals(listOf("group:c", "group:a", "group:b"), sortedGroupKeys(PasswordListSort.TITLE_DESC))
    }

    @Test fun `time sorts order groups by created and updated timestamps`() {
        assertEquals(listOf("group:c", "group:a", "group:b"), sortedGroupKeys(PasswordListSort.CREATED_DESC))
        assertEquals(listOf("group:b", "group:a", "group:c"), sortedGroupKeys(PasswordListSort.CREATED_ASC))
        assertEquals(listOf("group:a", "group:b", "group:c"), sortedGroupKeys(PasswordListSort.UPDATED_DESC))
        assertEquals(listOf("group:c", "group:b", "group:a"), sortedGroupKeys(PasswordListSort.UPDATED_ASC))
        assertEquals(listOf("group:a", "group:b", "group:c"), sortedGroupKeys(PasswordListSort.RECENT_DESC))
    }
}