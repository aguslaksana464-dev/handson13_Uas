package service

import Model.Habit
import Model.Period
import db.habitDao

object habitservice {

    fun addHabit(name: String, target: Int, period: Period) {
        habitDao.insert(
            Habit(
                name = name,
                target = target,
                period = period
            )
        )
    }

    fun getAll(): List<Habit> = habitDao.getAll()
}
