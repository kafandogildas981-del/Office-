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
import com.example.ui.theme.SubjectHistGeo

object HistGeoData {

    val subject = Subject(
        id = "histgeo",
        name = "Histoire-Géographie",
        shortName = "Hist-Géo",
        description = "Traites négrières, empires Mali/Songhaï, royaumes du BF, climats & CEDEAO — 4ème BF",
        source = SubjectSource.PROGRAMME_BF,
        sourceNote = "Cours recherchés et alignés sur le programme officiel d'Histoire-Géographie 4ème au Burkina Faso (APC).",
        accentColor = SubjectHistGeo,
        iconKey = "public",
        themes = listOf(
            ThemeUnit(
                id = "hg_hist",
                title = "Première partie : Histoire (Afrique & Burkina Faso)",
                chapters = listOf(
                    Chapter(
                        id = "hg_traites",
                        subjectId = "histgeo",
                        themeId = "hg_hist",
                        numberLabel = "Hist. 1",
                        title = "Les traites négrières et leurs conséquences",
                        subtitle = "Traite orientale, commerce triangulaire, abolition et bilan",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("hg_p1", "Distinguer traite orientale (transsaharienne/océan Indien) et traite atlantique"),
                            StudyPoint("hg_p2", "Décrire les 3 côtés du commerce triangulaire"),
                            StudyPoint("hg_p3", "Citer les conséquences pour l'Afrique, l'Europe et l'Amérique"),
                            StudyPoint("hg_p4", "Connaître les facteurs de l'abolition au XIXe siècle")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Commerce triangulaire (XVIe–XIXe siècle)",
                                bullets = listOf(
                                    "Europe → Afrique : produits manufacturés (armes, tissus, alcool, pacotille).",
                                    "Afrique → Amérique (« Passage du Milieu ») : captifs africains déportés dans des conditions inhumaines.",
                                    "Amérique → Europe : produits coloniaux (sucre, coton, tabac, café, or).",
                                    "Conséquences : dépeuplement et insécurité en Afrique ; enrichissement des ports européens et essor du capitalisme."
                                )
                            ),
                            SummarySection(
                                title = "Abolition au XIXe siècle",
                                bullets = listOf(
                                    "Favorisée par les idées des Lumières, les révoltes d'esclaves (Saint-Domingue / Haïti) et les mouvements abolitionnistes (Grande-Bretagne, France)."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dhg1", "Commerce triangulaire", "Traite atlantique reliant en triangle l'Europe, l'Afrique et l'Amérique."),
                            DefinitionItem("dhg_pm", "Passage du Milieu", "Traversée de l'océan Atlantique par les navires négriers transportant les captifs africains.")
                        ),
                        flashcards = listOf(
                            Flashcard("fchg2", "Que transportaient les navires entre l'Amérique et l'Europe ?", "Sucre, coton, tabac, café, or."),
                            Flashcard("fchg_ab", "Quel facteur a contribué à l'abolition de la traite au XIXe s. ?", "Les idées des Lumières, les révoltes d'esclaves et les abolitionnistes.")
                        ),
                        questions = listOf(
                            Question(
                                id = "hgq1", subjectId = "histgeo", chapterId = "hg_traites",
                                type = QuestionType.MATCHING, difficulty = Difficulty.FORT,
                                prompt = "Relie chaque trajet du commerce triangulaire à sa cargaison :",
                                matchPairs = listOf(
                                    MatchPair("Europe → Afrique", "Armes, tissus, pacotilles"),
                                    MatchPair("Afrique → Amérique", "Captifs / esclaves africains"),
                                    MatchPair("Amérique → Europe", "Sucre, coton, tabac, café")
                                ),
                                points = 3f,
                                explanation = "Schéma classique du commerce triangulaire atlantique."
                            )
                        )
                    ),
                    Chapter(
                        id = "hg_empires_bf",
                        subjectId = "histgeo",
                        themeId = "hg_hist",
                        numberLabel = "Hist. 2",
                        title = "Grands empires africains et royaumes du Burkina Faso",
                        subtitle = "Mali, Songhaï, royaumes Moosé (Wogodogo, Yatenga), Gwiriko, Kénédougou, Liptako",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("hg_e1", "Connaître les fondateurs/figures de l'Empire du Mali (Soundiata Keïta) et du Songhaï (Sonni Ali Ber, Askia Mohammed)"),
                            StudyPoint("hg_e2", "Citer les royaumes Moosé et le rôle du Mogho Naaba"),
                            StudyPoint("hg_e3", "Localiser Gwiriko, Kénédougou et Émirats peulhs du Liptako (Dori) et Guelgodji")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Empires du Mali et Songhaï",
                                bullets = listOf(
                                    "Empire du Mali (XIIIe–XVIIe s.) : fondé par Soundiata Keïta ; Charte de Kurukan Fuga ; centres intellectuels : Tombouctou et Djenné.",
                                    "Empire Songhaï (XVe–XVIe s.) : Sonni Ali Ber puis Askia Mohammed ; le plus vaste empire d'Afrique de l'Ouest ; chute en 1591 (invasion marocaine)."
                                )
                            ),
                            SummarySection(
                                title = "Royaumes et peuples de l'actuel Burkina Faso",
                                bullets = listOf(
                                    "Royaumes Moosé (fusion de cavaliers venus de Gambaga et autochtones Nioniossé) : Tenkodogo (plus ancien), Wogodogo (Ouagadougou), Yatenga, Boussouma, Gulma. Pouvoir suprême : le Mogho Naaba.",
                                    "Ouest : Gwiriko (Dioulasso-ba / Bobo-Dioulasso) et Kénédougou (dynastie des Traoré).",
                                    "Nord / Est : Émirats peulhs du Liptako (Dori) et du Guelgodji.",
                                    "Sociétés lignagères (Ouest/Sud) : Bobo, Sénoufo, Lobi, Bwaba."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dhg_mn", "Mogho Naaba", "Souverain suprême du royaume de Wogodogo (Ouagadougou), entouré de ministres spécialisés."),
                            DefinitionItem("dhg_kf", "Charte de Kurukan Fuga", "Constitution orale célèbre de l'Empire du Mali attribuée à Soundiata Keïta.")
                        ),
                        flashcards = listOf(
                            Flashcard("fchg1", "Quel est le plus ancien royaume Moosé ?", "Tenkodogo."),
                            Flashcard("fchg_so", "En quelle année tombe l'Empire Songhaï face à l'invasion marocaine ?", "En 1591.")
                        ),
                        questions = listOf(
                            Question(
                                id = "hgq2", subjectId = "histgeo", chapterId = "hg_empires_bf",
                                type = QuestionType.MCQ, difficulty = Difficulty.FACILE,
                                prompt = "Qui a fondé l'Empire du Mali ?",
                                options = listOf("Sonni Ali Ber", "Soundiata Keïta", "Askia Mohammed", "Kankou Moussa"),
                                correctIndex = 1, points = 2f,
                                explanation = "Soundiata Keïta fonde l'Empire du Mali au XIIIe siècle (Charte de Kurukan Fuga)."
                            ),
                            Question(
                                id = "hgq_bf2", subjectId = "histgeo", chapterId = "hg_empires_bf",
                                type = QuestionType.MATCHING, difficulty = Difficulty.FORT,
                                prompt = "Associe chaque entité politique précoloniale à sa zone ou ville :",
                                matchPairs = listOf(
                                    MatchPair("Wogodogo", "Ouagadougou"),
                                    MatchPair("Gwiriko", "Bobo-Dioulasso (Dioulasso-ba)"),
                                    MatchPair("Émirat du Liptako", "Dori"),
                                    MatchPair("Kénédougou", "Dynastie des Traoré")
                                ),
                                points = 4f,
                                explanation = "Repères clés de l'histoire du Burkina Faso précolonial."
                            )
                        )
                    )
                )
            ),
            ThemeUnit(
                id = "hg_geo",
                title = "Seconde partie : Géographie (Burkina Faso & Afrique)",
                chapters = listOf(
                    Chapter(
                        id = "hg_geo_bf",
                        subjectId = "histgeo",
                        themeId = "hg_geo",
                        numberLabel = "Géo. 1–2",
                        title = "Climats, hydrographie, économie & CEDEAO/UEMOA",
                        subtitle = "Zones climatiques BF, fleuves africains, urbanisation, intégration régionale",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("hg_gp1", "Localiser les 3 zones climatiques du Burkina Faso (sahélien, soudano-sahélien, soudanien)"),
                            StudyPoint("hg_gp2", "Citer les grands fleuves d'Afrique (Nil, Congo, Niger, Volta/Mouhoun)"),
                            StudyPoint("hg_gp3", "Expliquer les défis du développement (enclavement, exode rural) et le rôle de la CEDEAO/UEMOA")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Climat & Hydrographie",
                                bullets = listOf(
                                    "Burkina Faso : Nord = climat sahélien (< 600 mm/an, steppe) ; Centre = soudano-sahélien (600–900 mm) ; Sud-Ouest = soudanien/tropical humide (> 900 mm, savane boisée).",
                                    "Grands fleuves : Nil, Congo, Niger ; au BF : Mouhoun, Nakambé, Nazinon, Comoé."
                                )
                            ),
                            SummarySection(
                                title = "Population, Économie & Intégration régionale",
                                bullets = listOf(
                                    "Population africaine jeune en forte croissance, exode rural vers Ouagadougou/Bobo-Dioulasso.",
                                    "Agriculture vivrière (mil, sorgho, maïs) et de rente (coton, cacao, café).",
                                    "UEMOA (8 pays, monnaie FCFA) et CEDEAO (coopération économique et libre circulation) aident à surmonter l'enclavement du Burkina Faso."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dhg3", "Diagramme ombrothermique", "Graphique combinant températures (courbe) et précipitations (barres) mois par mois."),
                            DefinitionItem("dhg4", "Enclavement", "Situation d'un pays sans accès direct à la mer, comme le Burkina Faso."),
                            DefinitionItem("dhg5", "UEMOA", "Union Économique et Monétaire Ouest-Africaine (8 États partageant le franc CFA).")
                        ),
                        flashcards = listOf(
                            Flashcard("fchg3", "Quelle zone climatique du BF est la plus humide ?", "La zone soudanienne au Sud-Ouest (> 900 mm/an)."),
                            Flashcard("fchg4", "Quel défi géographique impose au BF l'intégration régionale ?", "L'enclavement (absence d'accès direct à la mer).")
                        ),
                        questions = listOf(
                            Question(
                                id = "hgq3", subjectId = "histgeo", chapterId = "hg_geo_bf",
                                type = QuestionType.TRUE_FALSE, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Attention au sens Nord ↔ Sud au Burkina Faso !",
                                prompt = "Vrai ou Faux : Le climat sahélien domine dans le Sud-Ouest du Burkina Faso.",
                                options = listOf("Vrai", "Faux"),
                                correctIndex = 1, points = 1f,
                                explanation = "Faux ! Le climat sahélien est au NORD. Le Sud-Ouest est soudanien (humide)."
                            )
                        ),
                        situations = listOf(
                            IntegrationSituation(
                                id = "si_hg_1",
                                title = "Analyse : L'importance de l'intégration régionale",
                                context = "Le Burkina Faso est un pays enclavé qui exporte du coton et des minerais via les ports des pays côtiers voisins.",
                                tasks = listOf(
                                    "1. Définis « enclavement » (1 pt).",
                                    "2. Cite deux avantages de l'UEMOA ou de la CEDEAO pour l'économie du Burkina Faso (2 pts)."
                                ),
                                totalPoints = 3f,
                                modelAnswer = "1. L'enclavement est la situation géographique d'un pays qui n'a pas d'accès direct à la mer ou à l'océan.\n2. L'UEMOA/CEDEAO facilitent le transit des marchandises vers les ports côtiers, suppriment ou réduisent les barrières douanières et dynamisent le commerce grâce à la monnaie commune (FCFA pour l'UEMOA).",
                                rubric = listOf(
                                    RubricCriterion("C1", "Définition", 1f, "Définition exacte de l'enclavement."),
                                    RubricCriterion("C2", "Avantages", 1.5f, "2 avantages précis (commerce, transit, monnaie FCFA)."),
                                    RubricCriterion("C3", "Clarté", 0.5f, "Texte structuré.")
                                )
                            )
                        )
                    )
                )
            )
        )
    )
}
