import db.Migration
import javax.swing.SwingUtilities

fun main() {
    SwingUtilities.invokeLater {
        Migration.createTables()
        println("Aplikasi Habit Tracker siap 🚀")
    }
}
