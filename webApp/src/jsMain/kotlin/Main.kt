import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.example.otuskmp.CopyToClipboardManagerImpl
import com.example.otuskmp.StopwatchViewModel
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.renderComposable

fun main() {
    renderComposable("root") {
        val viewModel =
            remember { StopwatchViewModel(copyToClipboardManager = CopyToClipboardManagerImpl()) }
        val uiState by viewModel.uiState.collectAsState()

        Content(
            formattedTime = uiState.formattedTime,
            onStartClicked = viewModel::onStartClicked,
            onStopClicked = viewModel::onStopClicked,
            onCopyToClipboard = viewModel::onCopyToClipboard
        )
    }
}

@Composable
private fun Content(
    formattedTime: String,
    onStartClicked: () -> Unit,
    onStopClicked: () -> Unit,
    onCopyToClipboard: () -> Unit,
) {
    Div({
        style {
            property("align-items", "center")
            property("box-sizing", "border-box")
            property("display", "flex")
            property("font-family", "Roboto, Arial, sans-serif")
            property("height", "100vh")
            property("justify-content", "center")
            property("width", "100%")
        }
    }) {
        Div({
            style {
                property("align-items", "center")
                property("display", "flex")
                property("flex-direction", "column")
            }
        }) {
            Div({
                style {
                    property("color", "#1d1b20")
                    property("font-size", "28px")
                    property("font-weight", "400")
                    property("line-height", "36px")
                }
            }) {
                Text(formattedTime)
            }

            Div({
                style {
                    property("display", "flex")
                    property("gap", "8px")
                    property("margin-top", "16px")
                }
            }) {
                StopwatchButton("Start", onStartClicked)
                StopwatchButton("Stop", onStopClicked)
                StopwatchButton("Copy", onCopyToClipboard)
            }
        }
    }
}

@Composable
private fun StopwatchButton(text: String, onClick: () -> Unit) {
    Button(attrs = {
        onClick {
            onClick()
        }
        style {
            property("appearance", "none")
            property("background", "transparent")
            property("border", "none")
            property("border-radius", "4px")
            property("color", "#6200ee")
            property("cursor", "pointer")
            property("font", "500 14px Roboto, Arial, sans-serif")
            property("min-height", "40px")
            property("min-width", "64px")
            property("padding", "8px 12px")
        }
    }) {
        Text(text)
    }
}
