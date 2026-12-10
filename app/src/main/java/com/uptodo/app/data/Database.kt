package com.uptodo.app.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Relation
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.Update
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    /** Key into [com.uptodo.app.ui.components.CategoryIcons]. */
    val icon: String,
    /** Tile background, ARGB. */
    val color: Long,
    /** Icon tint, ARGB. */
    val iconColor: Long,
    val position: Int = 0,
)

@Entity(
    tableName = "tasks",
    foreignKeys = [ForeignKey(
        entity = CategoryEntity::class,
        parentColumns = ["id"],
        childColumns = ["categoryId"],
        onDelete = ForeignKey.SET_NULL,
    )],
    indices = [Index("categoryId"), Index("dueAt"), Index(value = ["externalId"], unique = true)],
)
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String = "",
    /** Epoch millis of the task's date and time, or null when it has none. */
    val dueAt: Long? = null,
    val categoryId: Long? = null,
    /** 1 (highest) to 10, or null for "Default". */
    val priority: Int? = null,
    val completed: Boolean = false,
    val completedAt: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    /** Set for tasks imported from the device calendar, to avoid importing twice. */
    val externalId: String? = null,
)

@Entity(
    tableName = "subtasks",
    foreignKeys = [ForeignKey(
        entity = TaskEntity::class,
        parentColumns = ["id"],
        childColumns = ["taskId"],
        onDelete = ForeignKey.CASCADE,
    )],
    indices = [Index("taskId")],
)
data class SubTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val taskId: Long,
    val title: String,
    val done: Boolean = false,
)

@Entity(tableName = "focus_sessions", indices = [Index("startedAt")])
data class FocusSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val startedAt: Long,
    val endedAt: Long,
)

data class TaskWithDetails(
    @Embedded val task: TaskEntity,
    @Relation(parentColumn = "categoryId", entityColumn = "id") val category: CategoryEntity?,
    @Relation(parentColumn = "id", entityColumn = "taskId") val subtasks: List<SubTaskEntity>,
)

@Dao
interface CategoryDao {
    @Query("SELECT * FROM categories ORDER BY position, id")
    fun observeAll(): Flow<List<CategoryEntity>>

    @Query("SELECT COALESCE(MAX(position), 0) FROM categories")
    suspend fun maxPosition(): Int

    @Insert
    suspend fun insert(category: CategoryEntity): Long

    @Delete
    suspend fun delete(category: CategoryEntity)
}

@Dao
interface TaskDao {
    @Transaction
    @Query("SELECT * FROM tasks ORDER BY CASE WHEN dueAt IS NULL THEN 1 ELSE 0 END, dueAt, createdAt")
    fun observeAll(): Flow<List<TaskWithDetails>>

    @Transaction
    @Query("SELECT * FROM tasks WHERE id = :id")
    fun observe(id: Long): Flow<TaskWithDetails?>

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun get(id: Long): TaskEntity?

    @Query("SELECT * FROM tasks WHERE completed = 0 AND dueAt > :now")
    suspend fun upcoming(now: Long): List<TaskEntity>

    @Query("SELECT externalId FROM tasks WHERE externalId IS NOT NULL")
    suspend fun externalIds(): List<String>

    @Insert
    suspend fun insert(task: TaskEntity): Long

    @Update
    suspend fun update(task: TaskEntity)

    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun delete(id: Long)

    @Insert
    suspend fun insertSubTask(subTask: SubTaskEntity): Long

    @Update
    suspend fun updateSubTask(subTask: SubTaskEntity)

    @Query("DELETE FROM subtasks WHERE id = :id")
    suspend fun deleteSubTask(id: Long)

    @Query("DELETE FROM subtasks WHERE taskId = :taskId")
    suspend fun deleteSubTasksFor(taskId: Long)
}

@Dao
interface FocusDao {
    @Query("SELECT * FROM focus_sessions WHERE endedAt >= :from ORDER BY startedAt")
    fun observeSince(from: Long): Flow<List<FocusSessionEntity>>

    @Insert
    suspend fun insert(session: FocusSessionEntity): Long
}

@Database(
    entities = [CategoryEntity::class, TaskEntity::class, SubTaskEntity::class, FocusSessionEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun categories(): CategoryDao
    abstract fun tasks(): TaskDao
    abstract fun focus(): FocusDao

    companion object {
        /** The categories shown in the design's "Choose Category" modal, with their tile and icon colours. */
        val DEFAULT_CATEGORIES = listOf(
            Triple("Grocery", "bread", 0xFFCCFF80 to 0xFF21A300),
            Triple("Work", "briefcase", 0xFFFF9680 to 0xFFA31D00),
            Triple("Sport", "sport", 0xFF80FFFF to 0xFF00A32F),
            Triple("Design", "design", 0xFF80FFD9 to 0xFF00A372),
            Triple("University", "university", 0xFF809CFF to 0xFF0055A3),
            Triple("Social", "megaphone", 0xFFFF80EB to 0xFFA30089),
            Triple("Music", "music", 0xFFFC80FF to 0xFFA000A3),
            Triple("Health", "heartbeat", 0xFF80FFA3 to 0xFF00A3A3),
            Triple("Movie", "video", 0xFF80D1FF to 0xFF0069A3),
            Triple("Home", "home", 0xFFFFCC80 to 0xFFA36200),
        )

        fun build(context: Context): AppDatabase =
            Room.databaseBuilder(context, AppDatabase::class.java, "uptodo.db")
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        DEFAULT_CATEGORIES.forEachIndexed { i, (name, icon, colors) ->
                            db.execSQL(
                                "INSERT INTO categories (name, icon, color, iconColor, position) VALUES (?, ?, ?, ?, ?)",
                                arrayOf<Any>(name, icon, colors.first, colors.second, i),
                            )
                        }
                    }
                })
                .build()
    }
}
