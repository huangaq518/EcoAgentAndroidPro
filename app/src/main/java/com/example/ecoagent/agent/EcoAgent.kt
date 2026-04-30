package com.example.ecoagent.agent

import com.example.ecoagent.data.AgentInsight
import com.example.ecoagent.data.AppRoute
import com.example.ecoagent.data.EcoInput
import com.example.ecoagent.data.EcoLevel
import com.example.ecoagent.data.TransportMode
import kotlin.math.max
import kotlin.math.min

/**
 * EcoAgent 是本项目的核心本地智能体。
 *
 * 设计目标：
 * 1. 不依赖网络，便于课堂演示与 GitHub 提交。
 * 2. 将用户行为转换为可解释的碳足迹评分。
 * 3. 输出可量化结果、行动建议与页面推荐，形成完整产品闭环。
 */
class EcoAgent {

    fun analyze(input: EcoInput): AgentInsight {
        val transportPenalty = input.transportMode.carbonWeight
        val electricityPenalty = input.dailyElectricityHours * 4
        val foodPenalty = input.meatMealsPerWeek * 5
        val recycleBonus = input.recycleTimesPerWeek * 4
        val travelBonus = input.greenTravelDaysPerWeek * 5

        val carbonIndex = max(
            0,
            transportPenalty + electricityPenalty + foodPenalty - recycleBonus - travelBonus
        )
        val score = min(100, max(0, 100 - carbonIndex))
        val level = when {
            score >= 78 -> EcoLevel.EXCELLENT
            score >= 55 -> EcoLevel.GOOD
            else -> EcoLevel.RISK
        }

        val suggestions = buildSuggestions(input, score)
        val nextPage = recommendNextPage(input, score)
        val summary = buildSummary(input, score, level)
        val evidence = listOf(
            "出行方式：${input.transportMode.displayName}，影响权重 ${transportPenalty}",
            "每日用电：${input.dailyElectricityHours} 小时，对应能源权重 ${electricityPenalty}",
            "每周肉类餐食：${input.meatMealsPerWeek} 次，对应饮食权重 ${foodPenalty}",
            "每周回收：${input.recycleTimesPerWeek} 次，抵扣 ${recycleBonus} 分",
            "每周绿色出行：${input.greenTravelDaysPerWeek} 天，抵扣 ${travelBonus} 分"
        )

        return AgentInsight(
            score = score,
            level = level,
            carbonIndex = carbonIndex,
            summary = summary,
            suggestions = suggestions,
            nextPage = nextPage,
            evidence = evidence
        )
    }

    private fun buildSuggestions(input: EcoInput, score: Int): List<String> {
        val result = mutableListOf<String>()
        if (input.transportMode == TransportMode.FUEL_CAR) {
            result += "优先将 1-2 天燃油车通勤替换为地铁、公交或骑行，可快速降低交通碳排。"
        }
        if (input.dailyElectricityHours >= 8) {
            result += "建议开启睡前断电清单，减少充电器、屏幕和空调的待机能耗。"
        }
        if (input.meatMealsPerWeek >= 7) {
            result += "本周尝试 2 次植物蛋白餐，降低饮食侧碳排放强度。"
        }
        if (input.recycleTimesPerWeek <= 2) {
            result += "增加可回收物分类频次，并在社区页面完成一次环保打卡。"
        }
        if (score >= 78) {
            result += "当前表现较好，可参加线下环保活动，把个人行为扩展为社区影响力。"
        }
        return result.distinct().ifEmpty {
            listOf("保持当前绿色习惯，并尝试完成一项新的低碳任务来提升连续行动天数。")
        }
    }

    private fun recommendNextPage(input: EcoInput, score: Int): AppRoute = when {
        score < 55 -> AppRoute.GREEN_LIFE
        input.transportMode == TransportMode.FUEL_CAR -> AppRoute.ECO
        input.recycleTimesPerWeek <= 2 -> AppRoute.COMMUNITY
        else -> AppRoute.EVENTS
    }

    private fun buildSummary(input: EcoInput, score: Int, level: EcoLevel): String {
        return "EcoAgent 已完成本地评估：当前环保分为 ${score}，等级为「${level.title}」。" +
            "主要影响因素来自 ${input.transportMode.displayName}、每日 ${input.dailyElectricityHours} 小时用电" +
            "与每周 ${input.meatMealsPerWeek} 次肉类餐食。系统已基于这些行为生成可执行建议。"
    }
}
