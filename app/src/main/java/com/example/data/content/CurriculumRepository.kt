package com.example.data.content

import com.example.data.Chapter
import com.example.data.Question
import com.example.data.Subject
import com.example.data.SubjectSource
import com.example.ui.theme.SubjectSvt

object CurriculumRepository {

    val svtSubject: Subject = Subject(
        id = "svt",
        name = "SVT",
        shortName = "SVT",
        description = "Géologie et Biologie — Cours complet de M. NABALOUM Cyrille (PDF 86 pages)",
        source = SubjectSource.PDF_COMPLET,
        sourceNote = "Contenu extrait directement du cours PDF de M. NABALOUM Cyrille (nouveau programme 4ème APC Burkina Faso), vérifié et complété avec les schémas et situations d'intégration.",
        accentColor = SubjectSvt,
        iconKey = "biotech",
        themes = listOf(
            SvtGeologyPart1.introTheme,
            SvtGeologyPart1.rocksTheme.copy(
                chapters = SvtGeologyPart1.rocksTheme.chapters + SvtGeologyPart2.rocksPart2Chapters
            ),
            SvtGeologyPart2.phenomenaTheme,
            SvtGeologyPart2.soilsTheme,
            SvtBiologyData.reproductionTheme
        )
    )

    val allSubjects: List<Subject> = listOf(
        svtSubject,
        MathsData.subject,
        PhysiqueData.subject,
        FrancaisData.subject,
        AnglaisData.subject,
        AllemandData.subject,
        HistGeoData.subject
    )

    val allChapters: List<Chapter> = allSubjects.flatMap { it.allChapters }

    val allQuestions: List<Question> =
        SvtQuestionsData.all +
            allChapters.filter { it.subjectId != "svt" }.flatMap { it.questions }

    fun subjectById(id: String): Subject? = allSubjects.find { it.id == id }

    fun chapterById(id: String): Chapter? = allChapters.find { it.id == id }

    fun questionsForChapter(chapterId: String): List<Question> =
        allQuestions.filter { it.chapterId == chapterId }

    fun questionsForSubject(subjectId: String): List<Question> =
        allQuestions.filter { it.subjectId == subjectId }
}
