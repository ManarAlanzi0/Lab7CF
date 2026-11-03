package sa.edu.iau.csc407

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import sa.edu.iau.csc407.ui.theme.Lab7CourseFeedbackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab7CourseFeedbackTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlannerHomeRoute(
                        onTaskClick = { taskId ->
                            // هنا يمكنك إضافة إجراء عند الضغط على المهمة إذا رغبتِ
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}