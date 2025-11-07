fun main() {
    val rules = listOf(
        WorkflowRule(
            name = "RequireSubtasksClosed",
            description = "Prevents closing a parent issue if any subtask is still open.",
            link = "workflow/requireSubtasksClosed.js"
        ),
        WorkflowRule(
            name = "RestrictStateChangeToAssignee",
            description = "Only assignee can change the issue state to Fixed.",
            link = "workflow/restrictStateChangeToAssignee.js"
        )
    )

    // --- use MOCK ---
    val agent = WorkflowAgentMock(rules)

    // --- use OpenAIModels ---
//    val agent = WorkflowAgent(rules)
    val input1 = "I’m trying to change the DEMO-42 issue to Fixed state, but YouTrack rejects it with this message."
    val result1 = agent.findRelatedRules(input1)
    println(result1)

    val input2 = "I want to close a parent issue but it has an open subtask."
    val result2 = agent.findRelatedRules(input2)
    println(result2)
}
