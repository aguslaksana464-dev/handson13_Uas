package db

import java.sql.Connection
import java.sql.DriverManager

object database {

    private const val URL = "jdbc:sqlite:habit.db"

    fun getConnection(): Connection {
        return DriverManager.getConnection(URL)
    }
}
