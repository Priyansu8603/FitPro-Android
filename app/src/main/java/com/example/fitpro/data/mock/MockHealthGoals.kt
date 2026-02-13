package com.example.fitpro.data.mock

import com.example.fitpro.data.network.dto.HealthGoal

/**
 * Mock health goals data (10 goals).
 * Source: instameds_consolidated_catalog_v3.xlsx
 */
object MockHealthGoals {

    val muscleBuilding = HealthGoal(
        id = "HG-001",
        name = "Muscle Building",
        slug = "muscle-building",
        description = "Build lean muscle mass and strength with proteins, creatine, and amino acids",
        iconUrl = "https://cdn.instameds.in/goals/muscle.png",
        iconEmoji = "💪",
        sortOrder = 1,
        productCount = 85,
        isActive = true
    )

    val weightLoss = HealthGoal(
        id = "HG-002",
        name = "Weight Loss",
        slug = "weight-loss",
        description = "Support healthy weight management with fat burners and metabolism boosters",
        iconUrl = "https://cdn.instameds.in/goals/weightloss.png",
        iconEmoji = "⚖️",
        sortOrder = 2,
        productCount = 42,
        isActive = true
    )

    val energyStamina = HealthGoal(
        id = "HG-003",
        name = "Energy & Stamina",
        slug = "energy-stamina",
        description = "Boost energy levels and endurance for better performance",
        iconUrl = "https://cdn.instameds.in/goals/energy.png",
        iconEmoji = "⚡",
        sortOrder = 3,
        productCount = 38,
        isActive = true
    )

    val boneHealth = HealthGoal(
        id = "HG-004",
        name = "Bone Health",
        slug = "bone-health",
        description = "Strengthen bones and prevent deficiency with calcium and vitamin D",
        iconUrl = "https://cdn.instameds.in/goals/bone.png",
        iconEmoji = "🦴",
        sortOrder = 4,
        productCount = 25,
        isActive = true
    )

    val immunityBoost = HealthGoal(
        id = "HG-005",
        name = "Immunity Boost",
        slug = "immunity-boost",
        description = "Support immune system function with vitamins and antioxidants",
        iconUrl = "https://cdn.instameds.in/goals/immunity.png",
        iconEmoji = "🛡️",
        sortOrder = 5,
        productCount = 35,
        isActive = true
    )

    val heartHealth = HealthGoal(
        id = "HG-006",
        name = "Heart Health",
        slug = "heart-health",
        description = "Support cardiovascular health with omega-3s and CoQ10",
        iconUrl = "https://cdn.instameds.in/goals/heart.png",
        iconEmoji = "❤️",
        sortOrder = 6,
        productCount = 20,
        isActive = true
    )

    val gutHealth = HealthGoal(
        id = "HG-007",
        name = "Gut Health",
        slug = "gut-health",
        description = "Improve digestive system health with probiotics and fiber",
        iconUrl = "https://cdn.instameds.in/goals/gut.png",
        iconEmoji = "🧬",
        sortOrder = 7,
        productCount = 18,
        isActive = true
    )

    val hairSkinNails = HealthGoal(
        id = "HG-008",
        name = "Hair, Skin & Nails",
        slug = "hair-skin-nails",
        description = "Enhance beauty from within with biotin, collagen, and vitamins",
        iconUrl = "https://cdn.instameds.in/goals/beauty.png",
        iconEmoji = "✨",
        sortOrder = 8,
        productCount = 22,
        isActive = true
    )

    val recovery = HealthGoal(
        id = "HG-009",
        name = "Recovery",
        slug = "recovery",
        description = "Faster recovery and better performance with BCAAs and glutamine",
        iconUrl = "https://cdn.instameds.in/goals/recovery.png",
        iconEmoji = "🔄",
        sortOrder = 9,
        productCount = 30,
        isActive = true
    )

    val generalWellness = HealthGoal(
        id = "HG-010",
        name = "General Wellness",
        slug = "general-wellness",
        description = "Overall health and daily nutrition with multivitamins and minerals",
        iconUrl = "https://cdn.instameds.in/goals/wellness.png",
        iconEmoji = "🌿",
        sortOrder = 10,
        productCount = 55,
        isActive = true
    )

    /**
     * All health goals list
     */
    val healthGoals = listOf(
        muscleBuilding,
        weightLoss,
        energyStamina,
        boneHealth,
        immunityBoost,
        heartHealth,
        gutHealth,
        hairSkinNails,
        recovery,
        generalWellness
    )

    /**
     * Active health goals for display
     */
    val activeGoals: List<HealthGoal>
        get() = healthGoals.filter { it.isActive }.sortedBy { it.sortOrder }

    /**
     * Get health goal by ID
     */
    fun getById(id: String): HealthGoal? = healthGoals.find { it.id == id }

    /**
     * Get health goal by slug
     */
    fun getBySlug(slug: String): HealthGoal? = healthGoals.find { it.slug == slug }

    /**
     * Get goals by IDs
     */
    fun getByIds(ids: List<String>): List<HealthGoal> =
        healthGoals.filter { it.id in ids }
}
