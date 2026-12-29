package com.example.data.content

import com.example.data.Chapter
import com.example.data.DefinitionItem
import com.example.data.Flashcard
import com.example.data.IntegrationSituation
import com.example.data.RubricCriterion
import com.example.data.StudyPoint
import com.example.data.SummarySection
import com.example.data.ThemeUnit

object SvtGeologyPart1 {

    val introTheme = ThemeUnit(
        id = "svt_th_intro",
        title = "Introduction à la géologie",
        chapters = listOf(
            Chapter(
                id = "svt_intro_geo",
                subjectId = "svt",
                themeId = "svt_th_intro",
                numberLabel = "Intro",
                title = "La géologie, les ères géologiques et la Terre",
                subtitle = "Branches, importance, 5 grandes ères et structure interne",
                fromPdf = true,
                diagramIds = listOf("diag_terre"),
                studyPoints = listOf(
                    StudyPoint("svt_p1", "Définir la géologie et la distinguer de la géographie"),
                    StudyPoint("svt_p2", "Citer et définir 4 branches : pétrographie, paléontologie, stratigraphie, géodynamique"),
                    StudyPoint("svt_p3", "Expliquer 3 domaines d'importance : eau, grands travaux, ressources minières/énergétiques"),
                    StudyPoint("svt_p4", "Connaître les 5 grandes ères géologiques, leurs âges et leurs êtres vivants marquants"),
                    StudyPoint("svt_p5", "Décrire l'atmosphère (4 couches) et la structure interne de la Terre"),
                    StudyPoint("svt_p6", "Situer les discontinuités de Moho, Gutenberg (2900 km) et Lehmann (5100 km)")
                ),
                summarySections = listOf(
                    SummarySection(
                        title = "1. Géologie, branches et importance",
                        bullets = listOf(
                            "Géologie (grec géo = terre, logos = science) : science qui étudie la composition, la structure, l'histoire et l'évolution de la Terre.",
                            "À ne pas confondre avec la géographie (graphos = écrire), qui est la description de la Terre.",
                            "Pétrographie : étude et description des différentes roches.",
                            "Paléontologie : étude des fossiles (restes ou empreintes d'animaux/plantes disparus).",
                            "Stratigraphie : étude des couches de terrains pour établir leur superposition et leur âge.",
                            "Géodynamique : étude des forces agissant sur le globe (interne : volcans, séismes ; externe : vent, eau).",
                            "Importance : recherche de l'eau souterraine (hydrogéologie), réalisation des grands travaux (ponts, barrages), recherche des ressources minières et énergétiques."
                        )
                    ),
                    SummarySection(
                        title = "2. Les grandes ères géologiques (unité : le million d'années)",
                        bullets = listOf(
                            "Précambrien (-4,6 milliards à -500 Ma) : Archéen (cellules procaryotes, 3500 Ma) et Protérozoïque (eucaryotes, algues, premières faunes marines).",
                            "Paléozoïque / Ère primaire (-550 à -245 Ma) : invertébrés marins (trilobites, mollusques), poissons (-500 Ma), amphibiens (-400 Ma), insectes, reptiles (-310 Ma), forêts de fougères, colonisation terrestre.",
                            "Mésozoïque / Ère secondaire (-245 à -65 Ma) : dinosaures, ammonites, mammifères (-210 Ma), oiseaux (-150 Ma), plantes à fleurs/angiospermes (-120 Ma). Fin brutale : extinction des dinosaures et ammonites (~60% des espèces).",
                            "Cénozoïque / Ère tertiaire (-65 à -1,8 Ma) : grand essor des mammifères dans tous les milieux, apparition des premiers primates (-60 Ma).",
                            "Quaternaire (-1,8 Ma à nos jours) : caractérisée par la présence de l'Homme moderne."
                        )
                    ),
                    SummarySection(
                        title = "3. La planète Terre et sa structure interne",
                        bullets = listOf(
                            "La Terre est la 3e planète du système solaire (Pluton n'est plus considérée comme une planète). Surface : 2/3 d'océans (376 M km²) et 1/3 de continents (135 M km²).",
                            "Forme d'ellipsoïde aplati aux pôles : rayon 6381 km à l'équateur, 6371 km aux pôles.",
                            "Atmosphère (500 km) : Troposphère (0–12 km, météo), Stratosphère (12–50 km, couche d'ozone/ozonosphère), Mésosphère (50–80 km, froid jusqu'à -80°C), Thermosphère (>80 km).",
                            "Croûte terrestre : océanique (5–10 km) et continentale (30–60 km). Lithosphère = croûte + manteau supérieur (~120 km).",
                            "Manteau : globalement solide jusqu'à 2900 km (manteau externe, asthénosphère, manteau inférieur).",
                            "Noyau (~3400 km de rayon) : noyau externe liquide (2000 km) et noyau interne solide/graine (1300 km).",
                            "Discontinuités : Moho (croûte/manteau), Gutenberg (2900 km, manteau/noyau), Lehmann (5100 km, noyau externe/interne)."
                        ),
                        highlightNote = "Vérification corrigée : le texte p.9 du PDF contient une coquille « 510 km » pour Lehmann, mais le schéma officiel p.10 indique bien 5100 km (valeur exacte)."
                    )
                ),
                definitions = listOf(
                    DefinitionItem("def_geologie", "Géologie", "Science qui étudie la Terre dans sa composition, sa structure, son histoire et son évolution, en surface et en profondeur."),
                    DefinitionItem("def_petro", "Pétrographie", "Branche de la géologie qui étudie et décrit les différentes roches."),
                    DefinitionItem("def_paleo", "Paléontologie", "Branche de la géologie qui étudie les fossiles (restes ou empreintes d'êtres vivants disparus)."),
                    DefinitionItem("def_strati", "Stratigraphie", "Branche qui étudie les couches de terrains pour déterminer leur superposition et leur âge."),
                    DefinitionItem("def_geodyn", "Géodynamique", "Étude des forces internes (volcans, séismes) et externes (eau, vent) modifiant le globe terrestre."),
                    DefinitionItem("def_ere", "Ère géologique", "Grande division des temps géologiques caractérisée par des événements biologiques, climatiques et géologiques."),
                    DefinitionItem("def_litho", "Lithosphère", "Enveloppe rigide formée par l'écorce terrestre et le manteau supérieur (environ 120 km d'épaisseur)."),
                    DefinitionItem("def_ozone", "Ozonosphère", "Zone de la stratosphère (12–50 km) concentrant l'ozone, qui joue le rôle de bouclier antiradiation.")
                ),
                flashcards = listOf(
                    Flashcard("fc_geo1", "Quelle est l'unité de mesure du temps en géologie ?", "Le million d'années (Ma)."),
                    Flashcard("fc_geo2", "Quelle ère est marquée par les dinosaures et les ammonites ?", "Le Mésozoïque (ère secondaire, de -245 à -65 Ma)."),
                    Flashcard("fc_geo3", "Où se situe la couche d'ozone protectrice ?", "Dans la stratosphère, entre 12 et 50 km d'altitude."),
                    Flashcard("fc_geo4", "Que sépare la discontinuité de Gutenberg (2900 km) ?", "Le manteau inférieur (solide) du noyau externe (liquide)."),
                    Flashcard("fc_geo5", "Quel gaz des bombes aérosols détruit la couche d'ozone ?", "Le chlorofluorométhane (CFC / Fréon).")
                ),
                situations = listOf(
                    IntegrationSituation(
                        id = "si_1",
                        title = "Situation d'intégration 1 : Le forage du village",
                        context = "Dans un village confronté à un grave problème d'eau, les habitants veulent creuser un forage devant la concession du chef sans consulter de géologue. Plusieurs tentatives échouent. Paco, élève de 4ème, veut les convaincre.",
                        tasks = listOf(
                            "1. Cite trois domaines d'intervention de la géologie (1,75 pt).",
                            "2. Donne deux raisons qui prouvent que le géologue peut aider dans l'installation du forage (0,75 pt)."
                        ),
                        totalPoints = 2.5f,
                        modelAnswer = "1. La géologie intervient dans la recherche de l'eau, la recherche des ressources minières et énergétiques, la réalisation des grands travaux (ponts, barrages), la prévention des risques naturels et l'amélioration des rendements agricoles.\n2. Grâce à la pédologie (nature du sol) et à l'hydrogéologie (recherche des nappes souterraines), le géologue identifie avec précision l'emplacement favorable pour réussir le forage.",
                        rubric = listOf(
                            RubricCriterion("C1", "Pertinence", 0.75f, "3 domaines cités (0,25 pt) + 2 raisons liées au forage (0,5 pt)."),
                            RubricCriterion("C2", "Outils & concepts SVT", 1.5f, "Domaines exacts cités (1,5 pt) ; mots-clés : pédologie, hydrogéologie."),
                            RubricCriterion("C3", "Cohérence", 0.25f, "Texte structuré, logique et lisible.")
                        )
                    )
                )
            )
        )
    )

