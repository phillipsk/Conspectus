import org.jetbrains.compose.web.renderComposable
import email.kevinphillips.conspectus.App

fun main() {
    renderComposable(rootElementId = "root") {
        App()
    }
}
