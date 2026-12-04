package com.khang.toeic.core.designsystem.component

import androidx.annotation.StringRes
import com.khang.toeic.R
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.TestType
import com.khang.toeic.core.scoring.ScoreLevel

@get:StringRes
val ScoreLevel.nameRes: Int
    get() = when (this) {
        ScoreLevel.L0 -> R.string.level_l0
        ScoreLevel.L1 -> R.string.level_l1
        ScoreLevel.L2 -> R.string.level_l2
        ScoreLevel.L3 -> R.string.level_l3
        ScoreLevel.L4 -> R.string.level_l4
        ScoreLevel.L5 -> R.string.level_l5
    }

@get:StringRes
val ScoreLevel.focusRes: Int
    get() = when (this) {
        ScoreLevel.L0 -> R.string.level_focus_l0
        ScoreLevel.L1 -> R.string.level_focus_l1
        ScoreLevel.L2 -> R.string.level_focus_l2
        ScoreLevel.L3 -> R.string.level_focus_l3
        ScoreLevel.L4 -> R.string.level_focus_l4
        ScoreLevel.L5 -> R.string.level_focus_l5
    }

@get:StringRes
val AttemptKind.labelRes: Int
    get() = when (this) {
        AttemptKind.PLACEMENT -> R.string.kind_placement
        AttemptKind.FULL -> R.string.kind_full
        AttemptKind.MINI -> R.string.kind_mini
        AttemptKind.LISTENING -> R.string.kind_listening
        AttemptKind.READING -> R.string.kind_reading
        AttemptKind.PRACTICE -> R.string.kind_practice
        AttemptKind.UNIT -> R.string.kind_unit
        AttemptKind.REVIEW_MISTAKES -> R.string.kind_review_mistakes
    }

@get:StringRes
val TestType.labelRes: Int
    get() = when (this) {
        TestType.PLACEMENT -> R.string.type_placement
        TestType.FULL -> R.string.type_full
        TestType.MINI -> R.string.type_mini
        TestType.LISTENING -> R.string.type_listening
        TestType.READING -> R.string.type_reading
        TestType.SPEAKING -> R.string.type_speaking
        TestType.WRITING -> R.string.type_writing
        TestType.UNIT -> R.string.type_unit
    }
