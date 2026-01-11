package service

import db.database
import java.time.LocalDate

object streakService {

    fun currentStreak(habitId: Int): Int {
        val sql = """
            SELECT log_date
            FROM habit_logs
            WHERE habit_id = ? AND completed = 1
            ORDER BY log_date DESC
        """

        database.getConnection().use { conn ->
            conn.prepareStatement(sql).use { ps ->
                ps.setInt(1, habitId)
                val rs = ps.executeQuery()

                var streak = 0
                var expected = LocalDate.now()

                while (rs.next()) {
                    val date = rs.getDate("log_date").toLocalDate()
                    if (date == expected) {
                        streak++
                        expected = expected.minusDays(1)
                    } else break
                }
                return streak
            }
        }
    }
}
