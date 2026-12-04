package com.khang.toeic.core.di

import com.khang.toeic.core.data.AttemptRepository
import com.khang.toeic.core.data.DefaultListeningDrillRepository
import com.khang.toeic.core.data.ListeningDrillRepository
import com.khang.toeic.core.data.BookmarkRepository
import com.khang.toeic.core.data.DefaultBookmarkRepository
import com.khang.toeic.core.data.DefaultMistakeRepository
import com.khang.toeic.core.data.DefaultPracticeStatsRepository
import com.khang.toeic.core.data.DefaultVocabNotebookRepository
import com.khang.toeic.core.data.MistakeRepository
import com.khang.toeic.core.data.PracticeStatsRepository
import com.khang.toeic.core.data.VocabNotebookRepository
import com.khang.toeic.core.data.ContentInfoRepository
import com.khang.toeic.core.data.DefaultAttemptRepository
import com.khang.toeic.core.data.DefaultContentInfoRepository
import com.khang.toeic.core.data.DefaultGrammarRepository
import com.khang.toeic.core.data.DefaultQuestionRepository
import com.khang.toeic.core.data.DefaultRoadmapRepository
import com.khang.toeic.core.data.DefaultSpeakWriteRepository
import com.khang.toeic.core.data.DefaultSwTaskRepository
import com.khang.toeic.core.data.DefaultTestRepository
import com.khang.toeic.core.data.DefaultVocabRepository
import com.khang.toeic.core.data.DefaultVocabStudyRepository
import com.khang.toeic.core.data.VocabStudyRepository
import com.khang.toeic.core.data.GrammarRepository
import com.khang.toeic.core.data.QuestionRepository
import com.khang.toeic.core.data.RoadmapRepository
import com.khang.toeic.core.data.SpeakWriteRepository
import com.khang.toeic.core.data.SwTaskRepository
import com.khang.toeic.core.data.TestRepository
import com.khang.toeic.core.data.VocabRepository
import com.khang.toeic.core.data.DefaultLearningProgressRepository
import com.khang.toeic.core.data.DefaultStudyPlanRepository
import com.khang.toeic.core.data.LearningProgressRepository
import com.khang.toeic.core.data.StudyPlanRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {
    @Binds fun questions(impl: DefaultQuestionRepository): QuestionRepository
    @Binds fun vocab(impl: DefaultVocabRepository): VocabRepository
    @Binds fun grammar(impl: DefaultGrammarRepository): GrammarRepository
    @Binds fun swTasks(impl: DefaultSwTaskRepository): SwTaskRepository
    @Binds fun tests(impl: DefaultTestRepository): TestRepository
    @Binds fun roadmap(impl: DefaultRoadmapRepository): RoadmapRepository
    @Binds fun contentInfo(impl: DefaultContentInfoRepository): ContentInfoRepository
    @Binds fun attempts(impl: DefaultAttemptRepository): AttemptRepository
    @Binds fun mistakes(impl: DefaultMistakeRepository): MistakeRepository
    @Binds fun bookmarks(impl: DefaultBookmarkRepository): BookmarkRepository
    @Binds fun vocabNotebook(impl: DefaultVocabNotebookRepository): VocabNotebookRepository
    @Binds fun vocabStudy(impl: DefaultVocabStudyRepository): VocabStudyRepository
    @Binds fun practiceStats(impl: DefaultPracticeStatsRepository): PracticeStatsRepository
    @Binds fun learningProgress(impl: DefaultLearningProgressRepository): LearningProgressRepository
    @Binds fun studyPlan(impl: DefaultStudyPlanRepository): StudyPlanRepository
    @Binds fun listeningDrill(impl: DefaultListeningDrillRepository): ListeningDrillRepository
    @Binds fun speakWrite(impl: DefaultSpeakWriteRepository): SpeakWriteRepository
}
