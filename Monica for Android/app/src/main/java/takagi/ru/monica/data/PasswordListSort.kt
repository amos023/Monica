package takagi.ru.monica.data

/** 密码页列表排序方式；DEFAULT 保留分组与手动拖拽顺序。 */
enum class PasswordListSort {
    DEFAULT,
    RECENT_DESC,
    TITLE_ASC,
    TITLE_DESC,
    CREATED_DESC,
    CREATED_ASC,
    UPDATED_DESC,
    UPDATED_ASC;

    val isAlphabetical: Boolean get() = this == TITLE_ASC || this == TITLE_DESC
    val descending: Boolean
        get() = this == RECENT_DESC || this == TITLE_DESC || this == CREATED_DESC || this == UPDATED_DESC

    companion object {
        fun fromStoredValue(value: String?): PasswordListSort =
            entries.firstOrNull { it.name == value } ?: DEFAULT
    }
}