package ui

import javax.swing.JFrame
import javax.swing.JPanel
import java.awt.BorderLayout

class MainFrame : JFrame("Habit Tracker") {

    init {
        defaultCloseOperation = EXIT_ON_CLOSE
        setSize(600, 400)
        layout = BorderLayout()

        add(HabitPanel(), BorderLayout.CENTER)

        setLocationRelativeTo(null)
        isVisible = true
    }
}
