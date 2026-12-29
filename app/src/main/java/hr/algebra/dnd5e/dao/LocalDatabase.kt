package hr.algebra.dnd5e.dao

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import hr.algebra.dnd5e.entity.CharacterEntity
import hr.algebra.dnd5e.entity.ContentEntity


@Database(
    entities = [ContentEntity::class, CharacterEntity::class],
    version = 1,
    exportSchema = false
)
abstract class LocalDatabase : RoomDatabase() {

    abstract fun contentDao(): ContentDao
    abstract fun characterDao(): CharacterDao

    companion object {
        @Volatile
        private var instance: LocalDatabase? = null

        fun getInstance(context: Context): LocalDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(context, LocalDatabase::class.java, "characterhandbook.db")
                    .build()
                    .also { instance = it }
            }
    }
}