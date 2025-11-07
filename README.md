# YouTrack AI Agent (JetBrains Internship Task)

### 🎯 Goal
A simple AI agent that receives a user's description of an action in YouTrack and finds possible workflow rules that caused this behavior.

### 🧠 Tech stack
- Kotlin
- Koog (JetBrains AI SDK)
- kotlinx.coroutines

### ⚙️ Run
```bash
export OPENAI_API_KEY="your_api_key"
mvn compile exec:java -Dexec.mainClass="MainKt"
