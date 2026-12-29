package com.example.data.content

import com.example.data.Chapter
import com.example.data.DefinitionItem
import com.example.data.Difficulty
import com.example.data.Flashcard
import com.example.data.MatchPair
import com.example.data.Question
import com.example.data.QuestionType
import com.example.data.RubricCriterion
import com.example.data.StudyPoint
import com.example.data.Subject
import com.example.data.SubjectSource
import com.example.data.SummarySection
import com.example.data.ThemeUnit
import com.example.ui.theme.SubjectFrancais

object FrancaisData {

    val subject = Subject(
        id = "francais",
        name = "Français",
        shortName = "Français",
        description = "Lettre officielle, récit/portrait, argumentation, grammaire & conjugaison — 4ème BF",
        source = SubjectSource.PROGRAMME_BF,
        sourceNote = "Cours recherchés et alignés sur le programme officiel de Français 4ème au Burkina Faso (APC).",
        accentColor = SubjectFrancais,
        iconKey = "menu_book",
        themes = listOf(
            ThemeUnit(
                id = "fr_expression",
                title = "Modules d'expression écrite et lecture",
                chapters = listOf(
                    Chapter(
                        id = "fr_lettre",
                        subjectId = "francais",
                        themeId = "fr_expression",
                        numberLabel = "Ch. 1",
                        title = "La lettre officielle et la lettre privée",
                        subtitle = "En-tête BF, objet, formule d'appel, registre soutenu",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("fr_p1", "Connaître la mise en page complète d'une lettre officielle"),
                            StudyPoint("fr_p2", "Distinguer lettre officielle (vouvoiement, soutenu) et lettre privée (familier/courant)"),
                            StudyPoint("fr_p3", "Rédiger un objet clair et une formule finale respectueuse")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Structure obligatoire de la lettre officielle",
                                bullets = listOf(
                                    "En haut à gauche : timbre / coordonnées de l'expéditeur (nom, classe, contact).",
                                    "En haut à droite : lieu et date (ex : Ouagadougou, le 12 mars 2026).",
                                    "Destinataire : titre exact (À Monsieur le Directeur / Madame la Maire).",
                                    "Objet : résumé très court du motif de la lettre.",
                                    "Formule d'appel : « Monsieur le Directeur, » + corps (intro, développement motivé, conclusion).",
                                    "Formule finale de politesse + signature. Toujours utiliser le vouvoiement et le registre soutenu !"
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dfr1", "Registre soutenu", "Niveau de langue soigné et respectueux employé dans les lettres officielles et discours."),
                            DefinitionItem("dfr_obj", "Objet (lettre)", "Mention courte indiquant le but précis d'une lettre administrative.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcfr2", "Où place-t-on le lieu et la date dans une lettre officielle ?", "En haut à droite."),
                            Flashcard("fcfr3", "Quel registre emploie-t-on avec un Proviseur ou un Maire ?", "Le registre soutenu (ou courant soigné) avec vouvoiement.")
                        ),
                        questions = listOf(
                            Question(
                                id = "frq2", subjectId = "francais", chapterId = "fr_lettre",
                                type = QuestionType.ESSAY, difficulty = Difficulty.FORT,
                                prompt = "Rédaction : Écris une courte lettre officielle au Directeur de ton collège pour demander l'autorisation d'organiser une journée de salubrité.",
                                modelAnswer = "Ouagadougou, le [date]\nÀ Monsieur le Directeur du Collège\nObjet : Demande d'autorisation pour une journée de salubrité.\nMonsieur le Directeur,\nNous, élèves de la classe de 4ème, avons l'honneur de solliciter votre autorisation pour organiser une journée de nettoyage de la cour le samedi matin...\nVeuillez agréer, Monsieur le Directeur, l'expression de notre profond respect.\nSignature",
                                rubric = listOf(
                                    RubricCriterion("C1", "Mise en page officielle", 2f, "Date, destinataire, objet, formule d'appel, signature."),
                                    RubricCriterion("C2", "Pertinence", 1.5f, "Demande claire et motivée."),
                                    RubricCriterion("C3", "Langue & orthographe", 1.5f, "Registre soutenu, accords corrects.")
                                ),
                                points = 5f,
                                explanation = "Une lettre officielle suit un format normé strict et utilise la politesse administrative."
                            )
                        )
                    ),
                    Chapter(
                        id = "fr_recit_portrait",
                        subjectId = "francais",
                        themeId = "fr_expression",
                        numberLabel = "Ch. 2",
                        title = "Le récit, les focalisations et le portrait",
                        subtitle = "Schéma narratif, point de vue, portrait physique et moral",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("fr_rp1", "Citer les 5 étapes du schéma narratif"),
                            StudyPoint("fr_rp2", "Identifier les 3 focalisations (zéro, interne, externe)"),
                            StudyPoint("fr_rp3", "Construire un portrait physique ET moral enrichi d'adjectifs et comparaisons")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Schéma narratif & Focalisations",
                                bullets = listOf(
                                    "5 étapes : 1) Situation initiale (imparfait), 2) Élément perturbateur (passé simple), 3) Péripéties, 4) Élément de résolution, 5) Situation finale.",
                                    "Focalisation zéro (omniscient) : le narrateur sait tout (pensées, passé, futur).",
                                    "Focalisation interne : l'histoire est vue à travers un seul personnage.",
                                    "Focalisation externe : comme une caméra neutre, sans accès aux pensées."
                                )
                            ),
                            SummarySection(
                                title = "Le portrait dans le récit",
                                bullets = listOf(
                                    "Portrait physique : visage, corpulence, vêtements, démarche.",
                                    "Portrait moral : caractère, qualités, défauts, sentiments.",
                                    "Outils : adjectifs qualificatifs, relatives, comparaisons (comme, tel), métaphores."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dfr_omn", "Narrateur omniscient", "Narrateur qui sait tout des personnages, y compris leurs pensées secrètes (focalisation zéro)."),
                            DefinitionItem("dfr_met", "Métaphore", "Comparaison implicite sans outil de comparaison (ex : « ce lion a défendu son village »).")
                        ),
                        flashcards = listOf(
                            Flashcard("fcfr_rp1", "Quel temps domine dans la situation initiale d'un récit ?", "L'imparfait de l'indicatif (cadre et descriptions)."),
                            Flashcard("fcfr_rp2", "Quelle focalisation fonctionne comme une caméra neutre ?", "La focalisation externe.")
                        ),
                        questions = listOf(
                            Question(
                                id = "frq_rp1", subjectId = "francais", chapterId = "fr_recit_portrait",
                                type = QuestionType.MATCHING, difficulty = Difficulty.FORT,
                                prompt = "Relie chaque focalisation à sa caractéristique :",
                                matchPairs = listOf(
                                    MatchPair("Focalisation zéro", "Narrateur omniscient qui sait tout"),
                                    MatchPair("Focalisation interne", "Vue par les yeux d'un personnage"),
                                    MatchPair("Focalisation externe", "Observation neutre type caméra")
                                ),
                                points = 3f,
                                explanation = "Connaître ces trois points de vue est essentiel pour l'analyse de texte."
                            )
                        )
                    ),
                    Chapter(
                        id = "fr_argumentatif",
                        subjectId = "francais",
                        themeId = "fr_expression",
                        numberLabel = "Ch. 3",
                        title = "Le texte argumentatif et les connecteurs logiques",
                        subtitle = "Thème, thèse, arguments, exemples et dialogue argumentatif",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("fr_ar1", "Distinguer thème, thèse, arguments et exemples"),
                            StudyPoint("fr_ar2", "Classer les connecteurs logiques (addition, cause, conséquence, opposition)"),
                            StudyPoint("fr_ar3", "Rédiger un paragraphe argumentatif structuré")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Structure de l'argumentation",
                                bullets = listOf(
                                    "Thème = sujet général. Thèse = opinion défendue par l'auteur.",
                                    "Arguments = raisons logiques. Exemples = faits concrets illustrant chaque argument.",
                                    "Connecteurs : d'abord, ensuite, en outre (addition) ; car, parce que (cause) ; donc, par conséquent (conséquence) ; mais, cependant, pourtant (opposition)."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dfr_th", "Thèse", "Point de vue ou opinion que l'auteur cherche à faire adopter par le lecteur.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcfr_ar1", "Quel connecteur exprime la conséquence : 'car' ou 'par conséquent' ?", "Par conséquent ('car' exprime la cause).")
                        ),
                        questions = listOf(
                            Question(
                                id = "frq_ar1", subjectId = "francais", chapterId = "fr_argumentatif",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Ne confonds pas cause (pourquoi ?) et conséquence (résultat).",
                                prompt = "Dans « Il a beaucoup révisé, si bien qu'il a obtenu 18/20 », quelle relation exprime « si bien que » ?",
                                options = listOf("La cause", "La conséquence", "L'opposition", "Le but"),
                                correctIndex = 1, points = 2f,
                                explanation = "« Si bien que » introduit le résultat : c'est une conséquence."
                            )
                        )
                    )
                )
            ),
            ThemeUnit(
                id = "fr_langue",
                title = "Outils de la langue : Grammaire, Conjugaison, Orthographe",
                chapters = listOf(
                    Chapter(
                        id = "fr_grammaire_conj",
                        subjectId = "francais",
                        themeId = "fr_langue",
                        numberLabel = "Ch. 4",
                        title = "Phrase complexe, accords et modes verbaux",
                        subtitle = "Juxtaposition/coordination/subordination, participe passé, conditionnel, subjonctif",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("fr_g1", "Distinguer juxtaposition, coordination (mais-ou-et-donc-or-ni-car) et subordination"),
                            StudyPoint("fr_g2", "Accorder le participe passé avec être et avoir (COD placé avant)"),
                            StudyPoint("fr_g3", "Maîtriser imparfait / passé simple, conditionnel présent et subjonctif présent")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Grammaire & Accords essentiels",
                                bullets = listOf(
                                    "Phrase complexe = plusieurs verbes conjugués. Juxtaposition (, ; :), coordination (mais, ou, et, donc, or, ni, car), subordination (que, parce que, bien que...).",
                                    "Participe passé avec ÊTRE : accord avec le sujet (Elles sont arrivées).",
                                    "Participe passé avec AVOIR : accord avec le COD uniquement s'il est placé AVANT le verbe (Les mangues que j'ai achetées).",
                                    "Hypothèse : Si + imparfait → conditionnel présent (Si je révisais, je réussirais)."
                                ),
                                highlightNote = "Piège : après « si » de condition, on ne met JAMAIS de futur ni de conditionnel !"
                            ),
                            SummarySection(
                                title = "Terminaisons des modes clés",
                                bullets = listOf(
                                    "Imparfait : -ais, -ais, -ait, -ions, -iez, -aient.",
                                    "Conditionnel présent : radical du futur + terminaisons de l'imparfait.",
                                    "Subjonctif présent (souhait, doute, obligation après 'il faut que') : -e, -es, -e, -ions, -iez, -ent."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dfr2", "COD", "Complément d'objet direct répondant à « qui ? » ou « quoi ? » sans préposition."),
                            DefinitionItem("dfr_sub", "Subjonctif présent", "Mode verbal exprimant le doute, le souhait ou l'obligation (ex : il faut que tu réussisses).")
                        ),
                        flashcards = listOf(
                            Flashcard("fcfr1", "Accorde : « Les livres que j'ai (lire) ».", "lus (COD masculin pluriel placé avant « avoir »)."),
                            Flashcard("fcfr4", "Complète : « Si j'avais le temps, je (venir). »", "viendrais (conditionnel présent après si + imparfait).")
                        ),
                        questions = listOf(
                            Question(
                                id = "frq1", subjectId = "francais", chapterId = "fr_grammaire_conj",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Le COD « les fleurs » est placé AVANT l'auxiliaire avoir !",
                                prompt = "Choisis l'orthographe correcte : « Les fleurs que Maman a ... sont belles. »",
                                options = listOf("cueilli", "cueillie", "cueillies", "cueillis"),
                                correctIndex = 2, points = 2f,
                                explanation = "Avec avoir, accord avec le COD placé avant : « les fleurs » (fém. plur.) → cueillies."
                            ),
                            Question(
                                id = "frq_g2", subjectId = "francais", chapterId = "fr_grammaire_conj",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "« Les si n'aiment pas les -rais » ! Toujours si + imparfait → conditionnel.",
                                prompt = "Complète correctement : « Si tu ... plus tôt, tu ne serais pas en retard. »",
                                options = listOf("partirais", "partiras", "partais", "pars"),
                                correctIndex = 2, points = 2f,
                                explanation = "Avec « serais » (conditionnel présent) dans la principale, il faut l'imparfait après « si » : partais."
                            )
                        )
                    )
                )
            )
        )
    )
}
