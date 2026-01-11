package ui

import Model.Habit
import service.habitservice
import service.progresService
import service.streakService
import java.awt.BorderLayout
import java.awt.GridLayout
import javax.swing.*

class HabitPanel : JPanel(BorderLayout()) {

    private val listPanel = JPanel(GridLayout(0, 1))

    init {
        val topBar = JPanel()
        val addButton = JButton("➕ Tambah Habit")

        addButton.addActionListener {
            AddHabitDialog {
                refresh()
            }
        }

        topBar.add(addButton)
        add(topBar, BorderLayout.NORTH)

        add(JScrollPane(listPanel), BorderLayout.CENTER)

        refresh()
    }

    private fun refresh() {
        listPanel.removeAll()

        val habits = habitservice.getAll()
        for (habit in habits) {
            listPanel.add(createHabitRow(habit))
        }

        revalidate()
        repaint()
    }

    private fun createHabitRow(habit: Habit): JPanel {
        val panel = JPanel(BorderLayout())

        val checkBox = JCheckBox(habit.name)
        val streakLabel = JLabel("🔥 ${streakService.currentStreak(habit.id)}")

        checkBox.addActionListener {
            progresService.toggleToday(habit.id, checkBox.isSelected)
            streakLabel.text = "🔥 ${streakService.currentStreak(habit.id)}"
        }

        panel.add(checkBox, BorderLayout.WEST)
        panel.add(streakLabel, BorderLayout.EAST)

        return panel
    }
}
