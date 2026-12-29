package com.example.data.content

import com.example.data.Chapter
import com.example.data.DefinitionItem
import com.example.data.Difficulty
import com.example.data.Flashcard
import com.example.data.IntegrationSituation
import com.example.data.MatchPair
import com.example.data.Question
import com.example.data.QuestionType
import com.example.data.RubricCriterion
import com.example.data.StudyPoint
import com.example.data.Subject
import com.example.data.SubjectSource
import com.example.data.SummarySection
import com.example.data.ThemeUnit
import com.example.ui.theme.SubjectAllemand

object AllemandData {

    val subject = Subject(
        id = "allemand",
        name = "Allemand",
        shortName = "Allemand",
        description = "Modules BF, verbes séparables, modaux, déclinaison (Nominatif/Accusatif) — 4ème",
        source = SubjectSource.PROGRAMME_BF,
        sourceNote = "Cours recherchés et alignés sur le programme officiel d'Allemand 4ème au Burkina Faso (API).",
        accentColor = SubjectAllemand,
        iconKey = "language",
        themes = listOf(
            ThemeUnit(
                id = "de_m1",
                title = "Module 1 : Alltag, Schule und Familie",
                chapters = listOf(
                    Chapter(
                        id = "de_basics",
                        subjectId = "allemand",
                        themeId = "de_m1",
                        numberLabel = "Modul 1",
                        title = "Présentation, sein/haben et vocabulaire de l'école",
                        subtitle = "Syntaxe V2, majuscule aux noms, famille et matériel scolaire",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("de_p1", "Se présenter (Name, Alter avec 'sein', Wohnort, Klasse)"),
                            StudyPoint("de_p2", "Conjuguer sein et haben au présent"),
                            StudyPoint("de_p3", "Placer le verbe conjugué en 2e position (règle V2)"),
                            StudyPoint("de_p4", "Mettre une majuscule à tous les noms communs")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Bases & Conjugaison de sein / haben",
                                bullets = listOf(
                                    "sein : ich bin, du bist, er/sie/es ist, wir sind, ihr seid, sie/Sie sind.",
                                    "haben : ich habe, du hast, er/sie/es hat, wir haben, ihr habt, sie/Sie haben.",
                                    "Âge : Ich bin vierzehn Jahre alt (avec 'sein', jamais 'haben' !).",
                                    "École : der Lehrer, der Schüler, das Heft, das Buch, der Kuli, die Tafel, die Hausaufgaben."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dde1", "der Schüler / die Schülerin", "L'élève (garçon / fille)."),
                            DefinitionItem("dde_v", "die Eltern / die Geschwister", "Les parents / les frères et sœurs.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcde1", "Traduis : « J'habite à Ouagadougou. »", "Ich wohne in Ouagadougou."),
                            Flashcard("fcde2", "Conjugue 'haben' avec 'er/sie/es'.", "er/sie/es hat.")
                        ),
                        questions = listOf(
                            Question(
                                id = "deq1", subjectId = "allemand", chapterId = "de_basics",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Le verbe conjugué reste toujours en 2e position même après 'Heute' !",
                                prompt = "Quelle phrase allemande est correcte ?",
                                options = listOf(
                                    "Heute ich gehe in die Schule.",
                                    "Heute gehe ich in die Schule.",
                                    "Heute ich in die Schule gehe.",
                                    "Heute gehen ich in die Schule."
                                ),
                                correctIndex = 1, points = 2f,
                                explanation = "Heute [1] gehe [2] ich in die Schule."
                            ),
                            Question(
                                id = "deq2", subjectId = "allemand", chapterId = "de_basics",
                                type = QuestionType.TEXT_INPUT, difficulty = Difficulty.FACILE,
                                prompt = "Traduis en français : « Ich bin vierzehn Jahre alt. »",
                                keywords = listOf("14", "quatorze", "ans"),
                                modelAnswer = "J'ai quatorze ans (14 ans).",
                                points = 2f,
                                explanation = "On exprime l'âge avec 'sein' (être) en allemand."
                            )
                        )
                    )
                )
            ),
            ThemeUnit(
                id = "de_m2",
                title = "Module 2 : Verbes séparables & Verbes modaux",
                chapters = listOf(
                    Chapter(
                        id = "de_verben",
                        subjectId = "allemand",
                        themeId = "de_m2",
                        numberLabel = "Modul 2",
                        title = "Trennbare Verben & Modalverben",
                        subtitle = "aufstehen, einkaufen, fernsehen ; können, müssen, wollen, dürfen",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("de_v1", "Rejeter la particule séparable à la fin (Ich stehe um 6 Uhr auf)"),
                            StudyPoint("de_v2", "Conjuguer les 6 modaux (pas de terminaison à ich et er/sie/es)"),
                            StudyPoint("de_v3", "Placer l'infinitif à la fin avec un verbe modal")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Verbes séparables (Trennbare Verben)",
                                bullets = listOf(
                                    "aufstehen → Ich stehe um 6 Uhr auf. (Je me lève à 6 h.)",
                                    "einkaufen (faire des courses), fernsehen (regarder la TV), anrufen (téléphoner), mitkommen (accompagner).",
                                    "Le radical conjugué reste en 2e position ; la particule va tout à la fin."
                                )
                            ),
                            SummarySection(
                                title = "Verbes modaux (Modalverben)",
                                bullets = listOf(
                                    "können (ich/er kann), müssen (ich/er muss), wollen (ich/er will), dürfen (ich/er darf), sollen (ich/er soll), mögen (ich/er mag).",
                                    "Structure : Sujet + Modal conjugué [2] + ... + Infinitif [fin].",
                                    "Exemple : Ich kann heute nicht kommen."
                                ),
                                highlightNote = "Piège : les modaux ne prennent ni -e à 'ich' ni -t à 'er/sie/es' !"
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dde_sep", "Trennbare Verben", "Verbes composés d'un préfixe accentué qui se détache à la fin de la proposition.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcde_s1", "Mets au présent : ich / aufstehen / um 6 Uhr", "Ich stehe um 6 Uhr auf."),
                            Flashcard("fcde_s2", "Conjugue 'können' et 'müssen' avec 'er'.", "er kann ; er muss (sans -t !).")
                        ),
                        questions = listOf(
                            Question(
                                id = "deq_sep1", subjectId = "allemand", chapterId = "de_verben",
                                type = QuestionType.MCQ, difficulty = Difficulty.FORT,
                                prompt = "Complète : « Fatou ... jeden Tag um 6 Uhr ... » (aufstehen)",
                                options = listOf(
                                    "aufsteht ... /",
                                    "steht ... auf",
                                    "auf ... steht",
                                    "stehen ... auf"
                                ),
                                correctIndex = 1, points = 2f,
                                explanation = "Radical en 2e position (steht) et particule (auf) rejetée en fin de phrase."
                            ),
                            Question(
                                id = "deq_mod1", subjectId = "allemand", chapterId = "de_verben",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Pas de -t à la 3e personne du singulier pour les verbes modaux !",
                                prompt = "Quelle forme est juste pour « Il doit étudier » ?",
                                options = listOf("Er musst lernen.", "Er muss lernen.", "Er muss lernt.", "Er lernen muss."),
                                correctIndex = 1, points = 2f,
                                explanation = "Modal sans -t (muss) en 2e position + infinitif (lernen) à la fin."
                            )
                        )
                    )
                )
            ),
            ThemeUnit(
                id = "de_m3",
                title = "Module 3 : Déclinaison & Situation d'intégration",
                chapters = listOf(
                    Chapter(
                        id = "de_deklination",
                        subjectId = "allemand",
                        themeId = "de_m3",
                        numberLabel = "Modul 3",
                        title = "Nominativ vs Akkusativ & Vie pratique",
                        subtitle = "der → den, ein → einen ; santé, repas, présentation écrite",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("de_d1", "Distinguer Nominatif (sujet, Wer?/Was?) et Accusatif (COD, Wen?/Was?)"),
                            StudyPoint("de_d2", "Savoir que SEUL le masculin change à l'accusatif (der→den, ein→einen)"),
                            StudyPoint("de_d3", "Rédiger un paragraphe de 5 à 8 lignes sur soi et sa journée")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Tableau des articles (Nominatif → Accusatif)",
                                bullets = listOf(
                                    "Masculin : der → den  |  ein → einen  (SEUL genre qui change !).",
                                    "Féminin : die → die  |  eine → eine.",
                                    "Neutre : das → das  |  ein → ein.",
                                    "Pluriel : die → die.",
                                    "Exemples : Der Lehrer fragt den Schüler. | Er kauft einen Kuli."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dde_akk", "Akkusativ (Accusatif)", "Cas du complément d'objet direct (COD) en allemand ; seul le masculin change (der→den, ein→einen).")
                        ),
                        flashcards = listOf(
                            Flashcard("fcde_d1", "Complète : Ich habe ___ Bruder (ein).", "einen (Bruder est masculin, COD → accusatif).")
                        ),
                        questions = listOf(
                            Question(
                                id = "deq_akk1", subjectId = "allemand", chapterId = "de_deklination",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Seul le masculin (der/ein) change à l'accusatif ! Das Buch reste das/ein.",
                                prompt = "Complète : « Ich kaufe ___ Buch (neutre) und ___ Kuli (masculin). »",
                                options = listOf(
                                    "einen / ein",
                                    "ein / einen",
                                    "eine / einen",
                                    "einen / einen"
                                ),
                                correctIndex = 1, points = 2f,
                                explanation = "das Buch (neutre) → ein Buch ; der Kuli (masculin COD) → einen Kuli."
                            ),
                            Question(
                                id = "deq_match", subjectId = "allemand", chapterId = "de_deklination",
                                type = QuestionType.MATCHING, difficulty = Difficulty.FACILE,
                                prompt = "Associe chaque mot allemand à sa traduction :",
                                matchPairs = listOf(
                                    MatchPair("das Heft", "Le cahier"),
                                    MatchPair("die Gesundheit", "La santé"),
                                    MatchPair("aufstehen", "Se lever"),
                                    MatchPair("einkaufen", "Faire des courses")
                                ),
                                points = 4f,
                                explanation = "Vocabulaire officiel des modules 1 à 3 en 4ème BF."
                            )
                        ),
                        situations = listOf(
                            IntegrationSituation(
                                id = "si_de_1",
                                title = "Expression écrite : Meine Vorstellung",
                                context = "Présente-toi en allemand (5 à 6 phrases) à un correspondant germanophone : nom, âge, ville au Burkina Faso, classe, heure de lever et un loisir.",
                                tasks = listOf(
                                    "Respecte la majuscule des noms communs.",
                                    "Utilise au moins un verbe séparable (ex : aufstehen)."
                                ),
                                totalPoints = 4f,
                                modelAnswer = "Hallo! Ich heiße Moussa und ich bin vierzehn Jahre alt. Ich wohne in Ouagadougou in Burkina Faso. Ich bin Schüler in der 4. Klasse. Jeden Tag stehe ich um sechs Uhr auf. Ich lerne gern Deutsch und spiele Fußball mit meinen Freunden.",
                                rubric = listOf(
                                    RubricCriterion("C1", "Contenu complet", 2f, "Nom, âge, ville, classe, heure de lever, loisir."),
                                    RubricCriterion("C2", "Grammaire", 1.5f, "Verbe en 2e position, 'aufstehen' séparé, 'sein' pour l'âge."),
                                    RubricCriterion("C3", "Orthographe", 0.5f, "Majuscules aux noms communs.")
                                )
                            )
                        )
                    )
                )
            )
        )
    )
}
