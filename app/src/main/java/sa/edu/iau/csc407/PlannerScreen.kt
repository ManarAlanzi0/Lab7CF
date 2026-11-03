package sa.edu.iau.csc407

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUIState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // الترحيب ومؤشر التقدم
        Text(
            text = "Hello, ${uiState.name}",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Progress: ${uiState.totalDone} / ${uiState.tasks.size} completed",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // قائمة المهام باستخدام LazyColumn
        LazyColumn {
            items(
                items = uiState.tasks,
                key = { task -> task.id }
            ) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // 5 مهام تجريبية ابتدائية مطلوبة في اللاب
    val initialTasks = listOf(
        StudyTask(1, "Lab 7 Assignment", "CSC 402", false),
        StudyTask(2, "Read Chapter 4", "CSC 402", true),
        StudyTask(3, "Prepare Presentation", "CSC 401", false),
        StudyTask(4, "Quiz Revision", "CSC 402", false),
        StudyTask(5, "Database Project", "CSC 381", true)
    )

    var tasks by remember { mutableStateOf(initialTasks) }
    val name = "Manar"

    PlannerHomeScreen(
        uiState = PlannerUIState(name = name, tasks = tasks),
        onTaskClick = onTaskClick,
        onDoneChange = { taskId, isChecked ->
            // تحديث الحالة باستخدام map و copy لإنتاج قائمة جديدة (Single Source of Truth)
            tasks = tasks.map { task ->
                if (task.id == taskId) task.copy(isDone = isChecked) else task
            }
        },
        modifier = modifier
    )
}