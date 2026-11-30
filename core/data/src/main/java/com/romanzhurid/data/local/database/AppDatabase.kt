package com.romanzhurid.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.romanzhurid.data.local.dao.BusEndPointDao
import com.romanzhurid.data.local.dao.BusScheduleDao
import com.romanzhurid.data.local.dao.BusStationListDao
import com.romanzhurid.data.local.dao.BusTimeDao
import com.romanzhurid.data.local.dao.CurrencyDao
import com.romanzhurid.data.local.entity.BusEndPointEntity
import com.romanzhurid.data.local.entity.BusScheduleEntity
import com.romanzhurid.data.local.entity.BusStationListEntity
import com.romanzhurid.data.local.entity.BusTimeEntity
import com.romanzhurid.data.local.entity.CurrencyEntity

@Database(
    entities = [
        CurrencyEntity::class,
        BusEndPointEntity::class,
        BusScheduleEntity::class,
        BusTimeEntity::class,
        BusStationListEntity::class,
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun currencyDao(): CurrencyDao
    abstract fun busStationListDao(): BusStationListDao
    abstract fun busEndPointDao(): BusEndPointDao
    abstract fun busScheduleDao(): BusScheduleDao
    abstract fun busTimeDao(): BusTimeDao

    companion object {
        private const val PREPACKAGED_DB_NAME = "app_database.db"

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `bus_station_list` " +
                        "(`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, " +
                        "`to_station` TEXT, `station_id` TEXT, `is_favorite` INTEGER)"
                )
            }
        }

        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context = context.applicationContext,
                    klass = AppDatabase::class.java,
                    name = PREPACKAGED_DB_NAME
                )
                    .createFromAsset(PREPACKAGED_DB_NAME)
                    .addMigrations(MIGRATION_2_3)
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also {
                        instance = it
                    }
            }
        }
    }
}
