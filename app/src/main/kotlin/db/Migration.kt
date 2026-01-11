package db

object Migration {

    fun createTables() {
        database.getConnection().use { conn ->
            conn.createStatement().use { stmt ->

                stmt.execute("""
                    CREATE TABLE IF NOT EXISTS habit (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL,
                        target INTEGER NOT NULL,
                        period TEXT NOT NULL
                    )
                """)

                stmt.execute("""
                    CREATE TABLE IF NOT EXISTS habit_logs (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        habit_id INTEGER NOT NULL,
                        log_date DATE NOT NULL,
                        completed INTEGER NOT NULL,
                        FOREIGN KEY (habit_id) REFERENCES habit(id)
                    )
                """)
            }
        }
    }
}
