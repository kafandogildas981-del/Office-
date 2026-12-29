package com.example.data.content

import com.example.data.Difficulty
import com.example.data.MatchPair
import com.example.data.Question
import com.example.data.QuestionType
import com.example.data.RubricCriterion

object SvtQuestionsData {

    val all: List<Question> = listOf(
        // --- INTRO GEOLOGIE ---
        Question(
            id = "svt_q1", subjectId = "svt", chapterId = "svt_intro_geo",
            type = QuestionType.MCQ, difficulty = Difficulty.FACILE,
            prompt = "Quelle branche de la géologie étudie les fossiles ?",
            options = listOf("La pétrographie", "La paléontologie", "La stratigraphie", "La géographie"),
            correctIndex = 1, points = 1f,
            explanation = "La paléontologie étudie les fossiles (restes ou empreintes d'animaux et de plantes disparus). La pétrographie étudie les roches."
        ),
        Question(
            id = "svt_q2", subjectId = "svt", chapterId = "svt_intro_geo",
            type = QuestionType.TRUE_FALSE, difficulty = Difficulty.PIEGE, isTrap = true,
            trapExplanation = "Piège sur l'unité ! Beaucoup d'élèves répondent « le siècle » ou « le millier d'années ».",
            prompt = "Vrai ou Faux : L'unité conventionnelle de mesure du temps en géologie est le millier d'années.",
            options = listOf("Vrai", "Faux"),
            correctIndex = 1, points = 1f,
            explanation = "Faux ! L'unité conventionnelle en géologie est le million d'années (Ma)."
        ),
        Question(
            id = "svt_q3", subjectId = "svt", chapterId = "svt_intro_geo",
            type = QuestionType.MATCHING, difficulty = Difficulty.FORT,
            prompt = "Associe chaque événement marquant à son ère géologique (modèle devoir SVT) :",
            matchPairs = listOf(
                MatchPair("Trilobites et poissons", "Paléozoïque (Primaire)"),
                MatchPair("Dinosaures et ammonites", "Mésozoïque (Secondaire)"),
                MatchPair("Premiers primates", "Cénozoïque (Tertiaire)"),
                MatchPair("Homme moderne", "Quaternaire")
            ),
            points = 4f,
            explanation = "Primaire : trilobites/poissons. Secondaire : dinosaures/ammonites/oiseaux/plantes à fleurs. Tertiaire : primates/mammifères. Quaternaire : Homme moderne."
        ),
        Question(
            id = "svt_q4", subjectId = "svt", chapterId = "svt_intro_geo",
            type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
            trapExplanation = "Attention à la négation « laquelle est fausse » et à la profondeur de Lehmann (5100 km, pas 510 km).",
            prompt = "Parmi les affirmations suivantes sur la structure de la Terre, laquelle est FAUSSE ?",
            options = listOf(
                "La discontinuité de Moho sépare la croûte du manteau",
                "La discontinuité de Gutenberg est située à 2900 km",
                "Le noyau externe est solide et le noyau interne est liquide",
                "La discontinuité de Lehmann est située à 5100 km"
            ),
            correctIndex = 2, points = 2f,
            explanation = "C'est l'inverse ! Le noyau externe est LIQUIDE (~2000 km) et le noyau interne (graine) est SOLIDE (~1300 km)."
        ),
        Question(
            id = "svt_q5", subjectId = "svt", chapterId = "svt_intro_geo",
            type = QuestionType.TEXT_INPUT, difficulty = Difficulty.FORT,
            prompt = "Dans quelle couche de l'atmosphère se concentre la couche d'ozone (ozonosphère) ?",
            keywords = listOf("stratosphere", "stratosphère"),
            modelAnswer = "La stratosphère (entre 12 et 50 km d'altitude).",
            points = 2f,
            explanation = "L'ozone absorbe les rayons UV solaires dans la stratosphère (12 à 50 km), jouant le rôle de bouclier antiradiation."
        ),
        // --- ROCHES ENDOGENES ---
        Question(
            id = "svt_q6", subjectId = "svt", chapterId = "svt_roches_endo",
            type = QuestionType.MCQ, difficulty = Difficulty.FACILE,
            prompt = "Quels sont les trois minéraux essentiels du granite ?",
            options = listOf(
                "Quartz, calcite et olivine",
                "Quartz, feldspath et mica noir",
                "Mica, pyroxène et sel gemme",
                "Feldspath, gypse et argile"
            ),
            correctIndex = 1, points = 2f,
            explanation = "Le granite est composé de quartz (très dur, gris), feldspath (dur, blanc/rose) et mica noir (tendre, paillettes brillantes)."
        ),
        Question(
            id = "svt_q7", subjectId = "svt", chapterId = "svt_roches_endo",
            type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
            trapExplanation = "Piège : on pourrait croire que « acide » signifie « fait effervescence avec HCl ». Non ! En pétrographie, acide = riche en silice.",
            prompt = "Pourquoi dit-on que le granite est une roche acide ?",
            options = listOf(
                "Parce qu'il fait effervescence avec l'acide chlorhydrique",
                "Parce qu'il contient en moyenne 70 % de silice",
                "Parce qu'il a un goût acide",
                "Parce qu'il est dissous par l'eau de pluie"
            ),
            correctIndex = 1, points = 2f,
            explanation = "En géologie, une roche est dite acide lorsqu'elle est riche en silice (granite ≈ 70%). Le basalte (<50% silice) est une roche basique."
        ),
        Question(
            id = "svt_q8", subjectId = "svt", chapterId = "svt_roches_endo",
            type = QuestionType.TRUE_FALSE, difficulty = Difficulty.EXPERT,
            prompt = "Vrai ou Faux : Le basalte résulte d'un refroidissement lent en profondeur, ce qui explique ses microlites.",
            options = listOf("Vrai", "Faux"),
            correctIndex = 1, points = 2f,
            explanation = "Faux ! Le basalte se forme en 2 temps (lent en profondeur pour quelques gros cristaux, puis rapide en surface pour les microlites et le verre). C'est le granite qui refroidit lentement en profondeur."
        ),
        // --- ROCHES EXOGENES ---
        Question(
            id = "svt_q9", subjectId = "svt", chapterId = "svt_roches_exo",
            type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
            trapExplanation = "Piège classique ! Porosité et perméabilité ne vont pas toujours ensemble.",
            prompt = "Laquelle de ces affirmations sur l'argile est EXACTE ?",
            options = listOf(
                "L'argile est non poreuse et très perméable",
                "L'argile est poreuse mais imperméable (retient l'eau dans ses pores)",
                "L'argile est une roche meuble comme le sable",
                "L'argile fait effervescence avec l'acide chlorhydrique"
            ),
            correctIndex = 1, points = 2f,
            explanation = "L'argile est poreuse (petits espaces) mais imperméable en grand car ses fines lamelles retiennent l'eau et bloquent son passage."
        ),
        Question(
            id = "svt_q10", subjectId = "svt", chapterId = "svt_roches_exo",
            type = QuestionType.MATCHING, difficulty = Difficulty.FORT,
            prompt = "Relie chaque roche à sa catégorie exacte :",
            matchPairs = listOf(
                MatchPair("Sable et Argile", "Sédimentaire détritique"),
                MatchPair("Calcaire et Sel gemme", "Sédimentaire chimique"),
                MatchPair("Pétrole brut", "Sédimentaire biogénique"),
                MatchPair("Latérite et Bauxite", "Roche résiduelle")
            ),
            points = 4f,
            explanation = "Sable/argile : détritiques. Calcaire/sel gemme : chimiques. Pétrole : biogénique. Latérite/bauxite : résiduelles."
        ),
        Question(
            id = "svt_q11", subjectId = "svt", chapterId = "svt_roches_exo",
            type = QuestionType.MCQ, difficulty = Difficulty.FORT,
            prompt = "Dans un piège à pétrole, quel est l'ordre correct des fluides de HAUT en BAS ?",
            options = listOf(
                "Eau — Pétrole — Gaz",
                "Gaz — Pétrole — Eau",
                "Pétrole — Gaz — Eau",
                "Gaz — Eau — Pétrole"
            ),
            correctIndex = 1, points = 2f,
            explanation = "Par ordre de densité croissante : le gaz (le moins dense) est en haut, le pétrole au milieu et l'eau (la plus dense) en bas."
        ),
        Question(
            id = "svt_q12", subjectId = "svt", chapterId = "svt_roches_exo",
            type = QuestionType.TEXT_INPUT, difficulty = Difficulty.FACILE,
            prompt = "Quel test chimique simple permet de reconnaître une roche calcaire ?",
            keywords = listOf("acide", "hcl", "chlorhydrique", "effervescence"),
            modelAnswer = "Verser quelques gouttes d'acide chlorhydrique (HCl) dilué : il se produit une vive effervescence (dégagement de CO₂).",
            points = 2f,
            explanation = "CaCO₃ + 2HCl → CaCl₂ + CO₂ + H₂O. Le gaz carbonique (CO₂) trouble l'eau de chaux."
        ),
        Question(
            id = "svt_q13", subjectId = "svt", chapterId = "svt_roches_exo",
            type = QuestionType.MCQ, difficulty = Difficulty.FACILE,
            prompt = "Quel est le principal minerai utilisé pour produire l'aluminium ?",
            options = listOf("La latérite", "La bauxite", "Le kaolin", "Le gypse"),
            correctIndex = 1, points = 1f,
            explanation = "La bauxite est riche en hydroxyde d'aluminium ; on en extrait l'alumine (Al₂O₃) puis l'aluminium."
        ),
        // --- METAMORPHIQUES ---
        Question(
            id = "svt_q14", subjectId = "svt", chapterId = "svt_roches_meta",
            type = QuestionType.MATCHING, difficulty = Difficulty.FORT,
            prompt = "Associe chaque roche d'origine à la roche métamorphique obtenue (PDF p.13) :",
            matchPairs = listOf(
                MatchPair("Granite", "Gneiss"),
                MatchPair("Calcaire", "Marbre"),
                MatchPair("Argile", "Ardoise / Schiste"),
                MatchPair("Sable", "Quartzite")
            ),
            points = 4f,
            explanation = "Granite → Gneiss ; Calcaire → Marbre ; Argile → Ardoise/Schiste ; Sable → Quartzite ; Basalte → Amphibolite."
        ),
        Question(
            id = "svt_q15", subjectId = "svt", chapterId = "svt_roches_meta",
            type = QuestionType.MCQ, difficulty = Difficulty.EXPERT,
            prompt = "Si la température augmente de 30 °C par km (gradient thermique), de combien augmente-t-elle à 4 km de profondeur ?",
            options = listOf("60 °C", "90 °C", "120 °C", "150 °C"),
            correctIndex = 2, points = 2f,
            explanation = "4 km × 30 °C/km = +120 °C."
        ),
        // --- MINES BURKINA ---
        Question(
            id = "svt_q16", subjectId = "svt", chapterId = "svt_mines_bf",
            type = QuestionType.MATCHING, difficulty = Difficulty.FORT,
            prompt = "Associe chaque ressource minière à son site au Burkina Faso :",
            matchPairs = listOf(
                MatchPair("Or", "Essakane (Oudalan)"),
                MatchPair("Zinc", "Perkoa (Centre-Ouest)"),
                MatchPair("Manganèse", "Tambao (Oudalan)"),
                MatchPair("Phosphate", "Kodjari (Sahel)")
            ),
            points = 4f,
            explanation = "Or : Essakane/Inata/Taparko/Bissa/Boungou/Youga/Mana. Zinc : Perkoa. Manganèse : Tambao. Phosphate : Kodjari."
        ),
        // --- VOLCANISME & SEISMES ---
        Question(
            id = "svt_q17", subjectId = "svt", chapterId = "svt_phen_internes",
            type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
            trapExplanation = "Piège : les élèves confondent souvent l'échelle linéaire (×2) et l'échelle de Richter logarithmique (×10 par degré).",
            prompt = "Un séisme de magnitude 7 est combien de fois plus intense qu'un séisme de magnitude 5 ?",
            options = listOf("2 fois", "20 fois", "100 fois", "1000 fois"),
            correctIndex = 2, points = 2f,
            explanation = "Chaque degré correspond à une intensité 10 fois plus forte : de 5 à 7 il y a 2 degrés → 10 × 10 = 100 fois."
        ),
        Question(
            id = "svt_q18", subjectId = "svt", chapterId = "svt_phen_internes",
            type = QuestionType.TRUE_FALSE, difficulty = Difficulty.PIEGE, isTrap = true,
            trapExplanation = "Piège de vocabulaire : sismographe vs sismogramme.",
            prompt = "Vrai ou Faux : Le sismogramme est l'appareil qui enregistre les ondes sismiques.",
            options = listOf("Vrai", "Faux"),
            correctIndex = 1, points = 1f,
            explanation = "Faux ! L'appareil s'appelle le sismographe ; le sismogramme est l'enregistrement (le graphique) produit."
        ),
        Question(
            id = "svt_q19", subjectId = "svt", chapterId = "svt_phen_internes",
            type = QuestionType.TEXT_INPUT, difficulty = Difficulty.FORT,
            prompt = "Cite la différence entre une lave fluide et une lave visqueuse (teneur en silice et longueur des coulées).",
            keywords = listOf("silice", "45", "65", "longue", "courte", "basalte"),
            modelAnswer = "La lave fluide est pauvre en silice (~45%) et donne de longues coulées (basalte). La lave visqueuse est riche en silice (~65%) et forme des coulées courtes (rhyolite).",
            points = 3f,
            explanation = "Plus une lave est riche en silice, plus elle est visqueuse et s'écoule lentement."
        ),
        // --- PHENOMENES EXTERNES ---
        Question(
            id = "svt_q20", subjectId = "svt", chapterId = "svt_phen_externes",
            type = QuestionType.MCQ, difficulty = Difficulty.FACILE,
            prompt = "Comment appelle-t-on le passage de la vapeur d'eau en nuages (gouttelettes) ?",
            options = listOf("L'évaporation", "La condensation", "Le lessivage", "L'infiltration"),
            correctIndex = 1, points = 1f,
            explanation = "La condensation transforme la vapeur d'eau en minuscules gouttelettes formant les nuages."
        ),
        // --- SOLS ---
        Question(
            id = "svt_q21", subjectId = "svt", chapterId = "svt_sols",
            type = QuestionType.MCQ, difficulty = Difficulty.FORT,
            prompt = "Lors d'un test de sédimentation d'un sol dans un bocal d'eau, quelle couche se dépose tout au fond ?",
            options = listOf("L'argile", "Le limon", "Le sable", "L'humus"),
            correctIndex = 2, points = 2f,
            explanation = "Les particules les plus lourdes (sable) tombent en premier au fond, puis le limon, puis l'argile, et les matières organiques flottent en surface."
        ),
        Question(
            id = "svt_q22", subjectId = "svt", chapterId = "svt_sols",
            type = QuestionType.MCQ, difficulty = Difficulty.FACILE,
            prompt = "Quel type de sol du Burkina Faso est surtout utilisé pour la culture du riz ?",
            options = listOf("Les lithosols", "Les sols hydromorphes", "Les cuirasses latéritiques", "Les sols dunaires"),
            correctIndex = 1, points = 2f,
            explanation = "Les sols hydromorphes, saturés d'eau une partie de l'année (rivières, marécages), conviennent parfaitement à la riziculture."
        ),
        // --- BIOLOGIE : REPRODUCTION ---
        Question(
            id = "svt_q23", subjectId = "svt", chapterId = "svt_bio_caracteres",
            type = QuestionType.TRUE_FALSE, difficulty = Difficulty.PIEGE, isTrap = true,
            trapExplanation = "Piège : la séparation des voies urinaires et génitales diffère entre l'homme et la femme.",
            prompt = "Vrai ou Faux : Chez la femme, les voies urinaires et génitales sont confondues dans le même canal.",
            options = listOf("Vrai", "Faux"),
            correctIndex = 1, points = 2f,
            explanation = "Faux ! Elles sont totalement séparées chez la femme, mais confondues chez l'homme au niveau de l'urètre (uro-spermiducte)."
        ),
        Question(
            id = "svt_q24", subjectId = "svt", chapterId = "svt_bio_fonctionnement",
            type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
            trapExplanation = "Piège classique du cycle menstruel ! Ne divise JAMAIS la durée du cycle par 2 !",
            prompt = "Une femme a un cycle régulier de 30 jours. Quel jour a lieu son ovulation ?",
            options = listOf("Le 14e jour", "Le 15e jour", "Le 16e jour", "Le 17e jour"),
            correctIndex = 2, points = 2f,
            explanation = "La phase post-ovulatoire est toujours constante (14 jours). Donc ovulation = 30 − 14 = 16e jour (période de fécondité : J13 à J17)."
        ),
        Question(
            id = "svt_q25", subjectId = "svt", chapterId = "svt_bio_fonctionnement",
            type = QuestionType.MCQ, difficulty = Difficulty.EXPERT,
            prompt = "Pour un cycle court de 24 jours, quelle est la période de fécondité ?",
            options = listOf("Du 12e au 16e jour", "Du 10e au 14e jour", "Du 7e au 11e jour", "Du 14e au 18e jour"),
            correctIndex = 2, points = 2f,
            explanation = "Ovulation = 24 − 14 = 10e jour. Période de fécondité = 3 jours avant + jour J + 1 jour après = J7 à J11."
        ),
        Question(
            id = "svt_q26", subjectId = "svt", chapterId = "svt_bio_fonctionnement",
            type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
            trapExplanation = "Piège : la pilule empêche une grossesse mais ne constitue pas une barrière contre les microbes.",
            prompt = "Quelle méthode contraceptive protège AUSSI contre les IST (comme le VIH/SIDA et la syphilis) ?",
            options = listOf("La pilule contraceptive", "Le préservatif (masculin ou féminin)", "L'abstinence périodique", "Le coït interrompu"),
            correctIndex = 1, points = 2f,
            explanation = "Seuls les préservatifs empêchent à la fois la grossesse et la transmission de certaines IST."
        ),
        Question(
            id = "svt_q27", subjectId = "svt", chapterId = "svt_bio_fonctionnement",
            type = QuestionType.ESSAY, difficulty = Difficulty.EXPERT,
            prompt = "Situation d'intégration : Explique à un ami la différence entre vrais jumeaux et faux jumeaux, puis explique le rôle du placenta (sans oubli du piège sur le mélange des sangs).",
            modelAnswer = "• Faux jumeaux : 2 ovules expulsés et fécondés par 2 spermatozoïdes différents → 2 placentas, sexes identiques ou différents.\n• Vrais jumeaux : 1 seul œuf qui se sépare en 2 embryons → 1 seul placenta, toujours du même sexe et très ressemblants.\n• Placenta : organe d'échanges (O₂, nutriments, anticorps vers le fœtus ; CO₂ et déchets vers la mère). Le sang maternel ne se mélange PAS directement avec le sang du fœtus.",
            rubric = listOf(
                RubricCriterion("C1", "Pertinence", 2f, "Différence vrais/faux jumeaux claire + nombre de placentas."),
                RubricCriterion("C2", "Outils SVT", 2f, "Mots-clés : ovule, œuf, placenta, O₂, nutriments, déchets, pas de mélange."),
                RubricCriterion("C3", "Cohérence", 1f, "Explication claire et structurée.")
            ),
            points = 5f,
            explanation = "Le placenta assure les échanges par contact des vaisseaux sans jamais mélanger le sang maternel et fœtal."
        )
    )
}
