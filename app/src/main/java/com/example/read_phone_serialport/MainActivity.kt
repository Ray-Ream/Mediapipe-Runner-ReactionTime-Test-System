package com.example.read_phone_serialport

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.read_phone_serialport.ui.theme.PresenterKeyDemoTheme

enum class BgState {
    RED, YELLOW, GREEN
}

@Composable
fun PresenterKeyScreen(
    keyState: State<String>,
    bgState: BgState
) {
    val bgColor = when (bgState) {
        BgState.RED -> Color.Red
        BgState.YELLOW -> Color.Yellow
        BgState.GREEN -> Color.Green
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "請按下簡報筆按鍵", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "偵測到按鍵：${keyState.value}",
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

class MainActivity : ComponentActivity() {

    private val keyEventState = mutableStateOf("尚未按下按鍵")
    private val bgState = mutableStateOf(BgState.RED)
    private var acceptingInput = mutableStateOf(true)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PresenterKeyDemoTheme {
                PresenterKeyScreen(keyState = keyEventState, bgState = bgState.value)
            }
        }
    }

    @SuppressLint("RestrictedApi")
    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN && acceptingInput.value) {
            when (event.keyCode) {
                KeyEvent.KEYCODE_DPAD_RIGHT -> {
                    keyEventState.value = "右鍵（下一頁）"
                    when (bgState.value) {
                        BgState.RED -> bgState.value = BgState.YELLOW
                        BgState.YELLOW -> {
                            bgState.value = BgState.GREEN
                            acceptingInput.value = false
                            resetAfterDelay()
                        }
                        BgState.GREEN -> { /* 不處理 */ }
                    }
                    return true
                }

                KeyEvent.KEYCODE_DPAD_LEFT -> {
                    keyEventState.value = "左鍵（上一頁）"
                    when (bgState.value) {
                        BgState.YELLOW -> bgState.value = BgState.RED
                        BgState.RED -> { /* 已是最左，不處理 */ }
                        BgState.GREEN -> { /* 綠色階段不接受任何按鍵 */ }
                    }
                    return true
                }

                else -> {
                    keyEventState.value = "未知按鍵：${event.keyCode}"
                    return true
                }
            }
        }
        return super.dispatchKeyEvent(event)
    }

    private fun resetAfterDelay() {
        val scope = (this as ComponentActivity).lifecycleScope
        scope.launch {
            delay(2000) // 2 秒後重置
            bgState.value = BgState.RED
            acceptingInput.value = true
            keyEventState.value = "尚未按下按鍵"
        }
    }
}
