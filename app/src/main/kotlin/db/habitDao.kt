package db

import Model.Habit
import Model.Period

object habitDao {

    fun insert(habit: Habit) {
        val sql = """
            INSERT INTO habit (name, target, period)
            VALUES (?, ?, ?)
        """

        database.getConnection().use { conn ->
            conn.prepareStatement(sql).use { ps ->
                ps.setString(1, habit.name)
                ps.setInt(2, habit.target)
                ps.setString(3, habit.period.name)
                ps.executeUpdate()
            }
        }
    }

    fun getAll(): List<Habit> {
        val list = mutableListOf<Habit>()

        database.getConnection().use { conn ->
            conn.createStatement().use { stmt ->
                val rs = stmt.executeQuery("SELECT * FROM habit")

                while (rs.next()) {
                    list.add(
                        Habit(
                            id = rs.getInt("id"),
                            name = rs.getString("name"),
                            target = rs.getInt("target"),
                            period = Period.valueOf(rs.getString("period"))
                        )
                    )
                }
            }
        }
        return list
    }
}
