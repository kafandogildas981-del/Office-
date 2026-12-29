package com.example.data.content

import com.example.data.Chapter
import com.example.data.DefinitionItem
import com.example.data.Flashcard
import com.example.data.StudyPoint
import com.example.data.SummarySection
import com.example.data.ThemeUnit

object SvtBiologyData {

    val reproductionTheme = ThemeUnit(
        id = "svt_th_bio_repro",
        title = "Biologie : Organes et fonction de reproduction",
        chapters = listOf(
            Chapter(
                id = "svt_bio_caracteres",
                subjectId = "svt",
                themeId = "svt_th_bio_repro",
                numberLabel = "Bio Ch. 1",
                title = "Les caractères sexuels de l'homme et de la femme",
                subtitle = "Puberté, caractères primaires et secondaires, appareils génitaux",
                fromPdf = true,
                diagramIds = listOf("diag_appareil_femme"),
                studyPoints = listOf(
                    StudyPoint("svt_bc1", "Distinguer caractères sexuels primaires (dès la naissance) et secondaires (à la puberté)"),
                    StudyPoint("svt_bc2", "Définir la puberté et citer ses âges moyens (fille : 10–11 ans ; garçon : 12–13 ans)"),
                    StudyPoint("svt_bc3", "Décrire l'appareil génital de l'homme (testicules, épididyme, canal déférent, prostate, vésicules séminales, urètre)"),
                    StudyPoint("svt_bc4", "Décrire l'appareil génital de la femme (ovaires, pavillon, oviducte/trompe, utérus, vagin, vulve)")
                ),
                summarySections = listOf(
                    SummarySection(
                        title = "1. Caractères sexuels et puberté",
                        bullets = listOf(
                            "Caractères sexuels primaires : les organes génitaux, qui distinguent garçon et fille dès la naissance.",
                            "Caractères sexuels secondaires : apparaissent à la puberté. Homme : corps musclé, épaules larges, bassin étroit, pilosité, voix grave, premières éjaculations. Femme : seins développés, bassin élargi, voix aiguë, pilosité pubienne/axillaire, premières règles.",
                            "Puberté : passage de l'enfance à l'adolescence. Début moyen : 10–11 ans chez la fille (fin 15–16 ans) ; 12–13 ans chez le garçon (fin 17–18 ans)."
                        )
                    ),
                    SummarySection(
                        title = "2. Appareil génital de l'homme",
                        bullets = listOf(
                            "Gonades : 2 testicules logés dans les bourses (scrotum), en position extra-abdominale.",
                            "Voies génitales : épididyme → canal déférent / spermiducte (50–60 cm) → urètre (uro-spermiducte, commun à l'urine et au sperme).",
                            "Glandes annexes : 2 vésicules séminales + 1 prostate (sécrètent les liquides nourriciers du sperme).",
                            "Organe d'accouplement : pénis/verge (corps caverneux, corps spongieux, gland recouvert du prépuce)."
                        )
                    ),
                    SummarySection(
                        title = "3. Appareil génital de la femme",
                        bullets = listOf(
                            "Gonades : 2 ovaires en forme d'amande (2–4 cm), logés dans la cavité abdominale.",
                            "Voies génitales : pavillon dentelé + oviducte = trompe → utérus (paroi musculaire / myomètre, muqueuse interne / endomètre) → col de l'utérus.",
                            "Organe copulateur : vagin (relié à la vulve : petites/grandes lèvres, clitoris, hymen).",
                            "Différence clé : chez la femme, voies urinaires et génitales sont SÉPARÉES ; chez l'homme, elles sont CONFONDUES dans l'urètre."
                        )
                    )
                ),
                definitions = listOf(
                    DefinitionItem("def_puberte", "Puberté", "Période de passage de l'enfance à l'adolescence marquée par l'apparition des caractères sexuels secondaires."),
                    DefinitionItem("def_gonade", "Gonade", "Glande sexuelle productrice de gamètes et d'hormones (testicule chez l'homme, ovaire chez la femme)."),
                    DefinitionItem("def_uretre", "Urètre (uro-spermiducte)", "Canal conduisant à la fois l'urine et le sperme chez l'homme."),
                    DefinitionItem("def_trompe", "Trompe", "Ensemble formé par le pavillon au bord dentelé et l'oviducte.")
                ),
                flashcards = listOf(
                    Flashcard("fc_bc1", "Où sont confondues voies urinaires et génitales ?", "Chez l'homme, au niveau de l'urètre (uro-spermiducte)."),
                    Flashcard("fc_bc2", "Quel est l'âge moyen de début de la puberté chez la fille ?", "Vers 10 ou 11 ans (fin vers 15–16 ans)."),
                    Flashcard("fc_bc3", "Comment s'appelle le tissu musculaire interne de l'utérus ?", "Le myomètre (paroi musculaire) ; sa muqueuse interne est l'endomètre.")
                )
            ),
            Chapter(
                id = "svt_bio_fonctionnement",
                subjectId = "svt",
                themeId = "svt_th_bio_repro",
                numberLabel = "Bio Ch. 2",
                title = "Fonctionnement, maternité et contraception",
                subtitle = "Gamètes, cycle menstruel, fécondation, grossesse, allaitement",
                fromPdf = true,
                diagramIds = listOf("diag_spermatozoide"),
                studyPoints = listOf(
                    StudyPoint("svt_bf1", "Comparer spermatozoïde (mobile, petit) et ovule (immobile, 20 000× plus gros)"),
                    StudyPoint("svt_bf2", "Connaître les rôles hormonaux : testostérone, œstrogènes, progestérone, stimulines"),
                    StudyPoint("svt_bf3", "Calculer la date d'ovulation et la période de fécondité (phase post-ovulatoire constante = 14 jours !)"),
                    StudyPoint("svt_bf4", "Décrire les 3 phases de la fécondation et distinguer vrais/faux jumeaux"),
                    StudyPoint("svt_bf5", "Expliquer nidation (6e–7e jour), embryon (2 mois), fœtus (7 mois), placenta, amnios"),
                    StudyPoint("svt_bf6", "Citer les 3 phases de l'accouchement, les types d'allaitement et le colostrum"),
                    StudyPoint("svt_bf7", "Définir contraception et comparer pilule vs préservatifs (protection IST)")
                ),
                summarySections = listOf(
                    SummarySection(
                        title = "1. Gamètes et hormones",
                        bullets = listOf(
                            "Testicules : produisent les spermatozoïdes en continu dès la puberté (tubes séminifères → maturation dans épididyme) + testostérone. Sperme = 3 à 6 cm³, 65 à 180 millions/ml.",
                            "Spermatozoïde : tête (5 µm, noyau), pièce intermédiaire (2 µm), flagelle (40 µm). Durée de vie dans les voies génitales : ~72 h.",
                            "Ovaires : stock prédéfini dès la naissance (~2 M → 300 000 à 7 ans → ~400 ovulations entre puberté et ménopause à 45–50 ans). Ovule sphérique immobile, volume 20 000× celui du spermatozoïde, fécondable ~24–36 h.",
                            "Hormones femelles : œstrogènes (caractères secondaires + développement utérus), progestérone (corps jaune, maintient muqueuse), stimulines hypophysaires."
                        )
                    ),
                    SummarySection(
                        title = "2. Cycle menstruel et calcul d'ovulation (ESSENTIEL)",
                        bullets = listOf(
                            "Début du cycle = 1er jour des règles. Cycle type = 28 jours : phase folliculaire (pré-ovulatoire, J1–J14), ovulation (J14), phase lutéinique (post-ovulatoire, J14–J28).",
                            "RÈGLE D'OR : quelle que soit la durée du cycle, la phase post-ovulatoire est CONSTANTE = 14 jours !",
                            "Formule : Jour d'ovulation = Durée du cycle − 14.",
                            "Exemples officiels du cours : 24 j → ovulation J10 (fécondité J7–J11) | 26 j → J12 (J9–J13) | 27 j → J13 (J10–J14) | 29 j → J15 (J12–J16) | 30 j → J16 (J13–J17)."
                        ),
                        highlightNote = "Piège classique de devoir : ne divise JAMAIS la durée du cycle par 2 ! Soustrais toujours 14."
                    ),
                    SummarySection(
                        title = "3. Fécondation, grossesse, accouchement, allaitement",
                        bullets = listOf(
                            "Fécondation : dans le tiers supérieur de la trompe → cellule-œuf (zygote). Vrais jumeaux : 1 œuf divisé en 2 (1 placenta, même sexe). Faux jumeaux : 2 ovules fécondés (2 placentas, sexes identiques ou différents).",
                            "Nidation : fixation dans la muqueuse utérine vers le 6e–7e jour. Embryon (2 mois) → Fœtus (dès le 3e mois, 7 mois). Naissance : ~50 cm et ~3,5 kg.",
                            "Annexes : amnios (poche des eaux, protège des chocs), placenta (échanges O₂/nutriments/anticorps ↔ CO₂/déchets, sans mélange direct des sangs), cordon ombilical.",
                            "Accouchement (3 phases) : dilatation (~8 h, ~12 h pour le 1er bébé), expulsion (~1 h), délivrance (expulsion du placenta, ~30 min).",
                            "Allaitement : maternel (complet 6 mois, anticorps, bonne température, gratuit), artificiel, mixte. Colostrum = 1re sécrétion jaunâtre très riche en lactose. Sevrage progressif."
                        )
                    ),
                    SummarySection(
                        title = "4. Hygiène et contraception",
                        bullets = listOf(
                            "Contraception : méthodes permettant d'éviter une grossesse lors d'un rapport sexuel.",
                            "Pilule : comprimé hormonal (21 j), bloque l'ovulation/épaissit glaire. Ne protège PAS des IST. Pilule du lendemain : max 1 fois/an.",
                            "Préservatif masculin et féminin : seuls moyens cités qui protègent AUSSI contre les IST (VIH/SIDA, syphilis).",
                            "Autres : abstinence périodique, coït interrompu, spermicides, norplan, stérilet."
                        )
                    )
                ),
                definitions = listOf(
                    DefinitionItem("def_ovulation", "Ovulation", "Libération d'un ovule par un follicule ovarien mûr (14 jours avant la fin du cycle)."),
                    DefinitionItem("def_fecond", "Fécondation", "Fusion d'un spermatozoïde avec un ovule dans le tiers supérieur de la trompe, formant une cellule-œuf (zygote)."),
                    DefinitionItem("def_nidation", "Nidation", "Implantation de l'embryon dans la muqueuse utérine (endomètre) vers le 6e–7e jour après la fécondation."),
                    DefinitionItem("def_placenta", "Placenta", "Organe d'échange entre la mère et le fœtus (gaz, nutriments, déchets, hormones) sans mélange des sangs."),
                    DefinitionItem("def_colostrum", "Colostrum", "Première sécrétion jaunâtre et visqueuse des glandes mammaires après l'accouchement, très riche en lactose."),
                    DefinitionItem("def_contraception", "Contraception", "Ensemble des méthodes empêchant qu'un rapport sexuel entraîne une grossesse.")
                ),
                flashcards = listOf(
                    Flashcard("fc_bf1", "Quand a lieu l'ovulation dans un cycle de 30 jours ?", "Au 16e jour (30 − 14 = 16). Période de fécondité : J13 à J17."),
                    Flashcard("fc_bf2", "Le sang maternel se mélange-t-il au sang du fœtus ?", "NON ! Les échanges se font à travers la paroi des vaisseaux du placenta."),
                    Flashcard("fc_bf3", "Quelle méthode contraceptive protège aussi contre les IST ?", "Les préservatifs (masculin et féminin)."),
                    Flashcard("fc_bf4", "Qu'est-ce que la délivrance lors de l'accouchement ?", "La 3e phase : l'expulsion du placenta (~30 min après la naissance).")
                )
            )
        )
    )
}
