# YouTrack AI Agent (JetBrains Internship Task)

### 🎯 Goal
A simple AI agent that receives a user's description of an action in YouTrack and finds possible workflow rules that caused this behavior.

### 🧠 Tech stack
- Kotlin
- Koog (JetBrains AI SDK)
- kotlinx.coroutines

### ⚙️ Run

1. Set your OpenAI API key:
```bash
export OPENAI_API_KEY="your_api_key"
```
2. Compile and run with Maven:
```bash
mvn compile exec:java -Dexec.mainClass="MainKt"
```

📝 Notes

- The agent uses a list of workflow rules to analyze the user input.
- The prompt explicitly instructs the AI to provide:
  - An explanation of why the action failed.
  - The names and links of rules that could have caused it.
- For testing without an API key, you can temporarily replace `WorkflowAgent` with `WorkflowAgentMock`.