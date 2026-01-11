package ui

import Model.Period
import service.habitservice
import javax.swing.*
import java.awt.GridLayout

class AddHabitDialog(
    private val onSuccess: () -> Unit
) : JDialog() {

    init {
        title = "Tambah Habit"
        setSize(300, 200)
        layout = GridLayout(4, 2)
        setLocationRelativeTo(null)

        val nameField = JTextField()
        val targetField = JTextField()
        val periodBox = JComboBox(Period.values())

        add(JLabel("Nama Habit"))
        add(nameField)

        add(JLabel("Target"))
        add(targetField)

        add(JLabel("Period"))
        add(periodBox)

        val saveBtn = JButton("Simpan")
        saveBtn.addActionListener {
            habitservice.addHabit(
                name = nameField.text,
                target = targetField.text.toInt(),
                period = periodBox.selectedItem as Period
            )
            onSuccess()
            dispose()
        }

        add(JLabel())
        add(saveBtn)

        isVisible = true
    }
}
