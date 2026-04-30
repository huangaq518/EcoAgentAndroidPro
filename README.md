# EcoAgent Android Pro

一个环保主题 Android 应用示例，使用 Kotlin + Jetpack Compose 实现。项目围绕本地 `EcoAgent` 构建，能够根据用户输入的出行、用电、饮食、回收和绿色出行数据，生成碳足迹评分、环保等级、可解释依据、行动建议和下一页面推荐。

## 核心亮点

- **AI / Agent 场景完整**：不是静态页面，而是通过 EcoAgent 完成输入分析、评分计算、建议生成和页面推荐。
- **工程结构清晰**：按 `data`、`agent`、`navigation`、`ui/components`、`ui/screens`、`ui/theme` 分层。
- **9 个页面**：Home、News、Eco、Green Life、Community、Events、Contact、Agent Report、My Page。
- **可量化效果**：内置 5 类行为特征、3 档环保等级、4 类建议方向和 9 个交互页面。
- **适合提交 GitHub**：包含 Gradle 配置、`.gitignore`、README 和完整源码。

## 项目结构

```text
EcoAgentAndroidPro/
├── app/
│   └── src/main/java/com/example/ecoagent/
│       ├── agent/              # EcoAgent 核心分析逻辑
│       ├── data/               # 数据模型与本地仓库
│       ├── navigation/         # 页面路由状态管理
│       ├── ui/components/      # 可复用 Compose 组件
│       ├── ui/screens/         # 9 个页面实现
│       └── ui/theme/           # Material 主题
├── build.gradle
├── settings.gradle
└── README.md
```

## 运行方式

1. 使用 Android Studio 打开项目根目录。
2. 等待 Gradle Sync 完成。
3. 选择模拟器或真机，点击 Run。

## 第 04 点项目描述参考

我构建了一个以 EcoAgent 为核心的环保主题 Android 应用，用本地智能体完成用户低碳行为分析、碳足迹估算、个性化建议生成和页面路径推荐。系统将用户的出行方式、每日用电时长、每周肉类餐食、回收频率与绿色出行天数转化为可解释评分，并输出环保等级、碳影响指数、行动建议和下一步功能入口。

项目采用 Kotlin 与 Jetpack Compose 实现，拆分为数据层、Agent 推理层、导航层和 UI 组件层，共包含 Home、News、Eco、Green Life、Community、Events、Contact、Agent Report、My Page 等 9 个页面。核心逻辑是：用户输入生活数据 → EcoAgent 本地分析 → 生成量化评分与建议 → 推荐下一页面 → 用户完成任务并在社区打卡。该流程既体现了多页面 App 的工程完整度，也展示了 AI Agent 在环保场景中的实际落地能力。
