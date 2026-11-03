package sa.edu.iau.csc407

data class StudyTask(
    val id: Int,
    val title: String,
    val course: String,
    val isDone: Boolean = false
)

data class PlannerUIState(
    val name: String = "",
    val tasks: List<StudyTask> = emptyList()
) {
    // حساب عدد المهام المكتملة تلقائياً (Single Source of Truth)
    val totalDone: Int get() = tasks.count { it.isDone }
}