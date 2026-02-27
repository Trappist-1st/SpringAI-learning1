# SpringAI 入门项目

这是一个基于 Spring AI 框架的入门级 Demo 项目，集成了本地 Ollama 模型和 OpenAI API，实现了基础的聊天对话功能。

## 功能特性

- ✅ 支持本地 Ollama 模型（DeepSeek-R1:7b）
- ✅ 支持 OpenAI API 集成
- ✅ 聊天历史记录管理
- ✅ RESTful API 接口
- ✅ 环境变量配置管理

## 快速开始

### 环境要求
- JDK 17+
- Maven 3.6+
- Ollama（可选，用于本地模型）

### 配置环境变量

在运行前设置 OpenAI API Key：

```bash
# Windows PowerShell
$env:OPENAI_API_KEY="your-api-key-here"

# Linux/Mac
export OPENAI_API_KEY="your-api-key-here"
```

### 运行项目

```bash
./mvnw spring-boot:run
```

## 未来扩展方向

### 🎯 功能增强
- [ ] **多模型支持**：集成更多 AI 模型（Claude、Gemini、智谱清言等）
- [ ] **流式响应**：实现 SSE（Server-Sent Events）流式输出
- [ ] **上下文管理**：优化对话上下文窗口，支持长对话
- [ ] **多轮对话优化**：改进对话状态管理和会话持久化

### 💾 数据存储
- [ ] **数据库集成**：使用 MySQL/PostgreSQL 持久化聊天记录
- [ ] **Redis 缓存**：缓存常见问题答案，提升响应速度
- [ ] **向量数据库**：集成 Pinecone/Milvus 实现 RAG（检索增强生成）

### 🚀 高级特性
- [ ] **RAG 系统**：文档问答、知识库检索
- [ ] **Function Calling**：AI 调用外部 API 和工具
- [ ] **多模态支持**：图片识别、语音输入输出
- [ ] **Prompt 工程**：Prompt 模板管理和优化

### 🎨 前端界面
- [ ] **Web UI**：开发用户友好的聊天界面
- [ ] **实时通信**：使用 WebSocket 实现实时对话
- [ ] **移动端适配**：响应式设计或开发微信小程序

### 🔐 安全与监控
- [ ] **用户认证**：JWT/OAuth2 用户系统
- [ ] **权限管理**：基于角色的访问控制
- [ ] **API 限流**：防止滥用，限制请求频率
- [ ] **日志监控**：集成 ELK 或 Prometheus 进行监控

### 🌐 部署与运维
- [ ] **容器化**：Docker 打包和 Kubernetes 部署
- [ ] **CI/CD**：自动化测试和部署流程
- [ ] **微服务架构**：拆分为独立的微服务模块
- [ ] **负载均衡**：支持高并发场景

### 📚 实用场景
- [ ] **智能客服**：企业客服机器人
- [ ] **代码助手**：代码生成、审查和解释
- [ ] **文档生成**：自动生成技术文档
- [ ] **数据分析**：自然语言查询数据库

## 技术栈

- Spring Boot 3.x
- Spring AI
- Maven
- Ollama（本地 AI 模型）
- OpenAI API

## 许可证

MIT License
