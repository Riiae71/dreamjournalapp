package com.example.dreamjournal

object DreamDictionary {

    // A map of keyword -> meaning
    // "object" means this is a singleton - only one copy exists,
    // accessible anywhere in the app
    val symbols: Map<String, String> = mapOf(

        // Nature
        "water"     to "🌊 Emotions & the subconscious mind. Calm water = peace, rough water = anxiety.",
        "fire"      to "🔥 Transformation, passion, or destruction. Can signal intense change ahead.",
        "forest"    to "🌲 The unknown parts of yourself. Exploration of your inner world.",
        "mountain"  to "⛰️ A challenge or goal. Climbing = ambition, falling = fear of failure.",
        "ocean"     to "🌊 Vastness of emotion. Overwhelm, or the depth of the unconscious.",
        "rain"      to "🌧️ Cleansing and renewal. Sometimes sadness or emotional release.",
        "storm"     to "⛈️ Internal conflict or turmoil. Something unresolved in your life.",
        "sun"       to "☀️ Clarity, energy, and optimism. A positive omen of success.",
        "moon"      to "🌙 Intuition, mystery, and the feminine. Pay attention to your instincts.",
        "snow"      to "❄️ Purity or emotional numbness. A blank slate — new beginnings.",
        "tree"      to "🌳 Personal growth and roots. Your connection to family and the past.",
        "river"     to "🏞️ The flow of life. You may be going with — or against — the current.",

        // Animals
        "snake"     to "🐍 Hidden fears, transformation, or a deceptive person nearby.",
        "dog"       to "🐕 Loyalty, friendship, or an aspect of yourself that is protective.",
        "cat"       to "🐈 Independence, mystery, or feminine intuition.",
        "bird"      to "🐦 Freedom, perspective, and spiritual messages from your mind.",
        "fish"      to "🐟 Ideas beneath the surface. Creativity waiting to be caught.",
        "horse"     to "🐴 Power, freedom, and drive. Your ambition is calling.",
        "spider"    to "🕷️ Creativity and fate, but also feeling trapped or manipulated.",
        "wolf"      to "🐺 Instincts, independence, or a threatening presence in your life.",
        "bear"      to "🐻 Strength and introspection. Time to reflect and protect your energy.",
        "butterfly" to "🦋 Transformation and change. A beautiful new phase is beginning.",

        // Actions
        "flying"    to "🕊️ Freedom and escape. You desire to rise above your problems.",
        "falling"   to "😨 Loss of control or fear of failure. Very common — rarely literal.",
        "running"   to "🏃 Avoidance. You may be running from something in waking life.",
        "chasing"   to "😰 Anxiety about something unresolved that keeps following you.",
        "swimming"  to "🏊 Navigating your emotions. Are you swimming freely or struggling?",
        "climbing"  to "🧗 Ambition and effort. You are working hard toward a goal.",

        // Places
        "house"     to "🏠 Your self and your mind. Each room can represent a different aspect.",
        "school"    to "🏫 Anxiety about performance or lessons you still need to learn.",
        "bridge"    to "🌉 Transition. You are crossing from one phase of life to another.",
        "door"      to "🚪 New opportunities or choices. Open = invitation, locked = obstacle.",
        "road"      to "🛣️ Life's journey and direction. Where is the road leading you?",
        "cave"      to "🕳️ The deep unconscious. Entering = introspection, exiting = clarity.",

        // People / Relationships
        "baby"      to "👶 New beginnings, vulnerability, or an idea in its early stages.",
        "death"     to "💀 Endings and transformation — NOT literal. Something is changing.",
        "wedding"   to "💍 Commitment or union. Could relate to a relationship or new project.",
        "stranger"  to "👤 An unknown part of yourself seeking to be recognised.",
        "mirror"    to "🪞 Self-reflection. Are you seeing yourself clearly or distorted?",

        // Objects
        "key"       to "🗝️ Access, power, and solutions. You may have the answer already.",
        "clock"     to "⏰ Anxiety about time, deadlines, or fear of missing out.",
        "money"     to "💰 Self-worth and value — not always about finances.",
        "book"      to "📖 Knowledge and secrets. Something important is waiting to be read.",
        "light"     to "💡 Clarity, truth, and guidance. You are finding your way."
    )

    // This function takes the dream text and finds all matching symbols
    fun analyse(dreamText: String): List<Pair<String, String>> {
        val text = dreamText.lowercase() // make it lowercase so "Water" matches "water"
        val found = mutableListOf<Pair<String, String>>()

        for ((keyword, meaning) in symbols) {
            if (text.contains(keyword)) {
                found.add(Pair(keyword, meaning))
            }
        }

        return found // returns a list of (word, meaning) pairs
    }
}