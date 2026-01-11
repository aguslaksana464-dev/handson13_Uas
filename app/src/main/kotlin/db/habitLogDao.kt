package db

import java.sql.Date

object habitLogDao {

    fun exists(habitId: Int, date: Date): Boolean {
        val sql = """
            SELECT 1 FROM habit_logs
            WHERE habit_id = ? AND log_date = ?
        """

        database.getConnection().use { conn ->
            conn.prepareStatement(sql).use { ps ->
                ps.setInt(1, habitId)
                ps.setDate(2, date)
                return ps.executeQuery().next()
            }
        }
    }

    fun insert(habitId: Int, date: Date, completed: Boolean) {
        val sql = """
            INSERT INTO habit_logs (habit_id, log_date, completed)
            VALUES (?, ?, ?)
        """

        database.getConnection().use { conn ->
            conn.prepareStatement(sql).use { ps ->
                ps.setInt(1, habitId)
                ps.setDate(2, date)
                ps.setInt(3, if (completed) 1 else 0)
                ps.executeUpdate()
            }
        }
    }

    fun update(habitId: Int, date: Date, completed: Boolean) {
        val sql = """
            UPDATE habit_logs
            SET completed = ?
            WHERE habit_id = ? AND log_date = ?
        """

        database.getConnection().use { conn ->
            conn.prepareStatement(sql).use { ps ->
                ps.setInt(1, if (completed) 1 else 0)
                ps.setInt(2, habitId)
                ps.setDate(3, date)
                ps.executeUpdate()
            }
        }
    }
}
