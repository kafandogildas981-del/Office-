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
import com.example.ui.theme.SubjectAnglais

object AnglaisData {

    val subject = Subject(
        id = "anglais",
        name = "Anglais",
        shortName = "Anglais",
        description = "Tenses, Modals, Themes & Reading Comprehension — Programme officiel 4ème BF",
        source = SubjectSource.PROGRAMME_BF,
        sourceNote = "Cours recherchés et alignés sur le programme officiel d'Anglais 4ème au Burkina Faso (APC / Go on with English 4e).",
        accentColor = SubjectAnglais,
        iconKey = "translate",
        themes = listOf(
            ThemeUnit(
                id = "en_grammar_theme",
                title = "Module 1 : Grammar, Tenses & Modals",
                chapters = listOf(
                    Chapter(
                        id = "en_present_future",
                        subjectId = "anglais",
                        themeId = "en_grammar_theme",
                        numberLabel = "Unit 1",
                        title = "Present Simple, Present Continuous & Future",
                        subtitle = "Habitudes, actions en cours, 'be going to' et 'will'",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("en_p1", "Ajouter -s/-es à he/she/it au Present Simple (et retirer le -s après doesn't)"),
                            StudyPoint("en_p2", "Utiliser am/is/are + V-ing pour une action en cours (now, look!)"),
                            StudyPoint("en_p3", "Distinguer 'be going to' (projet) et 'will' (prédiction / décision spontanée)")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Tenses Reference",
                                bullets = listOf(
                                    "Present Simple (routines) : Pinda goes to school every morning. Nég. : She doesn't go. Q : Does she go?",
                                    "Present Continuous (now / at the moment) : Look! The children are playing football.",
                                    "Future (be going to = projet) : We are going to visit Bobo-Dioulasso next week.",
                                    "Future (will = prédiction) : I think it will rain this afternoon."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("den_ps", "Present Simple", "Temps utilisé pour les habitudes, routines et vérités générales."),
                            DefinitionItem("den_pc", "Present Continuous", "be (am/is/are) + V-ing pour une action en train de se dérouler.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcen1", "Traduis : « Il va à l'école chaque matin. »", "He goes to school every morning."),
                            Flashcard("fcen_f", "Mets à la forme négative : 'She likes rice.'", "She doesn't like rice. (pas de -s après doesn't !)")
                        ),
                        questions = listOf(
                            Question(
                                id = "enq1", subjectId = "anglais", chapterId = "en_present_future",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Après doesn't, le verbe perd toujours son -s !",
                                prompt = "Choose the correct sentence:",
                                options = listOf(
                                    "She doesn't likes mangoes.",
                                    "She don't like mangoes.",
                                    "She doesn't like mangoes.",
                                    "She not like mangoes."
                                ),
                                correctIndex = 2, points = 2f,
                                explanation = "À la 3e personne au négatif : doesn't + base verbale (like sans -s)."
                            )
                        )
                    ),
                    Chapter(
                        id = "en_past_modals",
                        subjectId = "anglais",
                        themeId = "en_grammar_theme",
                        numberLabel = "Unit 2",
                        title = "Past Simple, Past Continuous & Modals",
                        subtitle = "Verbes irréguliers, did/didn't, can/could, must/have to, should, may",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("en_pm1", "Conjuguer les verbes réguliers (-ed) et irréguliers courants (go/went, eat/ate, see/saw, have/had)"),
                            StudyPoint("en_pm2", "Utiliser did / didn't + base verbale aux formes interrogative et négative"),
                            StudyPoint("en_pm3", "Employer les modaux sans 'to' : can, could, must, should, may")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Past Tenses & Modal Auxiliaries",
                                bullets = listOf(
                                    "Past Simple (yesterday, last week, ago) : I went to Bobo. Q : Did you go? Nég. : I didn't go.",
                                    "Past Continuous : was/were + V-ing (action interrompue) : I was studying when my friend arrived.",
                                    "Modals (toujours + base verbale sans 'to') : can/could (capacité/permission), must/have to (obligation), should (conseil), may/might (possibilité)."
                                ),
                                highlightNote = "Piège : on ne dit jamais 'He musts go' ni 'You should to study' !"
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("den_mod", "Modal auxiliary", "Verbe invariable suivi directement de la base verbale sans 'to' (can, must, should, may).")
                        ),
                        flashcards = listOf(
                            Flashcard("fcen2", "Past Simple de : go, eat, see, meet, have", "went, ate, saw, met, had."),
                            Flashcard("fcen_m", "Quel modal exprime un conseil ?", "should (ex : You should study hard).")
                        ),
                        questions = listOf(
                            Question(
                                id = "enq2", subjectId = "anglais", chapterId = "en_past_modals",
                                type = QuestionType.TRUE_FALSE, difficulty = Difficulty.FACILE,
                                prompt = "True or False: 'Yesterday, I went to Bobo-Dioulasso' is in the Past Simple.",
                                options = listOf("Vrai (True)", "Faux (False)"),
                                correctIndex = 0, points = 1f,
                                explanation = "True! 'went' is the irregular past simple of 'go'."
                            ),
                            Question(
                                id = "enq_m1", subjectId = "anglais", chapterId = "en_past_modals",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Les modaux (must, should, can) ne prennent ni -s ni 'to' !",
                                prompt = "Which sentence is correct?",
                                options = listOf(
                                    "Students must to wear uniforms.",
                                    "Students musts wear uniforms.",
                                    "Students must wear uniforms.",
                                    "Students must wearing uniforms."
                                ),
                                correctIndex = 2, points = 2f,
                                explanation = "Modal + base verbale (sans 'to' et sans -s) : must wear."
                            )
                        )
                    )
                )
            ),
            ThemeUnit(
                id = "en_vocab_reading",
                title = "Module 2 : Vocabulary, Themes & Reading",
                chapters = listOf(
                    Chapter(
                        id = "en_themes_reading",
                        subjectId = "anglais",
                        themeId = "en_vocab_reading",
                        numberLabel = "Unit 3",
                        title = "Family, Health, Environment & Reading Strategy",
                        subtitle = "Vocabulaire officiel BF, Wh- questions, True/False justifié",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("en_vr1", "Connaître le lexique : Family, Health/Malaria, Environment/Road safety, ICT"),
                            StudyPoint("en_vr2", "Appliquer Skimming (survol) et Scanning (repérage de mots-clés)"),
                            StudyPoint("en_vr3", "Répondre aux Wh- questions (Who, Where, When, Why → Because...)")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Vocabulaire par thèmes (4ème BF)",
                                bullets = listOf(
                                    "Family : relatives (proches), elders (aînés), generation gap, wedding, custom.",
                                    "Health : malaria (paludisme), HIV/AIDS, prevention, smoking, mosquito net, hospital.",
                                    "Environment & Road safety : deforestation, drought (sécheresse), rubbish (ordures), helmet (casque), traffic lights.",
                                    "ICT & Education : smartphone, internet, research, scholarship (bourse)."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("den1", "Malaria", "Paludisme (maladie transmise par les moustiques)."),
                            DefinitionItem("den2", "Drought", "Sécheresse (manque prolongé de pluie)."),
                            DefinitionItem("den3", "Helmet", "Casque de protection (sécurité routière).")
                        ),
                        flashcards = listOf(
                            Flashcard("fcen_v1", "Traduis 'rubbish' et 'drought'", "ordures/déchets ; sécheresse."),
                            Flashcard("fcen_v2", "Par quel mot commence-t-on la réponse à 'Why...?'", "Because...")
                        ),
                        questions = listOf(
                            Question(
                                id = "enq_v1", subjectId = "anglais", chapterId = "en_themes_reading",
                                type = QuestionType.MATCHING, difficulty = Difficulty.FACILE,
                                prompt = "Match each English word with its French meaning:",
                                matchPairs = listOf(
                                    MatchPair("Malaria", "Paludisme"),
                                    MatchPair("Drought", "Sécheresse"),
                                    MatchPair("Helmet", "Casque"),
                                    MatchPair("Scholarship", "Bourse d'études")
                                ),
                                points = 4f,
                                explanation = "Vocabulaire incontournable des devoirs d'anglais de 4ème au BF."
                            )
                        ),
                        situations = listOf(
                            IntegrationSituation(
                                id = "si_en_1",
                                title = "Writing / Reading task : Preventing Malaria",
                                context = "Write 4 short sentences in English to advise your younger brother on how to prevent malaria and protect the environment in his village.",
                                tasks = listOf(
                                    "Use 'should' or 'must' at least twice.",
                                    "Include the words 'mosquito net', 'clean', and 'trees'."
                                ),
                                totalPoints = 4f,
                                modelAnswer = "You must sleep under a mosquito net every night. We should keep our house and yard clean to avoid dirty water. We must not throw rubbish everywhere. Finally, we should plant trees to protect our environment.",
                                rubric = listOf(
                                    RubricCriterion("C1", "Task & Vocabulary", 2f, "Uses mosquito net, clean, trees correctly."),
                                    RubricCriterion("C2", "Grammar (modals)", 1f, "Correct use of should/must + base verb."),
                                    RubricCriterion("C3", "Clarity & Spelling", 1f, "4 clear, complete English sentences.")
                                )
                            )
                        )
                    )
                )
            )
        )
    )
}