    val rocksTheme = ThemeUnit(
        id = "svt_th_roches",
        title = "Thème I : Étude de quelques roches",
        chapters = listOf(
            Chapter(
                id = "svt_roches_endo",
                subjectId = "svt",
                themeId = "svt_th_roches",
                numberLabel = "Ch. 1",
                title = "Les roches endogènes : Granite et Basalte",
                subtitle = "Roches magmatiques plutoniques et volcaniques",
                fromPdf = true,
                diagramIds = listOf("diag_cycle_roches"),
                studyPoints = listOf(
                    StudyPoint("svt_re1", "Savoir réaliser les tests d'étude des roches (dureté, cohérence, HCl, eau, densité)"),
                    StudyPoint("svt_re2", "Comparer les caractères du granite et du basalte (couleur, structure, minéraux, fossiles)"),
                    StudyPoint("svt_re3", "Distinguer les 3 minéraux du granite : quartz, feldspath, mica noir"),
                    StudyPoint("svt_re4", "Comparer la composition chimique : granite acide (70% silice) vs basalte basique (<50%)"),
                    StudyPoint("svt_re5", "Expliquer la formation plutonique (refroidissement lent) vs volcanique (2 temps)"),
                    StudyPoint("svt_re6", "Localiser le granite et le basalte au Burkina Faso et citer leurs utilités")
                ),
                summarySections = listOf(
                    SummarySection(
                        title = "1. Tests pratiques sur les roches",
                        bullets = listOf(
                            "Dureté : très dur (raye verre, quartz), dur (raye acier, feldspath), tendre (raye ongle, calcite), très tendre (rayé par ongle, sel/craie).",
                            "Cohérence : cohérente (ne s'effrite pas), friable (s'effrite en surface, craie/argile), meuble (grains libres, sable).",
                            "Test HCl (10%) : effervescence = présence de carbonate de calcium (CaCO₃).",
                            "Porosité ≠ perméabilité : l'argile est poreuse mais imperméable en grand !"
                        )
                    ),
                    SummarySection(
                        title = "2. Granite vs Basalte",
                        bullets = listOf(
                            "Granite : gris ou rose moucheté de noir, cohérent, structure grenue (holocristalline, cristaux 2–5 mm), non poreux, sans fossiles. Minéraux : mica noir (tendre, paillettes), feldspath (dur, blanc/rose), quartz (très dur, gris). Riche en silice (~70%) = roche acide.",
                            "Basalte : foncé/presque noir, cohérent, structure microlithique (semi-cristalline / semi-vitreuse avec verre + microlites), très dur (raye verre), non poreux, sans fossiles. Minéraux : feldspath, pyroxènes, olivine. Pauvre en silice (<50%) = roche basique.",
                            "Tous deux sont insolubles dans l'eau, sans effervescence à l'acide HCl et résistants à la chaleur."
                        )
                    ),
                    SummarySection(
                        title = "3. Formation, gisements au Burkina Faso et utilités",
                        bullets = listOf(
                            "Granite = roche magmatique plutonique : refroidissement LENT en profondeur → grands cristaux visibles (texture grenue). Ordre : feldspath & mica d'abord, quartz en dernier.",
                            "Basalte = roche magmatique volcanique (d'épanchement) : refroidissement en 2 temps (lent en profondeur → gros cristaux ; rapide à la surface → microlites + verre). Débit en prismes.",
                            "Gisements BF : granite à Bobo-Dioulasso, Ouagadougou, Fada N'Gourma ; basalte dans la Boucle du Mouhoun et les Hauts-Bassins.",
                            "Utilités : granite (pavés, bordures, colonnes, statues, empierrement) ; basalte (fibre de basalte pour industries spatiale/automobile, conduits d'eaux usées, jardinage)."
                        )
                    )
                ),
                definitions = listOf(
                    DefinitionItem("def_roche", "Roche", "Matériau constitutif de l'écorce terrestre formé par un assemblage homogène de minéraux."),
                    DefinitionItem("def_grenue", "Roche grenue", "Roche entièrement cristallisée (holocristalline) dont les cristaux sont visibles à l'œil nu et semblables à des grains (ex : granite)."),
                    DefinitionItem("def_micro", "Roche microlithique", "Roche semi-cristalline contenant de très petits cristaux en baguettes (microlites) noyés dans un verre (ex : basalte)."),
                    DefinitionItem("def_pluto", "Roche plutonique", "Roche magmatique résultant du refroidissement lent et total du magma en profondeur."),
                    DefinitionItem("def_volc", "Roche volcanique", "Roche magmatique formée à la surface suite à l'éruption de magma sous forme de lave."),
                    DefinitionItem("def_endogene", "Roche endogène", "Roche formée à l'intérieur de la Terre sous l'effet de la chaleur et de la pression.")
                ),
                flashcards = listOf(
                    Flashcard("fc_re1", "Quel est le minéral le plus dur et le plus tendre du granite ?", "Plus dur : Quartz (raye l'acier). Plus tendre : Mica noir (rayé par l'ongle)."),
                    Flashcard("fc_re2", "Pourquoi le granite est-il qualifié de roche acide ?", "Parce qu'il est riche en silice (~70% en moyenne)."),
                    Flashcard("fc_re3", "Quelle est la structure du basalte au microscope ?", "Microlithique (semi-cristalline / semi-vitreuse)."),
                    Flashcard("fc_re4", "Où trouve-t-on les gisements de basalte au Burkina Faso ?", "Dans la Boucle du Mouhoun et les Hauts-Bassins.")
                )
            ),
            Chapter(
                id = "svt_roches_exo",
                subjectId = "svt",
                themeId = "svt_th_roches",
                numberLabel = "Ch. 2",
                title = "Les roches exogènes : Sédimentaires et Résiduelles",
                subtitle = "Sable, argile, calcaire, sel gemme, pétrole brut, latérite, bauxite",
                fromPdf = true,
                diagramIds = listOf("diag_petrole"),
                studyPoints = listOf(
                    StudyPoint("svt_rx1", "Distinguer les 3 familles sédimentaires : détritique, chimique, biogénique"),
                    StudyPoint("svt_rx2", "Comparer sable (meuble, siliceux, acide) et argile (friable, feuilletée, plastique, basique)"),
                    StudyPoint("svt_rx3", "Décrire calcaire (CaCO₃, effervescence à HCl) et sel gemme (NaCl, soluble, évaporite)"),
                    StudyPoint("svt_rx4", "Expliquer la formation du pétrole brut : roche mère, migration, roche réservoir, couverture"),
                    StudyPoint("svt_rx5", "Connaître les produits dérivés du pétrole (essence, gasoil, kérosène, bitume, GPL)"),
                    StudyPoint("svt_rx6", "Décrire la latérite, la latérisation et la bauxite (roches résiduelles)")
                ),
                summarySections = listOf(
                    SummarySection(
                        title = "A. Roches sédimentaires détritiques : Sable et Argile",
                        bullets = listOf(
                            "Formées par l'accumulation de débris issus de l'érosion de roches préexistantes.",
                            "Sable : grains de 0,063 à 2 mm, roche meuble, poreuse, perméable, insoluble dans l'eau, riche en silice (SiO₂) → roche acide. Pas d'effervescence si quartzeux. Types : fluviatiles (brillants), marins (luisants, grossiers), éoliens (émoussés mats).",
                            "Argile : grains < 2 µm, roche friable, structure feuilletée, poreuse mais imperméable, plastique, insoluble, sans effervescence. Silicates d'alumine hydratés → basique. Argile pure = kaolin (porcelaine).",
                            "Autres détritiques : grès (grains soudés), graviers, kaolin, marne (calcaire + argile), limon."
                        )
                    ),
                    SummarySection(
                        title = "B. Roches sédimentaires chimiques : Calcaire et Sel gemme",
                        bullets = listOf(
                            "Formées par précipitation de minéraux dissous dans une solution.",
                            "Calcaire (CaCO₃) : tendre (rayé par acier), poreux, perméable, souvent fossilifère. Soluble dans l'eau chargée de CO₂. Vive effervescence avec HCl (dégage CO₂ qui trouble l'eau de chaux et éteint une flamme). Chauffé → chaux vive + CO₂.",
                            "Sel gemme (NaCl) : très tendre (rayable à l'ongle), cristallin, imperméable, très soluble dans l'eau, pas d'effervescence à HCl. Formé par évaporation = évaporite (ex : Taoudéni au Mali, Agadès au Niger).",
                            "Autres chimiques : silex (siliceux), calcite, gypse (plâtre, ciment)."
                        )
                    ),
                    SummarySection(
                        title = "C. Roches sédimentaires biogéniques : Pétrole brut",
                        bullets = listOf(
                            "Formées à partir de débris d'organismes vivants. Pétrole = mélange d'hydrocarbures (C et H), liquide combustible, insoluble dans l'eau (flotte), soluble dans solvants organiques.",
                            "Formation : plancton/matière organique → limon → kérogène → enfouissement (température + pression) dans la roche mère → migration primaire vers la roche réservoir (poreuse et perméable) → piégeage sous la roche couverture (imperméable).",
                            "Ordre de densité dans le piège (de haut en bas) : Gaz naturel, puis Pétrole brut, puis Eau.",
                            "Produits raffinés : essence (moteurs allumage commandé), gasoil/diesel (allumage par compression), kérosène (aviation), fioul, bitume (routes), lubrifiants, GPL.",
                            "Autres biogéniques : lignite, tourbe, charbon, calcaire corallien."
                        )
                    ),
                    SummarySection(
                        title = "D. Roches résiduelles : Latérite et Bauxite",
                        bullets = listOf(
                            "Formées sur place après lessivage des éléments solubles par les pluies tropicales (altération d'une roche mère).",
                            "Latérite : couleur rouge/orange due aux oxydes de fer (Fe₂O₃) et hydroxydes d'aluminium (Al₂O₃·3H₂O). Insoluble, sans effervescence. Durcit en cuirasse latéritique. Usages : routes, briques, construction.",
                            "Bauxite : principal minerai d'aluminium (alumine Al₂O₃), matériaux réfractaires et abrasifs."
                        )
                    )
                ),
                definitions = listOf(
                    DefinitionItem("def_detr", "Roche détritique", "Roche sédimentaire formée par l'accumulation de débris issus de la dégradation d'autres roches."),
                    DefinitionItem("def_evap", "Évaporite", "Roche sédimentaire chimique formée par évaporation de l'eau (sel gemme, sel marin, gypse)."),
                    DefinitionItem("def_hydro", "Hydrocarbure", "Composé organique constitué exclusivement d'atomes de carbone (C) et d'hydrogène (H)."),
                    DefinitionItem("def_rmere", "Roche mère (pétrole)", "Roche dans laquelle la matière organique se transforme en pétrole brut."),
                    DefinitionItem("def_rres", "Roche réservoir", "Roche poreuse et perméable qui stocke le pétrole et le gaz naturel."),
                    DefinitionItem("def_rcouv", "Roche couverture", "Roche imperméable située au-dessus du gisement qui empêche la fuite des hydrocarbures."),
                    DefinitionItem("def_lat", "Latérisation", "Processus par lequel les sols se transforment en latérite sous un climat tropical chaud et humide."),
                    DefinitionItem("def_minerai", "Minerai", "Roche dont on peut extraire avantageusement un ou plusieurs métaux.")
                ),
                flashcards = listOf(
                    Flashcard("fc_rx1", "Quel gaz se dégage quand on verse HCl sur le calcaire ?", "Du gaz carbonique (CO₂), qui trouble l'eau de chaux et éteint une flamme."),
                    Flashcard("fc_rx2", "Quel est l'ordre des couches de haut en bas dans un piège à pétrole ?", "Gaz naturel (en haut), Pétrole brut (au milieu), Eau (en bas)."),
                    Flashcard("fc_rx3", "Quelle propriété explique la couleur rouge de la latérite ?", "La présence d'oxydes de fer (Fe₂O₃)."),
                    Flashcard("fc_rx4", "Quel est le principal minerai d'aluminium ?", "La bauxite (traitée pour extraire l'alumine Al₂O₃).")
                ),
                situations = listOf(
                    IntegrationSituation(
                        id = "si_2",
                        title = "Situation d'intégration 2 : Les canaris de Nopoko",
                        context = "Nopoko, vendeuse de dolo au village, veut fabriquer elle-même ses canaris. Elle demande à son fils Raogo (4ème) quelle roche choisir.",
                        tasks = listOf(
                            "1a. Nomme la roche que la mère de Raogo doit utiliser (0,5 pt).",
                            "1b. Cite trois propriétés physiques de cette roche (1,5 pt).",
                            "2. Donne l'utilité de cette roche dans la vie courante (1 pt)."
                        ),
                        totalPoints = 3f,
                        modelAnswer = "1a. La roche à utiliser est l'argile.\n1b. Trois propriétés physiques : elle est tendre (rayable à l'ongle), imperméable et plastique (facile à modeler lorsqu'elle est humide).\n2. L'argile est utilisée dans la poterie (fabrication de canaris, récipients, briques).",
                        rubric = listOf(
                            RubricCriterion("C1", "Pertinence", 1.5f, "Roche correcte (0,5) + 3 propriétés (0,5) + utilité (0,5)."),
                            RubricCriterion("C2", "Outils SVT", 0.75f, "Mots-clés : argile, tendre, imperméable, plastique, poterie."),
                            RubricCriterion("C3", "Cohérence", 0.75f, "Phrases correctes et réponse organisée (0,5 + 0,25).")
                        )
                    )
                )
            )
        )
    )
}
