package com.juniordev.daniq.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.juniordev.daniq.core.database.converters.DateConverters
import com.juniordev.daniq.core.database.dao.*
import com.juniordev.daniq.core.database.entities.*

@Database(
    entities = [
        UsuarioEntity::class,
        IngresoEntity::class,
        CategoriaEntity::class,
        BolsilloEntity::class,
        PresupuestoMensualEntity::class,
        GastoEntity::class,
        ConfiguracionEntity::class,
        NotificacionLogEntity::class,
        MovimientoBolsilloEntity::class
    ],
    version = 9,
    exportSchema = false
)
@TypeConverters(DateConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
    abstract fun ingresoDao(): IngresoDao
    abstract fun gastoDao(): GastoDao
    abstract fun categoriaDao(): CategoriaDao
    abstract fun bolsilloDao(): BolsilloDao
    abstract fun movimientoBolsilloDao(): MovimientoBolsilloDao
    abstract fun configuracionDao(): com.juniordev.daniq.core.database.dao.ConfiguracionDao

    companion object {
        @Volatile
        private var INSTANCIA: AppDatabase? = null

        private val MIGRATION_8_9 = object : androidx.room.migration.Migration(8, 9) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `bolsillos` ADD COLUMN `finalized_at` INTEGER")
            }
        }

        private val MIGRATION_6_7 = object : androidx.room.migration.Migration(6, 7) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `bolsillos` ADD COLUMN `completado` INTEGER NOT NULL DEFAULT 0")
            }
        }

        private val MIGRATION_7_8 = object : androidx.room.migration.Migration(7, 8) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `bolsillos` ADD COLUMN `status` TEXT NOT NULL DEFAULT 'ACTIVE'")
            }
        }

        private val MIGRATION_5_6 = object : androidx.room.migration.Migration(5, 6) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL("DROP TABLE IF EXISTS bolsillo_metas")
                db.execSQL("CREATE TABLE IF NOT EXISTS `bolsillos_new` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `usuario_id` INTEGER, `nombre` TEXT NOT NULL, `imagen` TEXT, `color` TEXT, `meta_monto` INTEGER, `saldo_actual` INTEGER NOT NULL DEFAULT 0, `created_at` INTEGER, `deleted_at` INTEGER, FOREIGN KEY(`usuario_id`) REFERENCES `usuario`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
                db.execSQL("INSERT INTO `bolsillos_new` (id, usuario_id, nombre, imagen, color, meta_monto, created_at, deleted_at) SELECT id, usuario_id, nombre, imagen, color, CAST(meta_monto AS INTEGER), created_at, deleted_at FROM `bolsillos`")
                db.execSQL("DROP TABLE `bolsillos`")
                db.execSQL("ALTER TABLE `bolsillos_new` RENAME TO `bolsillos`")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_bolsillos_usuario_id` ON `bolsillos` (`usuario_id`)")
                db.execSQL("CREATE TABLE IF NOT EXISTS `ingresos_new` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `usuario_id` INTEGER, `bolsillo_id` INTEGER, `monto` INTEGER NOT NULL, `descripcion` TEXT, `fecha` INTEGER NOT NULL, `created_at` INTEGER, `deleted_at` INTEGER, FOREIGN KEY(`usuario_id`) REFERENCES `usuario`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE, FOREIGN KEY(`bolsillo_id`) REFERENCES `bolsillos`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL )")
                db.execSQL("INSERT INTO `ingresos_new` (id, usuario_id, monto, descripcion, fecha, created_at, deleted_at) SELECT id, usuario_id, CAST(monto AS INTEGER), descripcion, fecha, created_at, deleted_at FROM `ingresos`")
                db.execSQL("DROP TABLE `ingresos`")
                db.execSQL("ALTER TABLE `ingresos_new` RENAME TO `ingresos`")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_ingresos_usuario_id` ON `ingresos` (`usuario_id`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_ingresos_bolsillo_id` ON `ingresos` (`bolsillo_id`)")
                db.execSQL("CREATE TABLE IF NOT EXISTS `gastos_new` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `usuario_id` INTEGER, `categoria_id` INTEGER NOT NULL, `bolsillo_id` INTEGER, `monto` INTEGER NOT NULL, `descripcion` TEXT, `fecha` INTEGER NOT NULL, `tipo_transaccion` TEXT NOT NULL, `frecuencia` TEXT NOT NULL, `created_at` INTEGER, `deleted_at` INTEGER, FOREIGN KEY(`usuario_id`) REFERENCES `usuario`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE, FOREIGN KEY(`categoria_id`) REFERENCES `categorias`(`id`) ON UPDATE NO ACTION ON DELETE RESTRICT, FOREIGN KEY(`bolsillo_id`) REFERENCES `bolsillos`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
                db.execSQL("INSERT INTO `gastos_new` (id, usuario_id, categoria_id, bolsillo_id, monto, descripcion, fecha, tipo_transaccion, frecuencia, created_at, deleted_at) SELECT id, usuario_id, categoria_id, bolsillo_id, CAST(monto AS INTEGER), descripcion, fecha, tipo_transaccion, frecuencia, created_at, deleted_at FROM `gastos`")
                db.execSQL("DROP TABLE `gastos`")
                db.execSQL("ALTER TABLE `gastos_new` RENAME TO `gastos`")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_gastos_usuario_id` ON `gastos` (`usuario_id`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_gastos_categoria_id` ON `gastos` (`categoria_id`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_gastos_bolsillo_id` ON `gastos` (`bolsillo_id`)")
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS `movimientos_bolsillo` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, 
                        `bolsillo_id` INTEGER NOT NULL, 
                        `monto` INTEGER NOT NULL, 
                        `tipo` TEXT NOT NULL, 
                        `descripcion` TEXT NOT NULL, 
                        `fecha` INTEGER NOT NULL, 
                        FOREIGN KEY(`bolsillo_id`) REFERENCES `bolsillos`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE 
                    )
                """)
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_movimientos_bolsillo_bolsillo_id` ON `movimientos_bolsillo` (`bolsillo_id`)")
            }
        }

        fun obtenerInstancia(contexto: Context): AppDatabase {
            return INSTANCIA ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    contexto.applicationContext,
                    AppDatabase::class.java,
                    "daniq_db"
                )
                .addMigrations(MIGRATION_5_6, MIGRATION_6_7, MIGRATION_7_8, MIGRATION_8_9)
                .fallbackToDestructiveMigration()
                .build()
                INSTANCIA = instancia
                instancia
            }
        }
    }
}
