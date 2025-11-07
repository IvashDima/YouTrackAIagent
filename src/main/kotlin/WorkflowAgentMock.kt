class WorkflowAgentMock(private val rules: List<WorkflowRule>) {

    fun findRelatedRules(userInput: String): String {
        return when {
            userInput.contains("DEMO-42") -> """
                Explanation: The issue cannot be set to Fixed because only the assignee can change the state.
                Related rules: [workflow/restrictStateChangeToAssignee.js]
            """.trimIndent()
            userInput.contains("subtask") -> """
                Explanation: Parent issue cannot be closed while subtasks are still open.
                Related rules: [workflow/requireSubtasksClosed.js]
            """.trimIndent()
            else -> """
                Explanation: No matching workflow rules found.
                Related rules: []
            """.trimIndent()
        }
    }
}