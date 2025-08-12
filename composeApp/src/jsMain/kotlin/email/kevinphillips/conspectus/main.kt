import org.jetbrains.compose.web.renderComposable
import org.jetbrains.compose.web.dom.*
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.attributes.*

fun main() {
    renderComposable(rootElementId = "root") {
        Div({
            style {
                display(DisplayStyle.Flex)
                flexDirection(FlexDirection.Column)
                alignItems(AlignItems.Center)
                justifyContent(JustifyContent.Center)
                height(100.vh)
                backgroundColor(Color("#e3f2fd"))
                padding(20.px)
            }
        }) {
            H1({
                style {
                    color(Color("#1976d2"))
                    marginBottom(20.px)
                }
            }) {
                Text("Welcome to Conspectus")
            }
            
            P({
                style {
                    fontSize(18.px)
                    color(Color("#424242"))
                    marginBottom(30.px)
                }
            }) {
                Text("Your Kotlin Compose Multiplatform Web App")
            }
            
            Button({
                style {
                    backgroundColor(Color("#1976d2"))
                    color(Color.white)
                    border(0.px)
                    padding(12.px, 24.px)
                    borderRadius(6.px)
                    fontSize(16.px)
                    cursor("pointer")
                }
                onClick { 
                    js("window.alert('Hello from Kotlin Compose for Web!')")
                }
            }) {
                Text("Click Me!")
            }
            
            Div({
                style {
                    marginTop(40.px)
                    padding(20.px)
                    backgroundColor(Color.white)
                    borderRadius(8.px)
                    border(1.px, LineStyle.Solid, Color("#e0e0e0"))
                }
            }) {
                P({
                    style {
                        margin(0.px)
                        color(Color("#666"))
                    }
                }) {
                    Text("Platform: Web with Kotlin/JS")
                }
            }
        }
    }
}
