

import java.io.File
import java.util.Properties

object Secrets {
    private val properties = Properties()

    init {
        val file = File("local.properties")
        if (file.exists()) {
            file.inputStream().use { properties.load(it) }
        }
    }

    val token: String = properties.getProperty("BOT_TOKEN")
        ?: System.getenv("BOT_TOKEN")
        ?: error("BOT_TOKEN не найден ни в local.properties, ни в переменных окружения")
}