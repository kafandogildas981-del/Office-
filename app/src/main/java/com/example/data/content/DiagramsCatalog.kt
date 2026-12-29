package com.example.data.content

import com.example.data.DiagramDef
import com.example.data.DiagramPin

object DiagramsCatalog {

    val all: List<DiagramDef> = listOf(
        DiagramDef(
            id = "diag_terre",
            title = "Coupe interne du globe terrestre",
            subtitle = "Couches superposées et discontinuités (du centre à la surface)",
            sourcePage = "PDF p.10",
            chapterId = "svt_intro_geo",
            pins = listOf(
                DiagramPin("t1", 1, "Croûte continentale", "Épaisseur 30 à 60 km sous les continents", 0.42f, 0.11f),
                DiagramPin("t2", 2, "Croûte océanique", "Épaisseur 5 à 10 km sous les océans", 0.62f, 0.13f),
                DiagramPin("t3", 3, "Discontinuité de Moho", "Limite entre croûte et manteau supérieur", 0.30f, 0.21f),
                DiagramPin("t4", 4, "Manteau supérieur", "Comprend manteau externe et asthénosphère (jusqu'à 670 km)", 0.50f, 0.29f),
                DiagramPin("t5", 5, "Manteau inférieur", "Solide, s'étend jusqu'à 2900 km de profondeur", 0.50f, 0.44f),
                DiagramPin("t6", 6, "Discontinuité de Gutenberg", "Limite manteau / noyau à 2900 km", 0.31f, 0.54f),
                DiagramPin("t7", 7, "Noyau externe (liquide)", "Couche liquide d'environ 2000 km de rayon", 0.50f, 0.65f),
                DiagramPin("t8", 8, "Discontinuité de Lehmann", "Limite noyau externe / interne à 5100 km", 0.36f, 0.74f),
                DiagramPin("t9", 9, "Noyau interne (graine solide)", "Solide, centre de la Terre jusqu'à 6370 km", 0.50f, 0.86f)
            )
        ),
        DiagramDef(
            id = "diag_cycle_roches",
            title = "Cycle des roches",
            subtitle = "Transformations entre magma, roches ignées, sédimentaires et métamorphiques",
            sourcePage = "PDF p.0",
            chapterId = "svt_roches_endo",
            pins = listOf(
                DiagramPin("cr1", 1, "Roches sédimentaires", "Roches déposées en couches (exogènes)", 0.50f, 0.15f),
                DiagramPin("cr2", 2, "Sédiments", "Débris transportés et accumulés", 0.82f, 0.49f),
                DiagramPin("cr3", 3, "Magma", "Roches en fusion en profondeur", 0.50f, 0.51f),
                DiagramPin("cr4", 4, "Roches métamorphiques", "Roches transformées par chaleur et pression", 0.18f, 0.50f),
                DiagramPin("cr5", 5, "Roches ignées (magmatiques)", "Roches issues du refroidissement du magma", 0.50f, 0.85f)
            )
        ),
        DiagramDef(
            id = "diag_petrole",
            title = "Coupe d'un gisement de pétrole brut",
            subtitle = "Piège anticlinal avec séparation par densité (gaz, pétrole, eau)",
            sourcePage = "PDF p.37",
            chapterId = "svt_roches_exo",
            pins = listOf(
                DiagramPin("p1", 1, "Roche couverture", "Couche imperméable qui bloque la remontée", 0.50f, 0.28f),
                DiagramPin("p2", 2, "Gaz naturel", "Le moins dense, occupe le sommet du piège", 0.50f, 0.42f),
                DiagramPin("p3", 3, "Pétrole brut", "Densité intermédiaire, entre le gaz et l'eau", 0.50f, 0.51f),
                DiagramPin("p4", 4, "Eau", "La plus dense, située sous le pétrole", 0.50f, 0.62f),
                DiagramPin("p5", 5, "Roche réservoir", "Roche poreuse et perméable qui stocke les hydrocarbures", 0.22f, 0.57f),
                DiagramPin("p6", 6, "Roche mère", "Roche d'origine où se forme le pétrole brut", 0.50f, 0.83f)
            )
        ),
        DiagramDef(
            id = "diag_volcan",
            title = "Anatomie d'un volcan",
            subtitle = "Structure interne et externe d'un édifice volcanique (type Situation d'intégration 3)",
            sourcePage = "PDF p.52 & p.59",
            chapterId = "svt_phen_internes",
            pins = listOf(
                DiagramPin("v1", 1, "Nuage de cendres / fumée", "Colonne ardente et gaz rejetés au sommet", 0.54f, 0.14f),
                DiagramPin("v2", 2, "Cratère", "Ouverture sommitale où débouche la cheminée", 0.50f, 0.28f),
                DiagramPin("v3", 3, "Coulées de lave", "Magma dégazé s'écoulant sur les flancs", 0.72f, 0.46f),
                DiagramPin("v4", 4, "Cône d'éjection", "Empilement de projections solides et de lave", 0.30f, 0.46f),
                DiagramPin("v5", 5, "Cheminée principale", "Conduit de transit du magma vers la surface", 0.50f, 0.55f),
                DiagramPin("v6", 6, "Chambre magmatique", "Réservoir profond de magma (10 à 50 km)", 0.50f, 0.84f)
            )
        ),
        DiagramDef(
            id = "diag_cycle_eau",
            title = "Le cycle de l'eau",
            subtitle = "Circulation continue de l'eau entre océan, atmosphère et continents",
            sourcePage = "PDF p.63",
            chapterId = "svt_phen_externes",
            pins = listOf(
                DiagramPin("e1", 1, "Évaporation", "L'eau liquide devient vapeur sous l'effet du soleil", 0.78f, 0.44f),
                DiagramPin("e2", 2, "Condensation", "La vapeur forme des nuages en refroidissant", 0.47f, 0.17f),
                DiagramPin("e3", 3, "Précipitations", "Pluie, neige ou grêle tombant vers le sol", 0.23f, 0.34f),
                DiagramPin("e4", 4, "Ruissellement", "Eau qui s'écoule en surface vers les rivières", 0.42f, 0.58f),
                DiagramPin("e5", 5, "Infiltration", "Pénétration de l'eau de pluie dans le sol", 0.20f, 0.68f),
                DiagramPin("e6", 6, "Nappe souterraine", "Réserve d'eau stockée dans les roches perméables", 0.42f, 0.84f)
            )
        ),
        DiagramDef(
            id = "diag_sol",
            title = "Profil d'un sol évolué (horizons)",
            subtitle = "Succession verticale des couches O, A, B, C et R",
            sourcePage = "PDF p.68",
            chapterId = "svt_sols",
            pins = listOf(
                DiagramPin("s1", 1, "Horizon O (litière / humus)", "Couche supérieure riche en débris végétaux", 0.50f, 0.18f),
                DiagramPin("s2", 2, "Horizon A (terre arable)", "Mélange humus + minéraux, riche en racines", 0.50f, 0.36f),
                DiagramPin("s3", 3, "Horizon B (accumulation)", "Pauvre en humus, riche en fer et minéraux lessivés", 0.50f, 0.55f),
                DiagramPin("s4", 4, "Horizon C (roche altérée)", "Roche-mère fragmentée, sans matière organique", 0.50f, 0.73f),
                DiagramPin("s5", 5, "Horizon R (roche mère)", "Roche sous-jacente saine et non altérée", 0.50f, 0.89f)
            )
        ),
        DiagramDef(
            id = "diag_appareil_femme",
            title = "Appareil reproducteur de la femme",
            subtitle = "Organes génitaux internes (vue de face)",
            sourcePage = "PDF p.0 & p.75",
            chapterId = "svt_bio_caracteres",
            pins = listOf(
                DiagramPin("af1", 1, "Trompe / Oviducte", "Conduit où a lieu la fécondation", 0.71f, 0.24f),
                DiagramPin("af2", 2, "Pavillon de la trompe", "Extrémité dentelée qui capte l'ovule", 0.82f, 0.34f),
                DiagramPin("af3", 3, "Ovaire", "Gonade femelle produisant ovules et hormones", 0.25f, 0.38f),
                DiagramPin("af4", 4, "Utérus", "Organe musculaire en forme de poire (nidation)", 0.50f, 0.36f),
                DiagramPin("af5", 5, "Muqueuse utérine (endomètre)", "Tapisse l'intérieur de l'utérus", 0.50f, 0.47f),
                DiagramPin("af6", 6, "Col de l'utérus", "Partie inférieure étroite de l'utérus", 0.50f, 0.62f),
                DiagramPin("af7", 7, "Vagin", "Organe copulateur reliant utérus et vulve", 0.50f, 0.79f)
            )
        ),
        DiagramDef(
            id = "diag_spermatozoide",
            title = "Schéma annoté du spermatozoïde",
            subtitle = "Gamète mâle mobile composé de trois parties (tête, pièce intermédiaire, flagelle)",
            sourcePage = "PDF p.76",
            chapterId = "svt_bio_fonctionnement",
            pins = listOf(
                DiagramPin("sp1", 1, "Tête (5 µm)", "Partie arrondie renfermant le noyau", 0.21f, 0.34f),
                DiagramPin("sp2", 2, "Noyau", "Contient le matériel génétique du père", 0.20f, 0.50f),
                DiagramPin("sp3", 3, "Membrane cytoplasmique", "Enveloppe externe de la cellule", 0.16f, 0.66f),
                DiagramPin("sp4", 4, "Pièce intermédiaire (2 µm)", "Relie la tête au flagelle", 0.36f, 0.58f),
                DiagramPin("sp5", 5, "Flagelle / queue (40 µm)", "Long filament assurant la mobilité", 0.72f, 0.44f)
            )
        )
    )

    fun byId(id: String): DiagramDef? = all.find { it.id == id }
    fun forChapter(chapterId: String): List<DiagramDef> = all.filter { it.chapterId == chapterId }
}
