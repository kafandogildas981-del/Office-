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
import com.example.ui.theme.SubjectMaths

object MathsData {

    val subject = Subject(
        id = "maths",
        name = "Mathématiques",
        shortName = "Maths",
        description = "Cours complets : Activités Numériques et Géométriques — 4ème BF (APC)",
        source = SubjectSource.PROGRAMME_BF,
        sourceNote = "Cours recherchés et alignés sur le programme officiel de Mathématiques 4ème au Burkina Faso (APC).",
        accentColor = SubjectMaths,
        iconKey = "calculate",
        themes = listOf(
            ThemeUnit(
                id = "math_an",
                title = "Module 1 : Activités Numériques (AN)",
                chapters = listOf(
                    Chapter(
                        id = "math_puissances",
                        subjectId = "maths",
                        themeId = "math_an",
                        numberLabel = "Ch. 1",
                        title = "Puissances de 10 et notation scientifique",
                        subtitle = "Nombres décimaux, règles de calcul, ordre de grandeur",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("m_p1", "Appliquer 10ⁿ × 10ᵐ = 10ⁿ⁺ᵐ et 10ⁿ / 10ᵐ = 10ⁿ⁻ᵐ"),
                            StudyPoint("m_p2", "Calculer (10ⁿ)ᵐ = 10ⁿˣᵐ et 10⁻ⁿ = 1/10ⁿ"),
                            StudyPoint("m_p3", "Écrire un nombre en notation scientifique a × 10ᵖ (1 ≤ |a| < 10)"),
                            StudyPoint("m_p4", "Comparer et encadrer deux nombres en notation scientifique")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "1. Règles sur les puissances de 10",
                                bullets = listOf(
                                    "10ⁿ = 1 suivi de n zéros (ex : 10⁴ = 10 000).",
                                    "10⁻ⁿ = 1 / 10ⁿ = 0,0...1 (n zéros au total, ex : 10⁻³ = 0,001).",
                                    "10⁰ = 1 et 10¹ = 10.",
                                    "Produit : 10ⁿ × 10ᵐ = 10ⁿ⁺ᵐ.",
                                    "Quotient : 10ⁿ / 10ᵐ = 10ⁿ⁻ᵐ.",
                                    "Puissance de puissance : (10ⁿ)ᵐ = 10ⁿˣᵐ."
                                )
                            ),
                            SummarySection(
                                title = "2. Notation scientifique",
                                bullets = listOf(
                                    "Forme unique : a × 10ᵖ où p ∈ ℤ et 1 ≤ a < 10 (ou −10 < a ≤ −1).",
                                    "Grand nombre → exposant positif : 45 000 = 4,5 × 10⁴.",
                                    "Petit nombre (< 1) → exposant négatif : 0,0032 = 3,2 × 10⁻³."
                                ),
                                highlightNote = "Piège classique : 45 × 10³ et 0,45 × 10⁵ ne sont PAS des notations scientifiques car 45 ≥ 10 et 0,45 < 1."
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dm1", "Notation scientifique", "Écriture d'un nombre sous la forme a × 10ᵖ avec 1 ≤ |a| < 10 et p entier relatif."),
                            DefinitionItem("dm2", "Exposant négatif", "10⁻ⁿ désigne l'inverse de 10ⁿ, soit 1 / 10ⁿ."),
                            DefinitionItem("dm3", "Ordre de grandeur", "Puissance de 10 la plus proche d'un nombre donné.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcm1", "Écris 0,00072 en notation scientifique.", "7,2 × 10⁻⁴"),
                            Flashcard("fcm2", "Que vaut (10³)⁻² ?", "10⁻⁶ = 0,000001"),
                            Flashcard("fcm3", "Que vaut 10⁵ / 10⁻² ?", "10⁵⁻⁽⁻²⁾ = 10⁷ (attention au double signe moins !)")
                        ),
                        questions = listOf(
                            Question(
                                id = "mq1", subjectId = "maths", chapterId = "math_puissances",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "0,45 × 10⁵ et 45 × 10³ ont la même valeur mais ne respectent pas 1 ≤ a < 10.",
                                prompt = "Quelle est la notation scientifique exacte de 45 000 ?",
                                options = listOf("45 × 10³", "4,5 × 10⁴", "0,45 × 10⁵", "4,5 × 10⁻⁴"),
                                correctIndex = 1, points = 2f,
                                explanation = "On décale la virgule de 4 rangs vers la gauche : 4,5 × 10⁴ (et 1 ≤ 4,5 < 10)."
                            ),
                            Question(
                                id = "mq2", subjectId = "maths", chapterId = "math_puissances",
                                type = QuestionType.TEXT_INPUT, difficulty = Difficulty.FORT,
                                prompt = "Calcule et donne le résultat sous forme d'une puissance de 10 : (10⁵ × 10⁻²) / 10⁴",
                                keywords = listOf("10^-1", "10⁻¹", "0,1", "0.1"),
                                modelAnswer = "10⁵⁺⁽⁻²⁾ / 10⁴ = 10³ / 10⁴ = 10⁻¹ = 0,1.",
                                points = 2f,
                                explanation = "Numérateur : 5 + (−2) = 3. Puis 3 − 4 = −1 → 10⁻¹."
                            ),
                            Question(
                                id = "mq_p3", subjectId = "maths", chapterId = "math_puissances",
                                type = QuestionType.TRUE_FALSE, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Attention au signe moins dans le quotient ! n − (−m) = n + m.",
                                prompt = "Vrai ou Faux : 10³ / 10⁻² = 10¹.",
                                options = listOf("Vrai", "Faux"),
                                correctIndex = 1, points = 1f,
                                explanation = "Faux ! 3 − (−2) = 3 + 2 = 5, donc 10³ / 10⁻² = 10⁵."
                            )
                        )
                    ),
                    Chapter(
                        id = "math_rationnels",
                        subjectId = "maths",
                        themeId = "math_an",
                        numberLabel = "Ch. 2",
                        title = "Nombres rationnels et fractions",
                        subtitle = "Quotients d'entiers relatifs, égalité, 4 opérations dans ℚ",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("m_r1", "Reconnaître un nombre rationnel a/b (a ∈ ℤ, b ∈ ℤ*)"),
                            StudyPoint("m_r2", "Vérifier l'égalité a/b = c/d par le produit en croix (a·d = b·c)"),
                            StudyPoint("m_r3", "Additionner et soustraire en réduisant au même dénominateur"),
                            StudyPoint("m_r4", "Multiplier et diviser des fractions (multiplier par l'inverse)")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Propriétés dans ℚ (nombres rationnels)",
                                bullets = listOf(
                                    "Un nombre rationnel s'écrit a/b avec a, b entiers relatifs et b ≠ 0.",
                                    "Égalité : a/b = c/d ⇔ a × d = b × c.",
                                    "Addition : a/b + c/d = (a·d + c·b) / (b·d).",
                                    "Multiplication : (a/b) × (c/d) = (a·c) / (b·d).",
                                    "Division : (a/b) ÷ (c/d) = (a/b) × (d/c) (avec c ≠ 0).",
                                    "Toujours simplifier le résultat final pour obtenir une fraction irréductible."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dmr1", "Nombre rationnel (ℚ)", "Nombre pouvant s'écrire sous la forme a/b avec a ∈ ℤ et b ∈ ℤ*."),
                            DefinitionItem("dmr2", "Inverse d'une fraction", "L'inverse de a/b (non nul) est b/a ; leur produit vaut 1."),
                            DefinitionItem("dmr3", "Fraction irréductible", "Fraction qu'on ne peut plus simplifier (numérateur et dénominateur premiers entre eux).")
                        ),
                        flashcards = listOf(
                            Flashcard("fcmr1", "Comment vérifier si 3/4 = 9/12 ?", "Produit en croix : 3 × 12 = 36 et 4 × 9 = 36 → égales !"),
                            Flashcard("fcmr2", "Quel est l'inverse de −2/5 ?", "−5/2 (attention : l'opposé serait +2/5 !)")
                        ),
                        questions = listOf(
                            Question(
                                id = "mq3", subjectId = "maths", chapterId = "math_rationnels",
                                type = QuestionType.MCQ, difficulty = Difficulty.FORT,
                                prompt = "Que vaut 2/3 + 1/6 ?",
                                options = listOf("3/9", "5/6", "3/6", "2/9"),
                                correctIndex = 1, points = 2f,
                                explanation = "2/3 = 4/6, donc 4/6 + 1/6 = 5/6. Ne jamais additionner les dénominateurs !"
                            ),
                            Question(
                                id = "mq_r2", subjectId = "maths", chapterId = "math_rationnels",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Ne pas confondre opposé (−x) et inverse (1/x).",
                                prompt = "Quel est l'INVERSE de −3/7 ?",
                                options = listOf("3/7", "−7/3", "7/3", "−3/−7"),
                                correctIndex = 1, points = 2f,
                                explanation = "L'inverse conserve le signe et permute numérateur/dénominateur : (−3/7) × (−7/3) = +1."
                            )
                        )
                    ),
                    Chapter(
                        id = "math_litteral",
                        subjectId = "maths",
                        themeId = "math_an",
                        numberLabel = "Ch. 3",
                        title = "Calcul littéral et identités remarquables",
                        subtitle = "Développement, factorisation et réduction d'expressions",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("m_l1", "Maîtriser les 3 identités remarquables"),
                            StudyPoint("m_l2", "Développer k(a + b) et (a + b)(c + d)"),
                            StudyPoint("m_l3", "Factoriser par facteur commun ou identité remarquable")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Les 3 identités remarquables",
                                bullets = listOf(
                                    "(a + b)² = a² + 2ab + b²",
                                    "(a − b)² = a² − 2ab + b²",
                                    "(a − b)(a + b) = a² − b²",
                                    "Développer : transformer un produit en somme/différence.",
                                    "Factoriser : transformer une somme/différence en produit."
                                ),
                                highlightNote = "Attention : (a + b)² ≠ a² + b² ! Il y a toujours le double produit 2ab."
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dml1", "Développer", "Transformer un produit en une somme ou une différence."),
                            DefinitionItem("dml2", "Factoriser", "Transformer une somme ou une différence en un produit de facteurs.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcml1", "Développe (x + 3)².", "x² + 6x + 9"),
                            Flashcard("fcml2", "Factorise x² − 25.", "(x − 5)(x + 5)")
                        ),
                        questions = listOf(
                            Question(
                                id = "mq4", subjectId = "maths", chapterId = "math_litteral",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Erreur très fréquente : oublier le double produit 2ab !",
                                prompt = "Quel est le développement exact de (x − 5)² ?",
                                options = listOf("x² − 25", "x² + 25", "x² − 10x + 25", "x² − 5x + 25"),
                                correctIndex = 2, points = 2f,
                                explanation = "(x − 5)² = x² − 2×x×5 + 5² = x² − 10x + 25."
                            ),
                            Question(
                                id = "mq_l2", subjectId = "maths", chapterId = "math_litteral",
                                type = QuestionType.MCQ, difficulty = Difficulty.FORT,
                                prompt = "Quelle est la forme factorisée de 9x² − 16 ?",
                                options = listOf("(9x − 4)(x + 4)", "(3x − 4)(3x + 4)", "(3x − 4)²", "(3x + 4)²"),
                                correctIndex = 1, points = 2f,
                                explanation = "9x² = (3x)² et 16 = 4² → a² − b² = (3x − 4)(3x + 4)."
                            )
                        )
                    ),
                    Chapter(
                        id = "math_equations",
                        subjectId = "maths",
                        themeId = "math_an",
                        numberLabel = "Ch. 4",
                        title = "Équations du 1er degré et produits-nuls",
                        subtitle = "Résoudre ax + b = c, (ax + b)(cx + d) = 0 et problèmes concrets",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("m_e1", "Résoudre ax + b = 0 → x = −b/a"),
                            StudyPoint("m_e2", "Appliquer la règle du produit-nul : A·B = 0 ⇔ A = 0 ou B = 0"),
                            StudyPoint("m_e3", "Mettre en équation un problème concret (choix de l'inconnue, vérification)")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Méthodes de résolution",
                                bullets = listOf(
                                    "1er degré : isoler x (transposer un terme change son signe ; diviser par le coefficient de x).",
                                    "Produit-nul : (ax + b)(cx + d) = 0 ⇔ ax + b = 0 ou cx + d = 0 → deux solutions !",
                                    "Problème concret : 1) Choisir l'inconnue x, 2) Écrire l'équation, 3) Résoudre, 4) Vérifier et conclure par une phrase."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dme1", "Équation", "Égalité comportant une ou plusieurs lettres appelées inconnues."),
                            DefinitionItem("dme2", "Solution", "Valeur de l'inconnue qui rend l'égalité vraie.")
                        ),
                        flashcards = listOf(
                            Flashcard("fcme1", "Quelles sont les solutions de (x − 2)(x + 7) = 0 ?", "x = 2 ou x = −7.")
                        ),
                        questions = listOf(
                            Question(
                                id = "mq5", subjectId = "maths", chapterId = "math_equations",
                                type = QuestionType.TEXT_INPUT, difficulty = Difficulty.FACILE,
                                prompt = "Résous l'équation : 3x − 7 = 8",
                                keywords = listOf("5"),
                                modelAnswer = "3x = 8 + 7 ⇒ 3x = 15 ⇒ x = 5.",
                                points = 2f,
                                explanation = "On ajoute 7 des deux côtés puis on divise par 3 : x = 5."
                            ),
                            Question(
                                id = "mq_e2", subjectId = "maths", chapterId = "math_equations",
                                type = QuestionType.MCQ, difficulty = Difficulty.FORT,
                                prompt = "Quelles sont les solutions de (2x − 6)(x + 4) = 0 ?",
                                options = listOf("x = 3 uniquement", "x = 3 ou x = −4", "x = −3 ou x = 4", "x = 6 ou x = −4"),
                                correctIndex = 1, points = 2f,
                                explanation = "2x − 6 = 0 ⇒ x = 3 ; x + 4 = 0 ⇒ x = −4."
                            )
                        ),
                        situations = listOf(
                            IntegrationSituation(
                                id = "si_math_1",
                                title = "Problème concret : Partage de mangues",
                                context = "Trois frères se partagent 90 mangues. Le deuxième en reçoit le double du premier, et le troisième 10 de moins que le deuxième.",
                                tasks = listOf(
                                    "1. Choisis l'inconnue x et écris l'équation traduisant la situation (1 pt).",
                                    "2. Résous l'équation et donne la part de chaque frère (2 pts)."
                                ),
                                totalPoints = 3f,
                                modelAnswer = "Soit x la part du 1er.\n2e : 2x ; 3e : 2x − 10.\nÉquation : x + 2x + (2x − 10) = 90 ⇒ 5x − 10 = 90 ⇒ 5x = 100 ⇒ x = 20.\nParts : 1er = 20 mangues, 2e = 40 mangues, 3e = 30 mangues (total = 90).",
                                rubric = listOf(
                                    RubricCriterion("C1", "Mise en équation", 1f, "Choix clair de x + équation exacte."),
                                    RubricCriterion("C2", "Résolution", 1.5f, "x = 20 et calcul des 3 parts."),
                                    RubricCriterion("C3", "Vérification / phrase", 0.5f, "Total vérifié (20+40+30=90) et réponse rédigée.")
                                )
                            )
                        )
                    ),
                    Chapter(
                        id = "math_stats",
                        subjectId = "maths",
                        themeId = "math_an",
                        numberLabel = "Ch. 5",
                        title = "Statistiques : effectifs, fréquences et moyenne",
                        subtitle = "Population, caractère qualitatif/quantitatif, moyenne pondérée",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("m_s1", "Distinguer population, caractère (qualitatif/quantitatif), effectif"),
                            StudyPoint("m_s2", "Calculer une fréquence fᵢ = nᵢ / N (et en %)"),
                            StudyPoint("m_s3", "Calculer la moyenne pondérée x̄ = Σ(nᵢ·xᵢ) / N")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Formules de base en statistiques",
                                bullets = listOf(
                                    "Effectif total N = somme de tous les effectifs partiels.",
                                    "Fréquence : fᵢ = nᵢ / N (en % : (nᵢ / N) × 100). La somme des fréquences vaut toujours 1 (ou 100 %).",
                                    "Moyenne pondérée : x̄ = (n₁x₁ + n₂x₂ + ... + nₖxₖ) / N."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dms1", "Effectif", "Nombre de fois qu'une valeur apparaît dans une série statistique."),
                            DefinitionItem("dms2", "Fréquence", "Quotient de l'effectif d'une valeur par l'effectif total (compris entre 0 et 1).")
                        ),
                        flashcards = listOf(
                            Flashcard("fcms1", "Dans une classe de 40 élèves, 10 ont 15/20. Quelle est la fréquence en % ?", "(10 / 40) × 100 = 25 %.")
                        ),
                        questions = listOf(
                            Question(
                                id = "mq_s1", subjectId = "maths", chapterId = "math_stats",
                                type = QuestionType.MCQ, difficulty = Difficulty.FACILE,
                                prompt = "Dans un relevé de 50 notes, la note 12/20 apparaît 15 fois. Quelle est sa fréquence ?",
                                options = listOf("0,15 (15 %)", "0,30 (30 %)", "0,35 (35 %)", "3,33"),
                                correctIndex = 1, points = 2f,
                                explanation = "f = 15 / 50 = 0,30 = 30 %."
                            )
                        )
                    )
                )
            ),
            ThemeUnit(
                id = "math_ag",
                title = "Module 2 : Activités Géométriques (AG)",
                chapters = listOf(
                    Chapter(
                        id = "math_geom",
                        subjectId = "maths",
                        themeId = "math_ag",
                        numberLabel = "Ch. 6",
                        title = "Droites, Pythagore, Cosinus et Vecteurs",
                        subtitle = "Parallélisme, triangle rectangle, relation de Chasles",
                        fromPdf = false,
                        studyPoints = listOf(
                            StudyPoint("m_g1", "Utiliser les propriétés des droites parallèles et perpendiculaires"),
                            StudyPoint("m_g2", "Appliquer le théorème de Pythagore et sa réciproque"),
                            StudyPoint("m_g3", "Calculer cos(α) = côté adjacent / hypoténuse (0 < cos α < 1)"),
                            StudyPoint("m_g4", "Définir un vecteur (direction, sens, norme) et la relation de Chasles")
                        ),
                        summarySections = listOf(
                            SummarySection(
                                title = "Droites, Pythagore & Cosinus",
                                bullets = listOf(
                                    "Si (d₁) ⊥ (d₃) et (d₂) ⊥ (d₃), alors (d₁) ∥ (d₂).",
                                    "Si (d₁) ∥ (d₂) et (d₃) ⊥ (d₁), alors (d₃) ⊥ (d₂).",
                                    "Pythagore : ABC rectangle en A ⇔ BC² = AB² + AC².",
                                    "Cosinus : cos(ABC) = côté adjacent / hypoténuse = AB / BC (toujours entre 0 et 1)."
                                )
                            ),
                            SummarySection(
                                title = "Vecteurs et Translation",
                                bullets = listOf(
                                    "Un vecteur AB est défini par : sa direction (droite AB), son sens (de A vers B) et sa norme (longueur AB).",
                                    "Égalité : vec(AB) = vec(CD) ⇔ ABDC est un parallélogramme (attention à l'ordre des lettres !).",
                                    "Relation de Chasles : vec(AB) + vec(BC) = vec(AC)."
                                )
                            )
                        ),
                        definitions = listOf(
                            DefinitionItem("dmg1", "Hypoténuse", "Côté le plus long d'un triangle rectangle, opposé à l'angle droit."),
                            DefinitionItem("dmg2", "Relation de Chasles", "Pour tous points A, B, C : vec(AB) + vec(BC) = vec(AC).")
                        ),
                        flashcards = listOf(
                            Flashcard("fcmg1", "Dans ABC rectangle en A, AB = 3 et AC = 4. Calcule BC.", "BC² = 9 + 16 = 25 → BC = 5."),
                            Flashcard("fcmg2", "Que vaut vec(MN) + vec(NP) d'après Chasles ?", "vec(MP).")
                        ),
                        questions = listOf(
                            Question(
                                id = "mq6", subjectId = "maths", chapterId = "math_geom",
                                type = QuestionType.MCQ, difficulty = Difficulty.FORT,
                                prompt = "Si (d1) ⊥ (d3) et (d2) ⊥ (d3), que peut-on affirmer de (d1) et (d2) ?",
                                options = listOf("Elles sont perpendiculaires", "Elles sont parallèles", "Elles sont sécantes", "Rien"),
                                correctIndex = 1, points = 2f,
                                explanation = "Deux droites perpendiculaires à une même troisième droite sont parallèles entre elles."
                            ),
                            Question(
                                id = "mq7", subjectId = "maths", chapterId = "math_geom",
                                type = QuestionType.TEXT_INPUT, difficulty = Difficulty.FORT,
                                prompt = "Triangle ABC rectangle en A avec AB = 6 cm et AC = 8 cm. Calcule BC.",
                                keywords = listOf("10"),
                                modelAnswer = "D'après Pythagore : BC² = 6² + 8² = 36 + 64 = 100 ⇒ BC = 10 cm.",
                                points = 2f,
                                explanation = "√100 = 10 cm."
                            ),
                            Question(
                                id = "mq_g3", subjectId = "maths", chapterId = "math_geom",
                                type = QuestionType.MCQ, difficulty = Difficulty.PIEGE, isTrap = true,
                                trapExplanation = "Piège d'ordre des sommets ! vec(AB) = vec(CD) donne ABDC, pas ABCD.",
                                prompt = "Si vec(AB) = vec(CD), quel quadrilatère est un parallélogramme ?",
                                options = listOf("ABCD", "ABDC", "ACBD", "BCAD"),
                                correctIndex = 1, points = 2f,
                                explanation = "On parcourt A → B puis D → C pour fermer le parallélogramme ABDC."
                            ),
                            Question(
                                id = "mq_g4", subjectId = "maths", chapterId = "math_geom",
                                type = QuestionType.MATCHING, difficulty = Difficulty.FORT,
                                prompt = "Associe chaque formule géométrique à son nom :",
                                matchPairs = listOf(
                                    MatchPair("BC² = AB² + AC²", "Théorème de Pythagore"),
                                    MatchPair("Adjacent / Hypoténuse", "Cosinus d'un angle aigu"),
                                    MatchPair("vec(AB) + vec(BC) = vec(AC)", "Relation de Chasles")
                                ),
                                points = 3f,
                                explanation = "Trois formules indispensables de 4ème en géométrie !"
                            )
                        )
                    )
                )
            )
        )
    )
}
