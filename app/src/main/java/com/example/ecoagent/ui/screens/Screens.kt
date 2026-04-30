package com.example.ecoagent.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ecoagent.agent.EcoAgent
import com.example.ecoagent.data.AppRoute
import com.example.ecoagent.data.EcoInput
import com.example.ecoagent.data.EcoRepository
import com.example.ecoagent.data.TransportMode
import com.example.ecoagent.ui.components.ActionCard
import com.example.ecoagent.ui.components.GradientHero
import com.example.ecoagent.ui.components.InfoCard
import com.example.ecoagent.ui.components.PageHeader

@Composable
fun HomeScreen(onNavigate: (AppRoute) -> Unit) = ScreenContainer {
    PageHeader("Eco Agent", "用本地智能体把环保行为转化为可量化、可执行的低碳计划。")
    GradientHero(
        title = "今日绿色洞察",
        body = "EcoAgent 会根据你的出行、用电、饮食和回收习惯生成环保评分。",
        metric = "Agent 自动评估 · 页面智能推荐"
    )
    Spacer(Modifier.height(16.dp))
    ActionCard("Environmental News", "查看环保新闻与减排趋势", { onNavigate(AppRoute.NEWS) })
    ActionCard("Carbon Footprint", "输入生活数据并生成碳足迹报告", { onNavigate(AppRoute.ECO) })
    ActionCard("Green Life", "领取低碳任务并提升绿色积分", { onNavigate(AppRoute.GREEN_LIFE) })
    ActionCard("Eco Events", "参加线下环保活动", { onNavigate(AppRoute.EVENTS) })
    ActionCard("Agent Report", "查看可提交的项目成果说明", { onNavigate(AppRoute.REPORT) })
    ActionCard("Contact Us", "提交反馈与合作信息", { onNavigate(AppRoute.CONTACT) })
}

@Composable
fun NewsScreen() = ScreenContainer {
    PageHeader("环保新闻", "用新闻卡片增强 App 的真实产品感和信息密度。")
    EcoRepository.news.forEach { item ->
        InfoCard(item.title, "${item.digest}\n\n产品影响：${item.impact}", item.category)
    }
}

@Composable
fun EcoScreen(onNavigate: (AppRoute) -> Unit) = ScreenContainer {
    val agent = remember { EcoAgent() }
    var transport by remember { mutableStateOf(TransportMode.BUS) }
    var electricity by remember { mutableIntStateOf(6) }
    var meatMeals by remember { mutableIntStateOf(5) }
    var recycle by remember { mutableIntStateOf(3) }
    var greenTravel by remember { mutableIntStateOf(2) }

    val insight = agent.analyze(
        EcoInput(transport, electricity, meatMeals, recycle, greenTravel)
    )

    PageHeader("碳足迹 Agent", "实时输入生活习惯，获得可解释评分、行动建议和页面推荐。")
    GradientHero("${insight.level.title} · ${insight.score} 分", insight.summary, "碳影响指数 ${insight.carbonIndex}")

    Text("出行方式", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 18.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        TransportMode.entries.forEach { mode ->
            FilterChip(
                selected = transport == mode,
                onClick = { transport = mode },
                label = { Text(mode.displayName) }
            )
        }
    }
    SliderBlock("每日用电时长", electricity, 0..12) { electricity = it }
    SliderBlock("每周肉类餐食", meatMeals, 0..14) { meatMeals = it }
    SliderBlock("每周回收次数", recycle, 0..7) { recycle = it }
    SliderBlock("每周绿色出行天数", greenTravel, 0..7) { greenTravel = it }

    InfoCard("Agent 建议", insight.suggestions.joinToString("\n") { "• $it" }, "智能生成")
    InfoCard("推荐下一页", "系统建议你继续访问：${insight.nextPage.title}。", "页面路由")
    Button(onClick = { onNavigate(insight.nextPage) }, modifier = Modifier.fillMaxWidth()) {
        Text("前往 ${insight.nextPage.title}")
    }
}

@Composable
private fun SliderBlock(title: String, value: Int, range: IntRange, onValueChange: (Int) -> Unit) {
    Column(Modifier.padding(top = 12.dp)) {
        Text("$title：$value", fontWeight = FontWeight.Bold)
        Slider(
            value = value.toFloat(),
            onValueChange = { onValueChange(it.toInt()) },
            valueRange = range.first.toFloat()..range.last.toFloat(),
            steps = range.last - range.first - 1
        )
    }
}

