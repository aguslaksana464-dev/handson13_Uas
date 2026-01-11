package org.example.app.ui

import ui.MainFrame
import javax.swing.*
import java.awt.*

class LoginFrame : JFrame("Login") {

    init {
        setSize(300, 200)
        defaultCloseOperation = EXIT_ON_CLOSE
        setLocationRelativeTo(null)
        layout = BorderLayout()

        val title = JLabel("Habit Tracker", SwingConstants.CENTER)
        title.font = Font("Arial", Font.BOLD, 18)

        val loginButton = JButton("Login")
        loginButton.addActionListener {
            MainFrame().isVisible = true
            dispose()
        }

        add(title, BorderLayout.CENTER)
        add(loginButton, BorderLayout.SOUTH)
    }
}
