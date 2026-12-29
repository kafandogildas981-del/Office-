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
import com.example.ui.theme.SubjectPhysique

object PhysiqueData {

    val subject = Subject(
        id = "physique",
        name = "Physique-Chimie",
        shortName = "Physique",
        description = "Cours complets : Chimie (combustions, atomes) & Physique (mécanique, électricité) — 4ème BF",
        source = SubjectSource.PROGRAMME_BF,
        sourceNote = "Cours recherchés et alignés sur le programme officiel de Physique-Chimie 4ème au Burkina Faso (API/APC).",
        accentColor = SubjectPhysique,
        iconKey = "science",
        themes = listOf(
            ThemeUnit(
                id = "pc_chimie",
                title = "Partie Chimie : Combustions et structure de la matière",
                chapters = listOf(
                    Chapter(
                        id = "pc_combustions",
                        subjectId = "physique",
                        themeId = "pc_chimie",
                        numberLabel = "Chimie 1",
                        title = "Les combustions et le triangle du feu",
                        subtitle = "Combustion complète / incomplète, butane, sécurité domestique au BF",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("pc_c1", "Nommer les 3 éléments du triangle du feu (combustible, comburant, chaleur)"),
                            StudyPoint("pc_c2", "Comparer combustion complète (flamme bleue) et incomplète (flamme jaune/suie)"),
                            StudyPoint("pc_c3", "Expliquer le danger mortel du monoxyde de carbone (CO)"),
                            StudyPoint("pc_c4", "Relier l'usage du gaz butane à la protection de l'environnement au Burkina Faso")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "1. Triangle du feu et types de combustions",
                                bullets = listOf(
                                    "Triangle du feu : Combustible (bois, charbon, butane) + Comburant (dioxygène O₂ de l'air) + Énergie d'activation (flamme/étincelle).",
                                    "Combustion COMPLÈTE (O₂ suffisant) : flamme bleue, très chaude → produit CO₂ (trouble l'eau de chaux) + H₂O.",
                                    "Combustion INCOMPLÈTE (O₂ insuffisant) : flamme jaune éclairante, fumée noire/suie → produit carbone (C) + monoxyde de carbone (CO, gaz inodore et mortel !).",
                                    "Contexte Burkina Faso : utiliser le gaz butane réduit la coupe du bois et lutte contre le déboisement."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dpc1", "Combustion", "Transformation chimique où un combustible brûle avec un comburant en dégageant chaleur et lumière."),
                            DefinitionItem("dpc2", "Comburant", "Corps qui entretient la combustion (dans l'air : le dioxygène O₂)."),
                            DefinitionItem("dpc_co", "Monoxyde de carbone (CO)", "Gaz très toxique et inodore formé lors d'une combustion incomplète.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcpc1", "Couleur de flamme d'une combustion complète du butane ?", "Bleue (bonne arrivée d'air / dioxygène)."),
                            Flashcard("fcpc2", "Que faut-il enlever pour éteindre un feu ?", "Un seul des 3 éléments du triangle du feu (combustible, comburant ou chaleur).")
                        ),
                        questions = listOf(
                            Question(
                                id = "pcq1", subjectId = "physique", chapterId = "pc_combustions",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Le CO₂ trouble l'eau de chaux, mais c'est le CO (monoxyde de carbone) qui est mortel !",
                                prompt = "Lors d'une combustion incomplète du butane, quel gaz inodore est extrêmement toxique ?",
                                options = listOf("Le dioxygène (O₂)", "Le diazote (N₂)", "Le monoxyde de carbone (CO)", "La vapeur d'eau (H₂O)"),
                                correctIndex = 2, points = 2f,
                                explanation = "Une combustion incomplète (flamme jaune) produit du monoxyde de carbone (CO) et du carbone (suie)."
                            )
                        ),
                        situations = listOf(
                            IntegrationSituation(
                                id = "si_pc_1",
                                title = "Situation d'intégration : La flamme jaune du foyer à gaz",
                                context = "Chez toi, la flamme de la gazinière est devenue jaune et noircit le fond de la casserole.",
                                tasks = listOf(
                                    "1. Identifie le type de combustion (0,5 pt).",
                                    "2. Explique la cause et cite le gaz dangereux produit (1,5 pt).",
                                    "3. Propose deux solutions de sécurité (1 pt)."
                                ),
                                totalPoints = 3f,
                                modelAnswer = "1. C'est une combustion incomplète.\n2. Cause : manque de dioxygène (arrivée d'air bouchée). Gaz toxique : monoxyde de carbone (CO), plus du noir de carbone (suie).\n3. Bien aérer la cuisine et nettoyer/régler le brûleur (virole d'air) pour obtenir une flamme bleue.",
                                rubric = listOf(
                                    RubricCriterion("C1", "Diagnostic", 1f, "Combustion incomplète + manque d'O₂."),
                                    RubricCriterion("C2", "Vocabulaire PC", 1f, "CO, suie, flamme bleue/jaune."),
                                    RubricCriterion("C3", "Prévention", 1f, "Aération + nettoyage/réglage du brûleur.")
                                )
                            )
                        )
                    ),
                    Chapter(
                        id = "pc_atomes",
                        subjectId = "physique",
                        themeId = "pc_chimie",
                        numberLabel = "Chimie 2",
                        title = "États physiques, atomes et molécules",
                        subtitle = "Changements d'état, symboles atomiques et formules moléculaires",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("pc_a1", "Connaître les noms des changements d'état (fusion, solidification, vaporisation, liquéfaction)"),
                            StudyPoint("pc_a2", "Connaître les symboles C, H, O, N, Fe, Cu, Al"),
                            StudyPoint("pc_a3", "Écrire les formules H₂O, O₂, CO₂, CO, CH₄, N₂")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Changements d'état & Formules",
                                bullets = listOf(
                                    "Solide → Liquide : fusion | Liquide → Solide : solidification.",
                                    "Liquide → Gaz : vaporisation | Gaz → Liquide : liquéfaction (condensation).",
                                    "Pendant un changement d'état d'un corps pur, la température reste CONSTANTE.",
                                    "Symboles : C (carbone), H (hydrogène), O (oxygène), N (azote), Fe (fer), Cu (cuivre)."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dpc_mol", "Molécule", "Assemblage neutre d'au moins deux atomes liés entre eux (ex : CO₂ = 1 C + 2 O).")
                        ),
                        flashcards = listOf(
                            Flashcard("fcpca1", "Combien d'atomes d'oxygène contient 1 molécule de CO₂ ?", "2 atomes d'oxygène (et 1 atome de carbone).")
                        ),
                        questions = listOf(
                            Question(
                                id = "pcq2", subjectId = "physique", chapterId = "pc_atomes",
                                type = QuestionType.MATCHING, difficulty = Difficulty.FACILE,
                                prompt = "Relie chaque molécule à sa formule chimique :",
                                matchPairs = listOf(
                                    MatchPair("Eau", "H₂O"),
                                    MatchPair("Dioxygène", "O₂"),
                                    MatchPair("Dioxyde de carbone", "CO₂"),
                                    MatchPair("Méthane", "CH₄")
                                ),
                                points = 4f,
                                explanation = "H₂O = eau, O₂ = dioxygène, CO₂ = dioxyde de carbone, CH₄ = méthane."
                            )
                        )
                    )
                )
            ),
            ThemeUnit(
                id = "pc_physique",
                title = "Partie Physique : Mécanique et Électricité",
                chapters = listOf(
                    Chapter(
                        id = "pc_masse_vol",
                        subjectId = "physique",
                        themeId = "pc_physique",
                        numberLabel = "Phys. 1",
                        title = "Masse volumique, Poids et Poussée d'Archimède",
                        subtitle = "ρ = m/V, P = m·g, flottabilité et conversions SI",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("pc_m1", "Calculer ρ = m / V et convertir 1 g/cm³ = 1000 kg/m³ (1 L = 1 dm³)"),
                            StudyPoint("pc_m2", "Distinguer masse (kg, balance) et poids (N, dynamomètre)"),
                            StudyPoint("pc_m3", "Calculer P = m × g (g ≈ 10 N/kg sur Terre)"),
                            StudyPoint("pc_m4", "Expliquer la poussée d'Archimède Fₐ = ρ_fluide × V_immergé × g et la flottabilité")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Formules de mécanique (4ème)",
                                bullets = listOf(
                                    "Masse volumique : ρ = m / V. Eau pure : ρ = 1 g/cm³ = 1 kg/L = 1000 kg/m³.",
                                    "Poids : P = m × g (P en Newton N, m en kg, g ≈ 9,8 ou 10 N/kg). Direction verticale, sens vers le bas.",
                                    "Poussée d'Archimède : force verticale dirigée vers le HAUT, égale au poids du fluide déplacé.",
                                    "Flottabilité : P > Fₐ ⇒ coule | P = Fₐ ⇒ entre deux eaux | P < Fₐ ⇒ flotte."
                                ),
                                highlightNote = "Piège : la masse est invariable partout (même sur la Lune) ; le poids change selon l'astre !"
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dpc3", "Masse volumique (ρ)", "Masse d'un corps par unité de volume (ρ = m/V)."),
                            DefinitionItem("dpc_arch", "Poussée d'Archimède", "Force verticale vers le haut exercée par un fluide sur tout corps immergé.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcpc4", "Poids d'un corps de 5 kg (g = 10 N/kg) ?", "P = 5 × 10 = 50 N."),
                            Flashcard("fcpc5", "Un corps a P = 12 N et Fₐ = 15 N. Flotte-t-il ?", "OUI, car Fₐ > P.")
                        ),
                        questions = listOf(
                            Question(
                                id = "pcq3", subjectId = "physique", chapterId = "pc_masse_vol",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Ne confonds pas masse (kg, balance) et poids (N, dynamomètre) !",
                                prompt = "Quel instrument mesure le POIDS d'un corps et en quelle unité ?",
                                options = listOf("Balance, en kilogramme (kg)", "Dynamomètre, en Newton (N)", "Voltmètre, en Volt (V)", "Éprouvette, en litre (L)"),
                                correctIndex = 1, points = 2f,
                                explanation = "Le poids est une force mesurée au dynamomètre en Newton (N)."
                            ),
                            Question(
                                id = "pcq_mv2", subjectId = "physique", chapterId = "pc_masse_vol",
                                type = QuestionType.TEXT_INPUT, difficulty = Difficulty.FORT,
                                prompt = "Un bloc de bois a une masse de 400 g et un volume de 500 cm³. Calcule sa masse volumique en g/cm³.",
                                keywords = listOf("0,8", "0.8"),
                                modelAnswer = "ρ = m / V = 400 / 500 = 0,8 g/cm³ (il flotte sur l'eau car 0,8 < 1).",
                                points = 2f,
                                explanation = "400 ÷ 500 = 0,8 g/cm³."
                            )
                        )
                    ),
                    Chapter(
                        id = "pc_elec_vit",
                        subjectId = "physique",
                        themeId = "pc_physique",
                        numberLabel = "Phys. 2",
                        title = "Vitesse moyenne, Intensité et Tension électrique",
                        subtitle = "v = d/t, ampèremètre en série, voltmètre en dérivation, lois des circuits",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("pc_e1", "Calculer v = d / t et convertir km/h ↔ m/s (facteur 3,6)"),
                            StudyPoint("pc_e2", "Brancher ampèremètre (en série, A) et voltmètre (en dérivation, V)"),
                            StudyPoint("pc_e3", "Appliquer les lois d'intensité (unicité en série, nœuds en dérivation)"),
                            StudyPoint("pc_e4", "Appliquer les lois de tension (additivité en série, unicité en dérivation)")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Lois électriques indispensables",
                                bullets = listOf(
                                    "Vitesse : v = d / t ; 1 m/s = 3,6 km/h.",
                                    "Circuit EN SÉRIE : I_total = I₁ = I₂ (unicité)  |  U_générateur = U₁ + U₂ (additivité).",
                                    "Circuit EN DÉRIVATION : I_principal = I₁ + I₂ (loi des nœuds)  |  U_générateur = U₁ = U₂ (unicité)."
                                ),
                                highlightNote = "Astuce mémo : Ampèremètre → Série (A·S) ; Voltmètre → Dérivation (V·D)."
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dpc4", "Tension électrique (U)", "Grandeur mesurée en Volts (V) aux bornes d'un dipôle à l'aide d'un voltmètre en dérivation."),
                            DefinitionItem("dpc_i", "Intensité (I)", "Débit de charges électriques mesuré en Ampères (A) avec un ampèremètre en série.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcpc3", "Dans un circuit en série avec 2 lampes, I₁ = 0,3 A. Que vaut I₂ ?", "0,3 A (unicité de l'intensité en série)."),
                            Flashcard("fcpc6", "Convertis 36 km/h en m/s.", "36 ÷ 3,6 = 10 m/s.")
                        ),
                        questions = listOf(
                            Question(
                                id = "pcq4", subjectId = "physique", chapterId = "pc_elec_vit",
                                type = QuestionType.TEXT_INPUT, difficulty = Difficulty.FORT,
                                prompt = "Convertis 72 km/h en m/s.",
                                keywords = listOf("20"),
                                modelAnswer = "72 ÷ 3,6 = 20 m/s.",
                                points = 2f,
                                explanation = "Pour passer de km/h à m/s, on divise par 3,6."
                            ),
                            Question(
                                id = "pcq5", subjectId = "physique", chapterId = "pc_elec_vit",
                                type = QuestionType.TRUE_FALSE, difficulty = Difficulty.FORT,
                                prompt = "Vrai ou Faux : Le voltmètre se branche en série pour mesurer la tension électrique.",
                                options = listOf("Vrai", "Faux"),
                                correctIndex = 1, points = 1f,
                                explanation = "Faux ! Le voltmètre se branche toujours EN DÉRIVATION (parallèle) aux bornes du dipôle."
                            ),
                            Question(
                                id = "pcq6", subjectId = "physique", chapterId = "pc_elec_vit",
                                type = QuestionType.MCQ, difficulty = Difficulty.EXPERT,
                                prompt = "Deux lampes sont en série sur une pile de 12 V. Si U₁ = 4,5 V, que vaut U₂ ?",
                                options = listOf("12 V", "4,5 V", "7,5 V", "16,5 V"),
                                correctIndex = 2, points = 2f,
                                explanation = "Loi d'additivité en série : U_pile = U₁ + U₂ ⇒ U₂ = 12 − 4,5 = 7,5 V."
                            )
                        )
                    )
                )
            )
        )
    )
}
