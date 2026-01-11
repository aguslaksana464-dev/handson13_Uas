import db.Migration
import ui.MainFrame
import javax.swing.SwingUtilities

fun main() {
    SwingUtilities.invokeLater {
        Migration.createTables()
        MainFrame()
    }
}
