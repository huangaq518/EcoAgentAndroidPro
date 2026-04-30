package com.example.ecoagent.data

/**
 * 用户行为输入模型：用于驱动 EcoAgent 进行本地碳足迹估算。
 */
data class EcoInput(
    val transportMode: TransportMode,
    val dailyElectricityHours: Int,
    val meatMealsPerWeek: Int,
    val recycleTimesPerWeek: Int,
    val greenTravelDaysPerWeek: Int
)

enum class TransportMode(val displayName: String, val carbonWeight: Int) {
    WALK("步行 / 骑行", 4),
    BUS("公交 / 地铁", 18),
    ELECTRIC_CAR("新能源车", 32),
    FUEL_CAR("燃油车", 58)
}

data class AgentInsight(
    val score: Int,
    val level: EcoLevel,
    val carbonIndex: Int,
    val summary: String,
    val suggestions: List<String>,
    val nextPage: AppRoute,
    val evidence: List<String>
)

enum class EcoLevel(val title: String, val description: String) {
    EXCELLENT("低碳先锋", "你的生活方式已经具备较强的低碳稳定性。"),
    GOOD("绿色进阶", "你已经有不错的环保习惯，可继续优化高排放行为。"),
    RISK("减排提醒", "当前行为存在较高碳排放风险，建议优先调整出行与饮食。")
}

data class EcoNews(
    val title: String,
    val category: String,
    val digest: String,
    val impact: String
)

data class EcoTask(
    val title: String,
    val description: String,
    val points: Int,
    val tag: String
)

data class EcoEvent(
    val title: String,
    val time: String,
    val location: String,
    val description: String
)

data class CommunityPost(
    val userName: String,
    val action: String,
    val likes: Int,
    val badge: String
)

enum class AppRoute(val title: String) {
    HOME("首页"),
    NEWS("环保新闻"),
    ECO("碳足迹"),
    GREEN_LIFE("绿色生活"),
    COMMUNITY("社区"),
    EVENTS("环保活动"),
    CONTACT("联系我们"),
    REPORT("Agent成果"),
    MY_PAGE("我的")
}
