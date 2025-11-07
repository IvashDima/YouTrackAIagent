import ai.koog.agents.core.agent.AIAgent
import ai.koog.prompt.executor.clients.openai.OpenAIModels
import ai.koog.prompt.executor.llms.all.simpleOpenAIExecutor
import kotlinx.coroutines.runBlocking

data class WorkflowRule(
    val name: String,
    val description: String,
    val link: String
)

class WorkflowAgent(private val rules: List<WorkflowRule>) {

    fun findRelatedRules(userInput: String): String = runBlocking {
        val apiKey = System.getenv("OPENAI_API_KEY")
            ?: error("Please set OPENAI_API_KEY environment variable.")
       val executor = simpleOpenAIExecutor(apiKey)

        val agent = AIAgent(
            promptExecutor = executor,
            llmModel = OpenAIModels.Chat.GPT5Nano
        )

        val rulesText = rules.joinToString(separator = "\n") { rule ->
            "- ${rule.name}: ${rule.description}"
        }

        val result: String = agent.run(
            """
            You are a YouTrack workflow expert. 

            User message: "$userInput"
            Available workflow rules: "$rulesText"
            
            Task:
            1. Explain why the user's action failed.
            2. List the names and links of rules that could have caused this.
            Output format:
            Explanation: ...
            Related rules:
            - name: ..., link: ...
            """.trimIndent()
        )
        result
    }
}

//        (
//            executor = executor,
//            agentConfig =
//            llmModel = OpenAIModels.Chat.GPT4o,
//            systemPrompt = systemPrompt
//        )
//        val agent = AIAgent(
//            executor = executor,
//            llmModel = BedrockModels.AnthropicClaude35SonnetV2, // State-of-the-art reasoning model
//            systemPrompt = """
//        You are a helpful assistant that controls a switch device.
//        You can:
//        - Turn the switch on or off when requested
//        - Check the current state of the switch
//        - Explain what you're doing
//
//        Always be clear about the switch's current state and confirm actions taken.
//    """.trimIndent(),
//            temperature = 0.1, // Low temperature for consistent, focused responses
//            toolRegistry = toolRegistry
//        )