@Composable
fun GreenLifeScreen() = ScreenContainer {
    PageHeader("绿色生活", "用任务化设计提高用户参与度，让低碳行为更容易坚持。")
    EcoRepository.tasks.forEach { task ->
        InfoCard(task.title, "${task.description}\n奖励积分：${task.points}", task.tag)
    }
}

@Composable
fun CommunityScreen() = ScreenContainer {
    PageHeader("环保社区", "用打卡、点赞和徽章机制，把个人行为扩展为社区影响力。")
    EcoRepository.communityPosts.forEach { post ->
        InfoCard(post.userName, "${post.action}\n点赞：${post.likes}", post.badge)
    }
}

@Composable
fun EventsScreen() = ScreenContainer {
    PageHeader("环保活动", "连接线上任务与线下志愿行动，形成完整产品闭环。")
    EcoRepository.events.forEach { event ->
        InfoCard(event.title, "${event.time} · ${event.location}\n${event.description}", "线下活动")
    }
}

@Composable
fun ContactScreen() = ScreenContainer {
    var content by remember { mutableStateOf("") }
    PageHeader("联系我们", "为用户反馈、活动合作和环保建议提供入口。")
    OutlinedTextField(
        value = content,
        onValueChange = { content = it },
        label = { Text("请输入反馈内容") },
        modifier = Modifier.fillMaxWidth(),
        minLines = 5
    )
    Button(onClick = { content = "" }, modifier = Modifier.fillMaxWidth().padding(top = 12.dp)) {
        Text("提交反馈")
    }
}

@Composable
fun MyPageScreen() = ScreenContainer {
    PageHeader("我的", "展示积分、徽章、连续打卡和个人环保画像。")
    GradientHero("Gene 的绿色档案", "连续打卡 12 天，已完成 26 项低碳任务。", "环保积分 860")
    InfoCard("我的徽章", "通勤达人 · 循环创客 · 节能实践者", "成就系统")
    InfoCard("本周目标", "完成 2 次绿色出行、1 次社区打卡、1 次旧物回收。", "目标追踪")
}

@Composable
fun ReportScreen() = ScreenContainer {
    PageHeader("Agent 项目成果", "可直接放入申请表第 04 点的专业描述。")
    InfoCard(
        "项目描述",
        "我构建了一个以 EcoAgent 为核心的环保主题 Android 应用，用本地智能体完成用户低碳行为分析、碳足迹估算、个性化建议生成和页面路径推荐。系统将用户的出行方式、每日用电时长、每周肉类餐食、回收频率与绿色出行天数转化为可解释评分，并输出环保等级、碳影响指数、行动建议和下一步功能入口。\n\n项目采用 Kotlin 与 Jetpack Compose 实现，拆分为数据层、Agent 推理层、导航层和 UI 组件层，共包含 Home、News、Eco、Green Life、Community、Events、Contact、Agent Report、My Page 等 9 个页面。核心逻辑是：用户输入生活数据 → EcoAgent 本地分析 → 生成量化评分与建议 → 推荐下一页面 → 用户完成任务并在社区打卡。该流程既体现了多页面 App 的工程完整度，也展示了 AI Agent 在环保场景中的实际落地能力。",
        "第 04 点"
    )
    InfoCard(
        "量化效果",
        "当前版本已内置 5 类行为特征、3 档环保等级、4 类任务建议和 9 个可交互页面；相比普通静态环保展示页，项目增加了实时评分、解释依据和路径推荐能力，用户可以在 1 分钟内完成一次完整的碳足迹评估与行动计划生成。",
        "效果证明"
    )
}

@Composable
fun BottomTabIcon(route: AppRoute) {
    val icon = when (route) {
        AppRoute.HOME -> Icons.Default.Home
        AppRoute.NEWS -> Icons.Default.Article
        AppRoute.ECO -> Icons.Default.Eco
        AppRoute.COMMUNITY -> Icons.Default.Groups
        AppRoute.MY_PAGE -> Icons.Default.AccountCircle
        AppRoute.EVENTS -> Icons.Default.Event
        AppRoute.CONTACT -> Icons.Default.Mail
        AppRoute.GREEN_LIFE -> Icons.Default.Eco
        AppRoute.REPORT -> Icons.Default.Psychology
    }
    Icon(icon, contentDescription = route.title)
}

@Composable
private fun ScreenContainer(content: @Composable Column.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        content = content
    )
}
