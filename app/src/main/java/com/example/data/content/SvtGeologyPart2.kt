package com.example.data.content

import com.example.data.Chapter
import com.example.data.DefinitionItem
import com.example.data.Flashcard
import com.example.data.IntegrationSituation
import com.example.data.RubricCriterion
import com.example.data.StudyPoint
import com.example.data.SummarySection
import com.example.data.ThemeUnit

object SvtGeologyPart2 {

    val rocksPart2Chapters = listOf(
        Chapter(
            id = "svt_roches_meta",
            subjectId = "svt",
            themeId = "svt_th_roches",
            numberLabel = "Ch. 3",
            title = "Les roches métamorphiques : Gneiss et Micaschiste",
            subtitle = "Foliation, schistosité, gradient thermique et transformations",
            fromPdf = true,
            studyPoints = listOf(
                StudyPoint("svt_rm1", "Définir schistosité, foliation, clivabilité et roche cristallophyllienne"),
                StudyPoint("svt_rm2", "Comparer le gneiss (bandes claires/foncées, faible schistosité) et le micaschiste (riche en mica, forte schistosité)"),
                StudyPoint("svt_rm3", "Expliquer les facteurs du métamorphisme (température / gradient 30°C/km, pression)"),
                StudyPoint("svt_rm4", "Distinguer métamorphisme de contact et métamorphisme régional"),
                StudyPoint("svt_rm5", "Connaître les transformations : Granite→Gneiss, Calcaire→Marbre, Argile→Schiste, Basalte→Amphibolite, Sable→Quartzite")
            ),
            summarySections = listOf(
                SummarySection(
                    title = "1. Gneiss et Micaschiste",
                    bullets = listOf(
                        "Ce sont des roches cristallophylliennes (à la fois cristallisées et feuilletées/foliées), dépourvues de fossiles (détruits par chaleur et pression).",
                        "Gneiss : alternance de bandes claires (quartz, feldspath) et foncées (mica noir/amphibole) → structure rubanée/foliée, faible schistosité.",
                        "Micaschiste : teintes grisâtres/argentées brillantes (beaucoup de mica muscovite ou biotite) + quartz → forte schistosité (se fend facilement en fines plaques).",
                        "Clivabilité : aptitude à se fendre en plaques parallèles régulières (plans de clivage)."
                    )
                ),
                SummarySection(
                    title = "2. Facteurs et types de métamorphisme",
                    bullets = listOf(
                        "Gradient thermique moyen : +30 °C par km de profondeur (1000 m).",
                        "Métamorphisme de contact : dû surtout à la CHALEUR autour d'un pluton magmatique → auréole métamorphique.",
                        "Métamorphisme régional (général) : dû à la TEMPÉRATURE + PRESSION (enfouissement tectonique) → schistes → micaschistes → gneiss → granite.",
                        "Correspondances du PDF (p.13) : Granite ⇒ Gneiss | Basalte ⇒ Amphibolite | Calcaire ⇒ Marbre | Argile ⇒ Ardoise/Schiste | Sable ⇒ Quartzite | Marne ⇒ Calcschiste."
                    )
                ),
                SummarySection(
                    title = "3. Utilités d'autres roches métamorphiques",
                    bullets = listOf(
                        "Schistes ardoisiers : toitures durables, revêtements, paillis, anciennes ardoises d'école.",
                        "Marbre (calcaire métamorphisé) : escaliers, murs décoratifs, statues et sculptures.",
                        "Graphite (charbon métamorphisé) : mines de crayons, creusets réfractaires, piles atomiques, médecine (intoxications)."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem("def_schist", "Schistosité", "Propriété des roches métamorphiques à se diviser en fines plaques parallèles."),
                DefinitionItem("def_cristallo", "Roche cristallophyllienne", "Roche métamorphique caractérisée par des cristaux bien formés et une structure feuilletée ou foliée."),
                DefinitionItem("def_clivage", "Clivage / Clivabilité", "Aptitude d'un minéral ou d'une roche à se fracturer selon des surfaces planes régulières."),
                DefinitionItem("def_grad", "Gradient thermique", "Taux d'augmentation de la température par kilomètre de profondeur (~30 °C/km)."),
                DefinitionItem("def_aureole", "Auréole métamorphique", "Zone transformée par la chaleur autour d'une intrusion de magma (métamorphisme de contact).")
            ),
            flashcards = listOf(
                Flashcard("fc_rm1", "Quelle roche métamorphique provient du calcaire ?", "Le marbre."),
                Flashcard("fc_rm2", "Quelle est la valeur du gradient thermique citée dans le cours ?", "30 °C par kilomètre de profondeur."),
                Flashcard("fc_rm3", "Quelle différence entre métamorphisme de contact et régional ?", "Contact = chaleur (magma) ; Régional = chaleur + pression (tectonique).")
            )
        ),
        Chapter(
            id = "svt_mines_bf",
            subjectId = "svt",
            themeId = "svt_th_roches",
            numberLabel = "Ch. 4",
            title = "Ressources minières et carrières du Burkina Faso",
            subtitle = "Mines d'or, zinc, manganèse, phosphate, calcaire et carrières",
            fromPdf = true,
            studyPoints = listOf(
                StudyPoint("svt_mb1", "Définir minerai, gisement et carrière"),
                StudyPoint("svt_mb2", "Localiser les principales mines d'or du Burkina Faso"),
                StudyPoint("svt_mb3", "Citer les gisements de phosphate, manganèse, zinc, argent et calcaire"),
                StudyPoint("svt_mb4", "Citer les carrières latéritiques et granitiques du Burkina Faso")
            ),
            summarySections = listOf(
                SummarySection(
                    title = "1. Principales mines du Burkina Faso",
                    bullets = listOf(
                        "Mines d'or : Essakane (Oudalan), Inata (Soum), Taparko (Namentenga), Bissa/Sabcé (Bam), Boungou (Est), Youga (Boulgou), Mana (Tuy).",
                        "Argent : Mana (Tuy), Essakane (Oudalan), Boungou (Est).",
                        "Phosphate : Kodjari (Sahel).",
                        "Manganèse : Tambao (Oudalan).",
                        "Zinc : Perkoa (Centre-Ouest).",
                        "Calcaire : Tin-Hakourao (Sahel) et Gonsé (près de Ouagadougou)."
                    )
                ),
                SummarySection(
                    title = "2. Carrières du Burkina Faso",
                    bullets = listOf(
                        "Carrières latéritiques : Yimdi (près de Ouagadougou / Centre), Ziniaré (~40 km de Ouagadougou), Ouahigouya (Nord), Koudougou (Centre-Ouest), Fada N'Gourma (Est).",
                        "Carrières granitiques : Bobo-Dioulasso (Hauts-Bassins), Ouagadougou (Centre), Koudougou (Centre-Ouest), Banfora (Cascades)."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem("def_gisement", "Gisement", "Concentration naturelle d'un minéral ou d'une ressource située sous la surface de la Terre."),
                DefinitionItem("def_carriere", "Carrière", "Lieu à ciel ouvert d'où l'on extrait directement des matériaux naturels (pierres, sable, latérite, granite)."),
                DefinitionItem("def_minerai2", "Minerai", "Roche contenant des minéraux utiles en proportion suffisante pour être exploitée industriellement.")
            ),
            flashcards = listOf(
                Flashcard("fc_mb1", "Où se trouve la mine de manganèse du Burkina Faso ?", "À Tambao (province de l'Oudalan)."),
                Flashcard("fc_mb2", "Où se trouve la mine de zinc du Burkina Faso ?", "À Perkoa (région du Centre-Ouest)."),
                Flashcard("fc_mb3", "Cite deux gisements de calcaire du Burkina Faso.", "Tin-Hakourao (Sahel) et Gonsé (près de Ouagadougou)."),
                Flashcard("fc_mb4", "Où se trouve le gisement de phosphate ?", "À Kodjari (région du Sahel).")
            )
        )
    )

    val phenomenaTheme = ThemeUnit(
        id = "svt_th_phen",
        title = "Thème II : Les phénomènes géologiques",
        chapters = listOf(
            Chapter(
                id = "svt_phen_internes",
                subjectId = "svt",
                themeId = "svt_th_phen",
                numberLabel = "Ch. 1",
                title = "Phénomènes internes : Volcanisme et Séismes",
                subtitle = "Anatomie d'un volcan, produits rejetés, ondes P/S/L, échelle de Richter",
                fromPdf = true,
                diagramIds = listOf("diag_volcan"),
                studyPoints = listOf(
                    StudyPoint("svt_pi1", "Décrire les parties d'un volcan et distinguer volcan et volcanisme"),
                    StudyPoint("svt_pi2", "Classer les produits rejetés : gazeux, liquides (fluide/visqueuse), solides"),
                    StudyPoint("svt_pi3", "Expliquer les phénomènes secondaires : sources hydrothermales, geysers, fumerolles"),
                    StudyPoint("svt_pi4", "Définir séisme, foyer (hypocentre), épicentre, sismographe et sismogramme"),
                    StudyPoint("svt_pi5", "Comparer les ondes P, S et L et comprendre l'échelle de Richter (×10 par degré)"),
                    StudyPoint("svt_pi6", "Citer les effets géologiques et socio-économiques des séismes")
                ),
                summarySections = listOf(
                    SummarySection(
                        title = "A. Le volcanisme",
                        bullets = listOf(
                            "Parties d'un volcan : chambre magmatique (10–50 km), cheminée principale (et secondaires), cratère / caldeira, cône d'éjection, coulées de lave, fissures latérales.",
                            "Lave fluide : pauvre en silice (~45%), couleur sombre, longues coulées → basalte.",
                            "Lave visqueuse : riche en silice (~65%), coulées courtes, solidification rapide → rhyolites.",
                            "Produits solides : blocs, bombes volcaniques, scories, lapilli, ponces, cendres.",
                            "Produits gazeux : hydrogène, CO, azote, CO₂, vapeur d'eau, solfatares (soufre).",
                            "Phénomènes secondaires : sources hydrothermales (géothermie, ex : Islande), geysers (jets intermittents d'eau chaude/vapeur), fumerolles (dépôts de soufre)."
                        )
                    ),
                    SummarySection(
                        title = "B. Les séismes (tremblements de terre)",
                        bullets = listOf(
                            "3 phases : signes précurseurs (grondement, animaux inquiets) → paroxysme (secousses violentes de 1 à 2 s) → répliques (moins fortes, espacées).",
                            "Foyer / hypocentre : point en profondeur où naît la rupture. Épicentre : point en surface où l'intensité est maximale.",
                            "Ondes P (primaires) : arrivent en 1er (jusqu'à 14 km/s), compression/longitudinales. Ondes S (secondaires) : cisaillement/transversales, ne traversent PAS les liquides. Ondes L : ondes de surface horizontales (les plus destructrices).",
                            "Échelle de Richter (1 à 9) : +1 degré = énergie/intensité × 10 (ex : M8 est 100× plus fort que M6).",
                            "Conséquences : crevasses, failles, raz de marée/tsunami (vagues jusqu'à 40 m), glissements de terrain ; pertes humaines (Kobe 1995 : 6000 morts ; Japon 2011)."
                        )
                    )
                ),
                definitions = listOf(
                    DefinitionItem("def_volcan", "Volcan", "Ouverture à la surface du sol par où s'épanche un liquide chaud appelé magma provenant des profondeurs."),
                    DefinitionItem("def_volcanisme", "Volcanisme", "Ensemble des phénomènes qui accompagnent une éruption volcanique."),
                    DefinitionItem("def_foyer", "Foyer (hypocentre)", "Point situé en profondeur à l'origine de la rupture des roches et du départ des ondes sismiques."),
                    DefinitionItem("def_epi", "Épicentre", "Point situé à la surface de la Terre, à la verticale du foyer, où l'intensité du séisme est maximale."),
                    DefinitionItem("def_sismog", "Sismographe / Sismogramme", "Le sismographe est l'appareil enregistreur ; le sismogramme est le graphique obtenu."),
                    DefinitionItem("def_mag", "Magnitude", "Grandeur (échelle de Richter de 1 à 9) mesurant l'énergie libérée par un séisme.")
                ),
                flashcards = listOf(
                    Flashcard("fc_pi1", "Quelle différence entre lave fluide et lave visqueuse ?", "Fluide : pauvre en silice (45%), longues coulées (basalte). Visqueuse : riche en silice (65%), coulées courtes (rhyolite)."),
                    Flashcard("fc_pi2", "Quelles ondes sismiques ne se propagent pas dans les liquides ?", "Les ondes S (secondaires / transversales)."),
                    Flashcard("fc_pi3", "Combien de fois un séisme de magnitude 8 est-il plus intense qu'un M6 ?", "100 fois plus intense (10 × 10)."),
                    Flashcard("fc_pi4", "Ne pas confondre sismographe et sismogramme !", "Sismographe = appareil. Sismogramme = enregistrement/tracé.")
                ),
                situations = listOf(
                    IntegrationSituation(
                        id = "si_3",
                        title = "Situation d'intégration 3 : Le volcan Nyiragongo",
                        context = "Le 17 janvier 2002, le volcan Nyiragongo entre en éruption en émettant une colonne ardente de fumée et une fontaine de lave à 1200 °C vers Goma. Marina observe une photo et un schéma numéroté de 1 à 6.",
                        tasks = listOf(
                            "1. Décris le phénomène photographié et nomme-le (1 pt).",
                            "2. Annote le schéma de 1 à 6 : fumée, cratère, coulées de lave, cheminée, cône, chambre magmatique (3 pts).",
                            "3. Définis un volcan (1 pt)."
                        ),
                        totalPoints = 5f,
                        modelAnswer = "1. On aperçoit une ouverture au sommet d'une montagne d'où sort une colonne ardente de fumée rouge (nuées ardentes) : c'est une éruption volcanique.\n2. 1 : Fumée ; 2 : Cratère ; 3 : Coulées de lave ; 4 : Cheminée ; 5 : Cône d'éjection/déjection ; 6 : Chambre magmatique.\n3. Un volcan est une ouverture à la surface du globe par où s'épanche un liquide très chaud appelé magma provenant de l'intérieur de la Terre.",
                        rubric = listOf(
                            RubricCriterion("C1", "Pertinence", 3.0f, "Description (0,5) + 6 légendes (2) + définition (0,5)."),
                            RubricCriterion("C2", "Outils SVT", 2.0f, "Éruption volcanique (0,5) + termes exacts du schéma (1) + magma (0,5).")
                        )
                    )
                )
            ),
            Chapter(
                id = "svt_phen_externes",
                subjectId = "svt",
                themeId = "svt_th_phen",
                numberLabel = "Ch. 2",
                title = "Phénomènes externes : Eau, Température et Vent",
                subtitle = "Érosion hydrique, infiltration, lessivage, cycle de l'eau, dunes",
                fromPdf = true,
                diagramIds = listOf("diag_cycle_eau"),
                studyPoints = listOf(
                    StudyPoint("svt_pe1", "Distinguer eaux sauvages, courantes, torrents, rivières, fleuves, pluies et eaux marines"),
                    StudyPoint("svt_pe2", "Expliquer érosion hydrique, infiltration, ruissellement et lessivage"),
                    StudyPoint("svt_pe3", "Maîtriser les 5 étapes du cycle de l'eau"),
                    StudyPoint("svt_pe4", "Expliquer les actions directe (dilatation/contraction) et indirecte (gel/dégel) de la température"),
                    StudyPoint("svt_pe5", "Expliquer les 3 rôles du vent : érosion, transport, accumulation (dunes continentales/littorales)")
                ),
                summarySections = listOf(
                    SummarySection(
                        title = "1. Action des eaux et cycle de l'eau",
                        bullets = listOf(
                            "Rivière : se jette dans un fleuve ou un lac. Fleuve : se jette dans une mer ou un océan. Torrent : forte pente, débit rapide et irrégulier.",
                            "Infiltration : l'eau pénètre dans un sol perméable (sableux) pour alimenter les nappes phréatiques (aquifère). Sol argileux ou saturé → ruissellement.",
                            "Lessivage : entraînement des nutriments ou polluants dissous vers les couches profondes.",
                            "Cheminées de fées : dues à l'érosion différentielle (roche dure protégeant la roche tendre en dessous).",
                            "Cycle de l'eau : Évaporation → Condensation → Précipitations → Infiltration & Ruissellement → Retour vers océans/évaporation."
                        )
                    ),
                    SummarySection(
                        title = "2. Actions de la température et du vent",
                        bullets = listOf(
                            "Température directe : dilatation (chaud) et contraction (froid) répétées → fissuration des roches.",
                            "Température indirecte : cycles gel/dégel de l'eau dans les fissures → éclatement de la roche.",
                            "Vent : érosion éolienne (grains de sable qui « poncent » les roches), transport (suspension pour les fines, sauts pour les lourdes), accumulation (dunes continentales dans les déserts, dunes littorales sur les côtes)."
                        )
                    )
                ),
                definitions = listOf(
                    DefinitionItem("def_lessivage", "Lessivage", "Transport vers les couches profondes des substances dissoutes dans le sol par l'eau qui s'infiltre."),
                    DefinitionItem("def_nappe", "Nappe phréatique", "Réserve d'eau souterraine contenue dans les pores du sol ou les fissures des roches perméables (aquifère)."),
                    DefinitionItem("def_fleuve", "Fleuve", "Cours d'eau qui se jette dans une mer ou un océan (contrairement à la rivière)."),
                    DefinitionItem("def_dune", "Dune", "Accumulation de sable façonnée par le vent (continentale ou littorale).")
                ),
                flashcards = listOf(
                    Flashcard("fc_pe1", "Quelle différence entre une rivière et un fleuve ?", "Un fleuve se jette dans la mer/l'océan ; une rivière se jette dans un fleuve ou un lac."),
                    Flashcard("fc_pe2", "Quel sol favorise le mieux l'infiltration de l'eau ?", "Un sol sableux (perméable), contrairement à un sol argileux."),
                    Flashcard("fc_pe3", "Quelle est la cause des cheminées de fées ?", "L'érosion différentielle (roche dure protégeant une couche tendre en dessous).")
                )
            )
        )
    )

    val soilsTheme = ThemeUnit(
        id = "svt_th_sols",
        title = "Thème III : Les sols",
        chapters = listOf(
            Chapter(
                id = "svt_sols",
                subjectId = "svt",
                themeId = "svt_th_sols",
                numberLabel = "Ch. 1",
                title = "Composition, formation et sols du Burkina Faso",
                subtitle = "Test de sédimentation, horizons O/A/B/C/R, 7 types de sols BF",
                fromPdf = true,
                diagramIds = listOf("diag_sol"),
                studyPoints = listOf(
                    StudyPoint("svt_s1", "Citer les fractions minérales (sable, limon, argile) et organique (humus)"),
                    StudyPoint("svt_s2", "Donner l'ordre de dépôt lors du test de sédimentation (bas en haut)"),
                    StudyPoint("svt_s3", "Décrire les 5 horizons d'un sol évolué : O, A, B, C, R"),
                    StudyPoint("svt_s4", "Expliquer la formation d'un sol tropical (facteurs climatiques & biologiques, lichens)"),
                    StudyPoint("svt_s5", "Reconnaître les 7 types de sols du Burkina Faso, leur zone et leur usage agricole")
                ),
                summarySections = listOf(
                    SummarySection(
                        title = "1. Composition et test de sédimentation",
                        bullets = listOf(
                            "Fraction minérale : sable (grosses particules, retient mal l'eau), limon (moyennes), argile (très fines, retient beaucoup d'eau mais compacte).",
                            "Fraction organique : humus (décomposition des feuilles, racines, organismes vivants).",
                            "Test de sédimentation (de BAS en HAUT après repos) : 1. Sable (plus lourd) → 2. Limon → 3. Argile → 4. Matières organiques en surface."
                        )
                    ),
                    SummarySection(
                        title = "2. Horizons du sol et formation",
                        bullets = listOf(
                            "Horizon O (litière/organique) : débris végétaux et humus, couleur noire.",
                            "Horizon A (terre arable) : mélange humus + minéraux, racines et échanges nutritifs.",
                            "Horizon B (illuvial/accumulation) : pauvre en humus, riche en oxydes de fer et minéraux lessivés.",
                            "Horizon C (parent) : roche mère altérée/fragmentée, sans matière organique.",
                            "Horizon R (roche mère) : roche non altérée.",
                            "Colonisation pionnière : lichens (symbiose champignon + algue/cyanobactérie), mousses, bactéries nitrifiantes et champignons libèrent des acides qui altèrent la roche."
                        )
                    ),
                    SummarySection(
                        title = "3. Les 7 types de sols du Burkina Faso",
                        bullets = listOf(
                            "Lithosols (Nord/Est) : peu profonds, sur roche/sable, peu fertiles.",
                            "Vertisols (Centre/Nord) : riches en argile, collants humides/durs secs, propices au mil et au sorgho.",
                            "Bruns tropicaux (Centre/Sud) : limono-argileux, relativement fertiles.",
                            "Sols ferrugineux (Sud, savane) : riches en oxydes de fer (rouges), lessivés.",
                            "Sols ferralitiques (Sud, savane/forêt) : riches en fer et aluminium, rouges/jaunes, lessivage intensif.",
                            "Sols hydromorphes (Sud/Centre, bas-fonds/rivières) : saturés d'eau, idéals pour la riziculture.",
                            "Cuirasses latéritiques (Sud-Ouest) : croûte superficielle dure et compacte, très peu fertile."
                        )
                    )
                ),
                definitions = listOf(
                    DefinitionItem("def_humus", "Humus", "Matière organique issue de la décomposition des feuilles, racines et débris vivants, qui nourrit les plantes."),
                    DefinitionItem("def_horizon", "Horizon du sol", "Couche horizontale distincte d'un profil de sol ayant ses propres caractéristiques."),
                    DefinitionItem("def_lichen", "Lichen", "Association symbiotique entre un champignon et une algue (ou cyanobactérie), pionnière sur la roche nue."),
                    DefinitionItem("def_vertisol", "Vertisol", "Sol argileux gonflant/collant à l'humidité et très dur à sec, cultivé en mil et sorgho au BF.")
                ),
                flashcards = listOf(
                    Flashcard("fc_s1", "Dans quel ordre (bas → haut) se déposent sable, limon et argile ?", "1. Sable (en bas), 2. Limon (milieu), 3. Argile (au-dessus)."),
                    Flashcard("fc_s2", "Quel type de sol du Burkina Faso est idéal pour le riz ?", "Les sols hydromorphes (saturés d'eau le long des rivières et marécages)."),
                    Flashcard("fc_s3", "Quel horizon contient l'essentiel des racines et la terre arable ?", "L'horizon A.")
                )
            )
        )
    )
}
