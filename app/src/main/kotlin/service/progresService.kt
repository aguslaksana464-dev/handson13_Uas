package service

import db.database
import db.habitLogDao
import java.sql.Date
import java.time.LocalDate

object progresService {

    fun toggleToday(habitId: Int, completed: Boolean) {
        val today = Date.valueOf(LocalDate.now())

        if (habitLogDao.exists(habitId, today)) {
            habitLogDao.update(habitId, today, completed)
        } else {
            habitLogDao.insert(habitId, today, completed)
        }
    }

    fun totalCompleted(habitId: Int): Int {
        val sql = """
            SELECT COUNT(*) FROM habit_logs
            WHERE habit_id = ? AND completed = 1
        """

        database.getConnection().use { conn ->
            conn.prepareStatement(sql).use { ps ->
                ps.setInt(1, habitId)
                val rs = ps.executeQuery()
                return if (rs.next()) rs.getInt(1) else 0
            }
        }
    }
}
