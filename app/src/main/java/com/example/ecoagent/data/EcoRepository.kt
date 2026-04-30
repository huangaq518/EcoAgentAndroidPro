package com.example.ecoagent.data

/**
 * 本地数据仓库：真实项目中可替换为 Room、Retrofit 或云端数据源。
 */
object EcoRepository {
    val news = listOf(
        EcoNews(
            title = "城市低碳交通指数持续提升",
            category = "交通减排",
            digest = "公共交通与骑行系统联动后，通勤碳排放显著下降。",
            impact = "适合引导用户优先完成绿色出行任务。"
        ),
        EcoNews(
            title = "社区旧物循环活动覆盖更多小区",
            category = "循环经济",
            digest = "居民通过闲置物品交换减少购买频次，提升资源复用率。",
            impact = "适合和社区打卡功能结合，形成用户留存。"
        ),
        EcoNews(
            title = "家庭节能设备进入智能推荐阶段",
            category = "家庭能源",
            digest = "AI 根据用电时段识别浪费场景，给出分时节能建议。",
            impact = "与 Eco Agent 的个性化建议能力高度匹配。"
        )
    )

    val tasks = listOf(
        EcoTask("无车通勤一天", "选择步行、骑行或公共交通完成一次通勤。", 20, "交通"),
        EcoTask("减少一次高碳饮食", "本周用一次植物蛋白餐替代高肉类餐食。", 15, "饮食"),
        EcoTask("完成一次垃圾分类", "拍照记录可回收物、厨余垃圾或有害垃圾分类。", 10, "回收"),
        EcoTask("关闭待机电源", "睡前检查充电器、插排和非必要电器。", 8, "能源")
    )

    val events = listOf(
        EcoEvent("城市河岸净滩行动", "周六 09:30", "滨江公园 3 号门", "志愿者共同清理河岸垃圾并记录塑料污染样本。"),
        EcoEvent("低碳生活工作坊", "周日 14:00", "社区活动中心", "学习家庭节能、绿色饮食和旧物改造技巧。"),
        EcoEvent("环保产品交换市集", "下周三 18:30", "中央广场", "以闲置交换替代购买，减少资源浪费。")
    )

    val communityPosts = listOf(
        CommunityPost("青柠同学", "连续 7 天公交出行，累计减少约 6.8kg 碳排。", 128, "通勤达人"),
        CommunityPost("森屿", "完成旧衣改造，把 T 恤做成了购物袋。", 76, "循环创客"),
        CommunityPost("海风", "参加净滩活动，记录 32 件塑料垃圾。", 91, "行动派")
    )
}
