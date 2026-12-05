# Project-specific R8 rules. Libraries used here (kotlinx.serialization, Room, Hilt,
# Ktor, Media3) ship their own consumer rules; add rules below only when needed.

# Type-safe Navigation resolves enum route arguments by their class name at runtime
# (NavType for enums uses Class.forName). Keep the names of every enum used in a route
# in navigation/TopLevelDestination.kt, or the release build crashes when building the graph.
-keepnames class com.khang.toeic.core.model.DrillMode
-keepnames class com.khang.toeic.core.model.SwSkill
-keepnames class com.khang.toeic.feature.vocab.study.StudyKind
-keepnames class com.khang.toeic.feature.vocab.study.StudyMode
