package name.abuchen.portfolio.model.bullion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@SuppressWarnings("nls")
public final class BullionSpecifications
{
    private static final Map<String, List<BullionCoinSpecification>> YEAR_SPECS = new LinkedHashMap<>();
    private static final Map<String, BullionCoinSpecification> GENERAL_SPECS = new LinkedHashMap<>();

    static
    {
        initLunarSpecs();
        initElephantSpecs();
        initPandaSpecs();
        initKookaburraSpecs();
        initKoalaSpecs();
        initQueensBeastsSpecs();
        initTudorBeastsSpecs();
        initRuandaSpecs();
        initBigFiveSpecs();
        initKruegerrandSpecs();
        initMapleLeafSpecs();
        initPhilharmonikerSpecs();
        initEagleSpecs();
        initBuffaloSpecs();
        initBritanniaSpecs();
        initKangarooSpecs();
        initArcheNoahSpecs();
        initLibertadSpecs();
        initCookIslandsSpecs();
        initNiueSpecs();
        initGermaniaSpecs();
        initVreneliSpecs();
        initMarianneSpecs();
        initNapoleonSpecs();
        initGenieSpecs();
        initSovereignSpecs();
        initKaiserreichSpecs();
        initAustrianHistoricalSpecs();
        initBrd5DmSpecs();
        initHindenburgSpecs();
        initBrd10DmSpecs();
        initEuroSilverSpecs();
        initMorganPeaceSpecs();
        initDoubleEagleSpecs();
        initRussianHistoricalSpecs();
        initPlatinumPalladiumSpecs();
    }

    private BullionSpecifications()
    {
    }

    private static void addGeneral(String coinNameKey, String mintage, String info)
    {
        GENERAL_SPECS.put(coinNameKey, new BullionCoinSpecification(null, mintage, info));
    }

    private static void addYearSpec(String coinNameKey, String yearOrMotif, String mintage, String info)
    {
        YEAR_SPECS.computeIfAbsent(coinNameKey, k -> new ArrayList<>())
                        .add(new BullionCoinSpecification(yearOrMotif, mintage, info));
    }

    public static List<String> getAvailableYearsOrMotifs(String coinName)
    {
        if (coinName == null)
            return Collections.emptyList();

        for (Map.Entry<String, List<BullionCoinSpecification>> entry : YEAR_SPECS.entrySet())
        {
            if (coinName.contains(entry.getKey()))
            {
                List<String> list = new ArrayList<>();
                for (BullionCoinSpecification spec : entry.getValue())
                    list.add(spec.getYearOrMotif());
                return list;
            }
        }
        return Collections.emptyList();
    }

    public static BullionCoinSpecification getSpecification(String coinName, String denomination, String yearOrMotif)
    {
        if (coinName == null)
            return null;

        // If a specific year or motif is selected, search year-specific specs
        if (yearOrMotif != null && !yearOrMotif.isBlank())
        {
            for (Map.Entry<String, List<BullionCoinSpecification>> entry : YEAR_SPECS.entrySet())
            {
                if (coinName.contains(entry.getKey()))
                {
                    for (BullionCoinSpecification spec : entry.getValue())
                    {
                        if (yearOrMotif.equals(spec.getYearOrMotif())
                                        || spec.getYearOrMotif().startsWith(yearOrMotif)
                                        || yearOrMotif.startsWith(spec.getYearOrMotif()))
                        {
                            return spec;
                        }
                    }
                }
            }
        }

        // Otherwise return general specification for the coin type
        for (Map.Entry<String, BullionCoinSpecification> entry : GENERAL_SPECS.entrySet())
        {
            if (coinName.contains(entry.getKey()))
                return entry.getValue();
        }

        return null;
    }

    private static void initLunarSpecs()
    {
        addGeneral("Lunar",
            "1 oz Silber max. 300.000 Stk. / 1 oz Gold max. 30.000 Stk. (Perth Mint)",
            "The Perth Mint. Drei Serien (Lunar I 1996–2007, Lunar II 2008–2019, Lunar III 2020–2031) nach dem 12-jährigen chinesischen Tierkreis-Mondkalender.");

        addYearSpec("Lunar", "2026 - Pferd (Lunar III)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Pferdes (Lunar III). Symbol für Dynamik, Energie und Vorwärtsdrang.");
        addYearSpec("Lunar", "2025 - Schlange (Lunar III)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr der Schlange (Lunar III). Symbol für Weisheit, Eleganz und Scharfsinn.");
        addYearSpec("Lunar", "2024 - Drache (Lunar III)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Drachen (Lunar III). Begehrtester Jahrgang des Zyklus, Symbol für Mut und Wohlstand.");
        addYearSpec("Lunar", "2023 - Hase (Lunar III)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Hasen (Lunar III). Symbol für Langlebigkeit, Frieden und Sanftmut.");
        addYearSpec("Lunar", "2022 - Tiger (Lunar III)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Tigers (Lunar III). Symbol für Tapferkeit, Stärke und Durchsetzungskraft.");
        addYearSpec("Lunar", "2021 - Ochse (Lunar III)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Ochsen (Lunar III). Symbol für Ausdauer, Fleiß und Zuverlässigkeit.");
        addYearSpec("Lunar", "2020 - Maus (Lunar III)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr der Maus/Ratte (Lunar III). Beginn des neuen 12-Jahres-Zyklus der Perth Mint.");
        addYearSpec("Lunar", "2019 - Schwein (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Abschluss der Lunar II Serie der Perth Mint.");
        addYearSpec("Lunar", "2018 - Hund (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Hundes (Lunar II).");
        addYearSpec("Lunar", "2017 - Hahn (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Hahns (Lunar II).");
        addYearSpec("Lunar", "2016 - Affe (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Affen (Lunar II).");
        addYearSpec("Lunar", "2015 - Ziege (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr der Ziege (Lunar II).");
        addYearSpec("Lunar", "2014 - Pferd (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Pferdes (Lunar II).");
        addYearSpec("Lunar", "2013 - Schlange (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr der Schlange (Lunar II).");
        addYearSpec("Lunar", "2012 - Drache (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Drachen (Lunar II). Weltweit binnen kürzester Zeit ausverkauft.");
        addYearSpec("Lunar", "2011 - Hase (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Hasen (Lunar II).");
        addYearSpec("Lunar", "2010 - Tiger (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Tigers (Lunar II).");
        addYearSpec("Lunar", "2009 - Ochse (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Jahr des Ochsen (Lunar II).");
        addYearSpec("Lunar", "2008 - Maus (Lunar II)", "1 oz Silber: max. 300.000 / 1 oz Gold: max. 30.000", "Beginn der Lunar II Serie der Perth Mint.");
    }

    private static void initElephantSpecs()
    {
        addGeneral("Elefant",
            "Nachfrageprägung (ca. 150.000–300.000 Stk. jährlich)",
            "African Wildlife Serie, geprägt im Bayerischen Hauptmünzamt für Somalia. Jährlich neues Motiv des afrikanischen Steppenelefanten.");

        for (int y = 2026; y >= 2004; y--)
        {
            addYearSpec("Elefant", y + " - Elefant",
                "Nachfrageprägung (ca. 150.000–300.000 Stk.)",
                "African Wildlife Serie " + y + ". Jährlich wechselndes Steppenelefanten-Motiv. Staatswappen von Somalia.");
        }
    }

    private static void initPandaSpecs()
    {
        addGeneral("Panda",
            "Silber bis 10.000.000 Stk. / Gold bis 1.000.000 Stk. (China Mint)",
            "China Gold Coin Corp. Jährlich neues Riesenpanda-Motiv. Ab 2016 metrische Gewichtsangaben (30g statt 1 oz). Avers zeigt den Himmelstempel in Peking.");

        for (int y = 2026; y >= 2016; y--)
        {
            addYearSpec("Panda", y + " - Panda",
                "Silber 30g: max. 10.000.000 Stk. / Gold: nach Stückelung limitiert",
                "Metrische 30g-Prägung. Jährlich wechselnde Pandabären-Szene. Avers: Himmelstempel Peking.");
        }
        addYearSpec("Panda", "2015 - Panda",
            "Silber 1 oz: 8.000.000 Stk. / Gold 1 oz: 1.000.000 Stk.",
            "Besonderheit: Übergangsjahrgang ohne Feingewichts- und Feingehalt-Prägung (letzter 1 oz Feinunzen-Jahrgang vor der 30g-Umstellung 2016).");
        for (int y = 2014; y >= 1982; y--)
        {
            addYearSpec("Panda", y + " - Panda",
                "Silber 1 oz / Gold 1 oz (Feinunzen-Standard)",
                "Klassische Feinunzen-Prägung (oz) vor der Umstellung 2016 auf das metrische Grammsystem. Avers: Himmelstempel Peking.");
        }
    }

    private static void initKookaburraSpecs()
    {
        addGeneral("Kookaburra",
            "1 oz streng auf max. 500.000 Stk. limitiert (1990–2010: max. 300.000)",
            "The Perth Mint. Älteste Bullion-Silbermünzen-Serie Australiens mit jährlich wechselndem Kookaburra-Motiv (Lachender Hans).");

        for (int y = 2026; y >= 2011; y--)
        {
            String note = (y == 2020) ? "30 Jahre Jubiläumsausgabe mit Sonderprägung." : "Jährlich wechselndes Kookaburra-Motiv der Perth Mint.";
            addYearSpec("Kookaburra", y + " - Kookaburra", "1 oz: max. 500.000 Stk. limitiert", note);
        }
        for (int y = 2010; y >= 2000; y--)
        {
            addYearSpec("Kookaburra", y + " - Kookaburra", "1 oz: max. 300.000 Stk. limitiert", "Historischer Kookaburra-Jahrgang der Perth Mint.");
        }
    }

    private static void initKoalaSpecs()
    {
        addGeneral("Koala",
            "1 oz seit 2016 auf max. 300.000 Stk. limitiert (Perth Mint)",
            "The Perth Mint. Erstausgabe 2007. Jährlich neues Motiv des beliebten Beuteltiers im Eukalyptusbaum.");

        for (int y = 2026; y >= 2016; y--)
        {
            addYearSpec("Koala", y + " - Koala", "1 oz: max. 300.000 Stk. limitiert", "Streng limitierter Koala-Jahrgang der Perth Mint.");
        }
        for (int y = 2015; y >= 2007; y--)
        {
            addYearSpec("Koala", y + " - Koala", "1 oz: Struck to demand (ca. 250.000–450.000)", "Früher Koala-Jahrgang der Perth Mint.");
        }
    }

    private static void initQueensBeastsSpecs()
    {
        addGeneral("Queen's Beasts",
            "Geprägt nach Bedarf (Royal Mint)",
            "The Royal Mint (2016–2021). 10 heraldische Statuen der Krönung von Königin Elisabeth II. in 2 oz und 10 oz Feinsilber sowie Gold.");

        addYearSpec("Queen's Beasts", "2021 - The Completer Coin", "Geprägt nach Bedarf", "Abschlussmünze mit allen 10 Wappentieren vereint.");
        addYearSpec("Queen's Beasts", "2021 - White Greyhound of Richmond", "Geprägt nach Bedarf", "Windhund von Richmond.");
        addYearSpec("Queen's Beasts", "2020 - White Horse of Hanover", "Geprägt nach Bedarf", "Weißes Pferd von Hannover.");
        addYearSpec("Queen's Beasts", "2019 - White Lion of Mortimer", "Geprägt nach Bedarf", "Weißer Löwe von Mortimer.");
        addYearSpec("Queen's Beasts", "2019 - Yale of Beaufort", "Geprägt nach Bedarf", "Fabelwesen Yale von Beaufort.");
        addYearSpec("Queen's Beasts", "2018 - Falcon of the Plantagenets", "Geprägt nach Bedarf", "Falke der Plantagenets.");
        addYearSpec("Queen's Beasts", "2018 - Black Bull of Clarence", "Geprägt nach Bedarf", "Schwarzer Stier von Clarence.");
        addYearSpec("Queen's Beasts", "2017 - Red Dragon of Wales", "Geprägt nach Bedarf", "Roter Drache von Wales.");
        addYearSpec("Queen's Beasts", "2017 - Griffin of Edward III", "Geprägt nach Bedarf", "Greif von Eduard III.");
        addYearSpec("Queen's Beasts", "2016 - Lion of England", "Geprägt nach Bedarf", "Löwe von England. Erstausgabe der Serie.");
    }

    private static void initTudorBeastsSpecs()
    {
        addGeneral("Tudor Beasts",
            "Geprägt nach Bedarf (Royal Mint)",
            "The Royal Mint (2022–2026). Nachfolgeserie mit den 10 königlichen Tudor-Bestien von Heinrich VIII. auf der Moat Bridge des Hampton Court Palace.");

        addYearSpec("Tudor Beasts", "2026 - Greyhound of Richmond", "Geprägt nach Bedarf", "Windhund von Richmond.");
        addYearSpec("Tudor Beasts", "2025 - Queen's Panther", "Geprägt nach Bedarf", "Panther der Königin.");
        addYearSpec("Tudor Beasts", "2024 - Tudor Dragon", "Geprägt nach Bedarf", "Tudor-Drache mit Wappenschild.");
        addYearSpec("Tudor Beasts", "2024 - Seymour Unicorn", "Geprägt nach Bedarf", "Einhorn von Jane Seymour.");
        addYearSpec("Tudor Beasts", "2023 - Bull of Clarence", "Geprägt nach Bedarf", "Stier von Clarence.");
        addYearSpec("Tudor Beasts", "2023 - Yale of Beaufort", "Geprägt nach Bedarf", "Yale von Beaufort.");
        addYearSpec("Tudor Beasts", "2022 - Lion of England", "Geprägt nach Bedarf", "Löwe von England.");
        addYearSpec("Tudor Beasts", "2022 - Seymour Panther", "Geprägt nach Bedarf", "Seymour Panther. Erstausgabe der Tudor Beasts.");
    }

    private static void initRuandaSpecs()
    {
        addGeneral("Ruanda",
            "Limitierte Auflage (oft nur 10.000–30.000 Stk. pro Jahr)",
            "B.H. Mayer / Leipzig für Ruanda. Jährlich neues Wildtier auf der topografischen Karte Afrikas. Sehr begehrte Sammlerserie mit hohem Wertzuwachs.");

        addYearSpec("Ruanda", "2026 - Pavian", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Pavian.");
        addYearSpec("Ruanda", "2025 - Flamingo", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Flamingo.");
        addYearSpec("Ruanda", "2024 - Impala / Gazelle", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Impala.");
        addYearSpec("Ruanda", "2023 - Nilpferd (Hippo)", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Nilpferd.");
        addYearSpec("Ruanda", "2022 - Pelikan", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Pelikan.");
        addYearSpec("Ruanda", "2021 - Okapi", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Waldgiraffe Okapi.");
        addYearSpec("Ruanda", "2020 - Buschbaby", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Buschbaby.");
        addYearSpec("Ruanda", "2019 - Schuhschnabel", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Schuhschnabel.");
        addYearSpec("Ruanda", "2018 - Schuppentier", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Schuppentier (Pangolin).");
        addYearSpec("Ruanda", "2017 - Flusspferd", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Flusspferd.");
        addYearSpec("Ruanda", "2016 - Weißkopfseeadler", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Afrikanischer Seeadler.");
        addYearSpec("Ruanda", "2015 - Meerkatze", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Meerkatze.");
        addYearSpec("Ruanda", "2014 - Büffel", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Kaffernbüffel.");
        addYearSpec("Ruanda", "2013 - Gepard", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Gepard.");
        addYearSpec("Ruanda", "2012 - Nashorn", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Nashorn.");
        addYearSpec("Ruanda", "2011 - Zebra", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Steppenzebra.");
        addYearSpec("Ruanda", "2010 - Löwe", "Geringe Auflage (ca. 15.000–25.000 Stk.)", "African Ounce Löwenfamilie.");
        addYearSpec("Ruanda", "2009 - Elefant", "Geringe Auflage (ca. 10.000–20.000 Stk.)", "African Ounce Elefant.");
        addYearSpec("Ruanda", "2008 - Gorilla", "Sehr geringe Auflage (ca. 10.000 Stk.)", "Erstausgabe der African Ounce Serie. Hoher Sammlerwert.");
    }

    private static void initBigFiveSpecs()
    {
        addGeneral("Big Five",
            "Streng limitiert auf max. 15.000 Stk. (1 oz Silber) / 1.000 Stk. (Gold)",
            "South African Mint. Die fünf Großwildarten Afrikas. Besonderheit: Rückseite zeigt zwei Gesichtshälften, die nebeneinander ein vollständiges Tiergesicht ergeben.");

        addYearSpec("Big Five", "Serie II: Leopard", "Max. 15.000 Stk.", "South African Mint Big Five Serie II.");
        addYearSpec("Big Five", "Serie II: Büffel", "Max. 15.000 Stk.", "South African Mint Big Five Serie II.");
        addYearSpec("Big Five", "Serie II: Nashorn", "Max. 15.000 Stk.", "South African Mint Big Five Serie II.");
        addYearSpec("Big Five", "Serie II: Löwe", "Max. 15.000 Stk.", "South African Mint Big Five Serie II.");
        addYearSpec("Big Five", "Serie II: Elefant", "Max. 15.000 Stk.", "South African Mint Big Five Serie II.");
        addYearSpec("Big Five", "Serie I: Büffel", "Max. 15.000 Stk.", "South African Mint Big Five Serie I.");
        addYearSpec("Big Five", "Serie I: Leopard", "Max. 15.000 Stk.", "South African Mint Big Five Serie I.");
        addYearSpec("Big Five", "Serie I: Nashorn", "Max. 15.000 Stk.", "South African Mint Big Five Serie I.");
        addYearSpec("Big Five", "Serie I: Löwe", "Max. 15.000 Stk.", "South African Mint Big Five Serie I.");
        addYearSpec("Big Five", "Serie I: Elefant", "Max. 15.000 Stk.", "South African Mint Big Five Serie I Erstausgabe.");
    }

    private static void initKruegerrandSpecs()
    {
        addGeneral("Krügerrand",
            "Geprägt nach Bedarf (über 60 Mio. Unzen Gesamtauflage)",
            "Erstausgabe 1967. 22 Karat Crown Gold (916,7/1000) mit Kupferlegierung für hohe Kratzfestigkeit und typisch rötlichen Farbton. Paul Kruger / Springbock.");

        addYearSpec("Krügerrand", "2024", "Geprägt nach Bedarf (Massenprägung)", "Reguläre Bullion-Prägung der South African Mint & Rand Refinery.");
        addYearSpec("Krügerrand", "2023", "Geprägt nach Bedarf (Massenprägung)", "Reguläre Bullion-Prägung.");
        addYearSpec("Krügerrand", "2022", "Geprägt nach Bedarf (Massenprägung)", "Reguläre Bullion-Prägung.");
        addYearSpec("Krügerrand", "2021", "Geprägt nach Bedarf (Massenprägung)", "Reguläre Bullion-Prägung.");
        addYearSpec("Krügerrand", "2020", "Geprägt nach Bedarf (Massenprägung)", "Reguläre Bullion-Prägung.");
        addYearSpec("Krügerrand", "2019", "Geprägt nach Bedarf (Massenprägung)", "Reguläre Bullion-Prägung.");
        addYearSpec("Krügerrand", "2018", "Geprägt nach Bedarf (Massenprägung)", "Reguläre Bullion-Prägung. Erstes volles Jahr des regulären Silber-Krügerrand.");
        addYearSpec("Krügerrand", "2017 (50 Jahre Jubiläum)", "Silber: 1.000.000 Stk. / Gold: Sonderprägung mit Privy Mark", "50 Jahre Krügerrand Jubiläumsausgabe mit '50 Year Anniversary' Privy Mark.");
        addYearSpec("Krügerrand", "1967–1969 (Erstjahrgänge)", "Je ca. 40.000 Stk. (1967: 40.000, 1968: 40.000, 1969: 40.000)", "Historische Erstprägungen der South African Mint. Hoher Sammleraufschlag.");
    }

    private static void initMapleLeafSpecs()
    {
        addGeneral("Maple Leaf",
            "Geprägt nach Bedarf (Massenprägung)",
            "Royal Canadian Mint. 999,9/1000 Feingehalt (Four Nines). Radiale Sicherheitslinien, mikro-lasergraviertes Ahornblatt (Bullion DNA) und Mintshield gegen Milchflecken.");

        addYearSpec("Maple Leaf", "Ab 2024 (King Charles III)", "Geprägt nach Bedarf", "Erstes Maple-Leaf-Porträt von König Charles III. (Gestaltung Steven Rosati). 999,9 Feingehalt mit Bullion DNA.");
        addYearSpec("Maple Leaf", "2023 (Queen Elizabeth II Gedenk-Porträt)", "Geprägt nach Bedarf", "Gedenkausgabe zum Tod von Queen Elizabeth II. mit 4 Perlen und den Lebensdaten '1926–2022'.");
        addYearSpec("Maple Leaf", "2018–2022 (Mintshield & Radiallinien)", "Geprägt nach Bedarf", "Einführung des Mintshield-Oberflächenschutzes gegen Milchflecken bei Silber.");
        addYearSpec("Maple Leaf", "2014–2017 (Einführung DNA-Lasergravur)", "Geprägt nach Bedarf", "Einführung der mikro-lasergravierten Sicherheits-Ahornblätter mit zweistelliger Jahreszahl und radialen Linien.");
        addYearSpec("Maple Leaf", "1988–2013 (Klassisches Design)", "Geprägt nach Bedarf", "Klassisches Glanz-Design von Walter Ott (Ahornblatt) und Arnold Machin bzw. Susanna Blunt (Porträt).");
        addYearSpec("Maple Leaf", "1979–1982 (Erstausgaben 999er)", "Je ca. 1 bis 2 Mio. Stk.", "Historische Erstausgaben der Royal Canadian Mint. Ursprünglich 999/1000, ab November 1982 'Four Nines' (999,9/1000).");
    }

    private static void initPhilharmonikerSpecs()
    {
        addGeneral("Wiener Philharmoniker",
            "Geprägt nach Bedarf (Münze Österreich)",
            "Münze Österreich. Meistverkaufte europäische Anlagemünze. Nennwert in Euro. Reines 999,9/1000 Feingold bzw. 999 Feinsilber. Orgel im Musikverein & Instrumente von Thomas Pesendorfer.");

        addYearSpec("Wiener Philharmoniker", "Ab 2016 (auch in Platin)", "Geprägt nach Bedarf", "Erweiterung der Serie um Platin (100 EUR Nennwert, 999,5 Feingehalt).");
        addYearSpec("Wiener Philharmoniker", "2008–2015 (Einführung Silber)", "Silber 1 oz: Nachfrageprägung (z.B. 2008: 7,8 Mio., 2011: 17,9 Mio.)", "Erste europäische Silber-Anlagemünze mit Euro-Nennwert (1,50 EUR). Orgel im Goldenen Saal des Musikvereins.");
        addYearSpec("Wiener Philharmoniker", "2002–2007 (Euro-Prägung)", "Nachfrageprägung (Euro-Währung)", "Umstellung auf Euro-Nennwerte: 100 EUR (1 oz), 50 EUR (1/2 oz), 25 EUR (1/4 oz), 10 EUR (1/10 oz).");
        addYearSpec("Wiener Philharmoniker", "1989–2001 (Schilling-Prägung)", "Nachfrageprägung (Millionenauflagen)", "Historische Schilling-Nennwerte: 2.000 ATS (1 oz), 500 ATS (1/4 oz), 1.000 ATS (1/2 oz ab 1994), 200 ATS (1/10 oz ab 1991).");
    }

    private static void initEagleSpecs()
    {
        addGeneral("American Eagle",
            "Geprägt nach Bedarf (US Mint)",
            "United States Mint. Offizielle Anlagemünze der USA. Walking Liberty (Silber/999) bzw. Augustus Saint-Gaudens Lady Liberty (Gold/22 Karat mit Silber- & Kupferlegierung). 2021 Wechsel zu Typ 2.");

        addYearSpec("American Eagle", "Ab 2021 (Typ 2 - Neuer Adler Emily Damstra)", "Geprägt nach Bedarf (mehrere Millionen)", "Neues Revers-Design zum 35. Jubiläum: Landender Weißkopfseeadler mit Eichenzweig von Emily Damstra. Sicherheitskerbe im Rand.");
        addYearSpec("American Eagle", "1986–2021 (Typ 1 - Heraldik-Adler John Mercanti)", "Geprägt nach Bedarf (Rekord 2015: über 47 Mio. Unzen Silber)", "Klassischer Heraldik-Adler mit Brustschild, 13 Sternen, Olivenzweig und Pfeilen von John Mercanti. Avers: Walking Liberty von Weinman.");
    }

    private static void initBuffaloSpecs()
    {
        addGeneral("American Buffalo",
            "Geprägt nach Bedarf (ca. 100.000–300.000 Unzen jährlich)",
            "United States Mint. Erste 24-Karat-Goldmünze (999,9/1000) der USA. Design nach James Earle Frasers historischem Indian Head Nickel von 1913. Porträt eines indigenen Häuptlings und amerikanischer Bison 'Black Diamond'.");

        addYearSpec("American Buffalo", "2006–heute", "Geprägt nach Bedarf", "Offizielle 24-Karat Feingoldmünze der US Mint (50 USD Nennwert).");
    }

    private static void initBritanniaSpecs()
    {
        addGeneral("Britannia",
            "Geprägt nach Bedarf (The Royal Mint)",
            "The Royal Mint. Nationalfigur Britannia von Philip Nathan mit Schild, Dreizack und Olivenzweig. Ab 2021 mit vier innovativen optischen Sicherheitsmerkmalen.");

        addYearSpec("Britannia", "Ab 2023 (König Charles III.)", "Geprägt nach Bedarf", "Erstes Britannia-Porträt von König Charles III. (Gestaltung Martin Jennings, ohne Krone nach britischer Tradition).");
        addYearSpec("Britannia", "2023 (Queen Elizabeth II. Gedenkausgabe)", "Geprägt nach Bedarf", "Gedenkausgabe zum Tod von Queen Elizabeth II. mit fünftem Porträt von Jody Clark.");
        addYearSpec("Britannia", "2021–2022 (4 neue Sicherheitsmerkmale)", "Geprägt nach Bedarf", "Vier neue Sicherheitsmerkmale: Latentes Bild (Dreizack/Vorhängeschloss), radiale Oberflächenwellen, Mikroschrift DECUS ET TUTAMEN, Tinkturlinien.");
        addYearSpec("Britannia", "2013–2020 (999,9 Feingold / 999 Feinsilber)", "Geprägt nach Bedarf", "Umstellung auf Feingold 999,9/1000 und Feinsilber 999/1000.");
        addYearSpec("Britannia", "1997–2012 (958er Britannia-Silber)", "Nachfrageprägung", "Silber-Britannia geprägt in 958er Britannia-Silber.");
        addYearSpec("Britannia", "1987–2012 (22 Karat Gold)", "Nachfrageprägung", "Gold-Britannia geprägt in 916,7/1000 (22 Karat) Rotgold/Gelbgold.");
    }

    private static void initKangarooSpecs()
    {
        addGeneral("Kangaroo",
            "Gold 1 oz max. 350.000 Stk. limitiert / Silber nach Bedarf",
            "The Perth Mint. 999,9/1000 Feingehalt. Bis 1989 berühmte Goldnuggets, seit 1990 jährlich wechselndes Känguru-Motiv in freier Wildbahn. Silberausgabe seit 2016 mit Laser-Sicherheitsmerkmal 'A'.");

        for (int y = 2026; y >= 2017; y--)
        {
            addYearSpec("Kangaroo", y + " - Känguru", "Gold 1 oz: max. 350.000 Stk. / Silber: nach Bedarf", "The Perth Mint. Jährlich neues Motiv des Roten Riesenkängurus.");
        }
        addYearSpec("Kangaroo", "2016 - Rotes Riesenkänguru (Erstausgabe Silber)", "Silber: nach Bedarf / Gold 1 oz: max. 350.000", "Erstausgabe des 1 oz Silber-Känguru der Perth Mint.");
        addYearSpec("Kangaroo", "1990–2015 - Jährlich wechselnde Kängurus", "Gold 1 oz: max. 350.000 Stk.", "Klassische Känguru-Serie der Perth Mint.");
        addYearSpec("Kangaroo", "1986–1989 - Australian Nugget (Goldnuggets)", "Nachfrageprägung", "Ursprüngliche 'Australian Nugget' Serie mit berühmten natürlichen Goldklumpen (z.B. Welcome Stranger).");
    }

    private static void initArcheNoahSpecs()
    {
        addGeneral("Arche Noah",
            "Jahresauflagen 250.000 bis 960.000 Stk. (Geiger Edelmetalle)",
            "Zentralbank der Republik Armenien / Geiger Edelmetalle. Motiv von Eduard Kurghinyan: Arche Noah schwimmt auf den Fluten vor dem Berg Ararat, Friedenstaube mit Ölzweig.");

        addYearSpec("Arche Noah", "2024 - Arche Noah", "Laufende Produktion", "Arche Noah vor dem Berg Ararat.");
        addYearSpec("Arche Noah", "2023 - Arche Noah", "Silber 1 oz: 540.000 Stk.", "Arche Noah Armenien.");
        addYearSpec("Arche Noah", "2022 - Arche Noah", "Silber 1 oz: 653.427 Stk.", "Arche Noah Armenien.");
        addYearSpec("Arche Noah", "2021 - Arche Noah", "Silber 1 oz: 897.285 Stk.", "Arche Noah Armenien.");
        addYearSpec("Arche Noah", "2020 - Arche Noah", "Silber 1 oz: 861.000 Stk. / Erstausgabe Gold", "Erstausgabe der armenischen Arche Noah in Feingold.");
        addYearSpec("Arche Noah", "2019 - Arche Noah", "Silber 1 oz: 725.221 Stk.", "Arche Noah Armenien.");
        addYearSpec("Arche Noah", "2018 - Arche Noah", "Silber 1 oz: 334.930 Stk.", "Arche Noah Armenien.");
        addYearSpec("Arche Noah", "2017 - Arche Noah", "Silber 1 oz: 632.840 Stk.", "Arche Noah Armenien.");
        addYearSpec("Arche Noah", "2016 - Arche Noah", "Silber 1 oz: 529.200 Stk.", "Arche Noah Armenien.");
        addYearSpec("Arche Noah", "2015 - Arche Noah", "Silber 1 oz: 960.182 Stk. (Höchstauflage)", "Rekordjahrgang der Serie.");
        addYearSpec("Arche Noah", "2014 - Arche Noah", "Silber 1 oz: 566.681 Stk.", "Arche Noah Armenien.");
        addYearSpec("Arche Noah", "2013 - Arche Noah", "Silber 1 oz: 585.536 Stk.", "Arche Noah Armenien.");
        addYearSpec("Arche Noah", "2012 - Arche Noah", "Silber 1 oz: 457.576 Stk.", "Arche Noah Armenien.");
        addYearSpec("Arche Noah", "2011 - Arche Noah (Erstausgabe)", "Silber 1 oz: 268.325 Stk.", "Erstausgabe der Arche Noah Serie.");
    }

    private static void initLibertadSpecs()
    {
        addGeneral("Libertad",
            "Limitierte Auflagen der Casa de Moneda de México (oft 300.000–1.500.000 Stk.)",
            "Casa de Moneda de México (gegr. 1535). Geflügelte Siegesgöttin Victoria ('El Ángel de la Independencia') vor Vulkanen Popocatépetl und Iztaccíhuatl. Rückseite: Mexikanisches Wappen.");

        addYearSpec("Libertad", "2024 - Libertad", "Limitierte Produktion", "Casa de Moneda de México.");
        addYearSpec("Libertad", "2023 - Libertad", "Silber 1 oz: ca. 500.000 Stk.", "Casa de Moneda de México.");
        addYearSpec("Libertad", "2022 - Libertad", "Silber 1 oz: ca. 450.000 Stk.", "Casa de Moneda de México.");
        addYearSpec("Libertad", "2021 - Libertad", "Silber 1 oz: ca. 450.000 Stk.", "Casa de Moneda de México.");
        addYearSpec("Libertad", "2020 - Libertad (sehr geringe Auflage)", "Silber 1 oz: nur 300.000 Stk. / Gold stark reduziert", "Wegen Pandemie-Schließung der Prägestätte extrem geringe Jahresauflage. Hoher Sammlerwert.");
        addYearSpec("Libertad", "2000–2019 - Libertad (Neues Design)", "Meist 500.000 bis 1.500.000 Stk.", "Neues Design mit Schrägansicht der Victoria und historischer Wappengalerie.");
        addYearSpec("Libertad", "1982–1995 - Libertad (Klassisches Onza-Design)", "Je 1.000.000 bis 2.500.000 Stk.", "Frontalansicht der Siegesgöttin ('Onza').");
    }

    private static void initCookIslandsSpecs()
    {
        addGeneral("Cook Islands",
            "Nachfrageprägung (Perth Mint / Heimerle + Meule)",
            "Offizielle Agenturausgabe mit Nennwert in Cook Islands Dollar (CID). Motiv: Dreimaster HMS Bounty. Hohe Beliebtheit als Münzbarren (steuerbegünstigt geprägt).");

        addYearSpec("Cook Islands", "Münzbarren (Silber / Gold)", "Nachfrageprägung", "Münzbarren mit aufgeprägtem Nennwert, Feingehalt 999,9 und Motiv der HMS Bounty.");
        addYearSpec("Cook Islands", "Standardmünze Bounty", "Nachfrageprägung", "Runde Anlagemünze mit der HMS Bounty.");
    }

    private static void initNiueSpecs()
    {
        addGeneral("Niue: Athener Eule",
            "Unlimitiert nach Bedarf (SilverTowne / New Zealand Mint)",
            "Design nach der antiken griechischen Tetradrachme: Eule der Göttin Athene mit Ölzweig und Mondsichel. Griechische Inschrift 'AOE'. Gestanzter Rand (Stackable).");

        addGeneral("Niue: Schildkröte",
            "Max. 350.000 Stk. (limitiert pro Jahrgang)",
            "New Zealand Mint für Niue. Motiv zeigt die Karettschildkröte (Taku) im Südpazifik.");
    }

    private static void initGermaniaSpecs()
    {
        addGeneral("Germania",
            "Streng limitiert auf max. 25.000 Stück weltweit (1 oz)",
            "Germania Mint. Personifikation der Germania mit Reichsapfel und Schwert. Feingehalt 999,9/1000. Beliebte Sammler-Bullionmünze mit Zertifikat.");

        for (int y = 2024; y >= 2019; y--)
        {
            String note = (y == 2019) ? "Erstausgabe der Germania Mint Serie." : "Streng limitierte Jahresausgabe mit Zertifikat.";
            addYearSpec("Germania", y + " - Germania", "Max. 25.000 Stk. weltweit", note);
        }
    }

    private static void initVreneliSpecs()
    {
        addGeneral("Vreneli",
            "Gesamtauflage: 58,63 Millionen Stück (1897–1949)",
            "Schweizer Nationalmünze von Fritz Landry. Verena vor Alpenkulisse mit Edelweiß. Randschrift DOMINUS PROVIDEBIT ('Der Herr wird vorsorgen') mit 22 Sternen für die Kantone.");

        addYearSpec("Vreneli", "1935 LB (Nachprägung 1945–1947)", "20.008.813 Stk. (Nachprägung)", "'L' steht für Lingot (Barrengold). Offizielle Nachprägung der Schweizer Nationalbank nach dem Zweiten Weltkrieg.");
        addYearSpec("Vreneli", "1947 (Nachprägung)", "9.200.000 Stk. (Nachprägung)", "Offizielle Nachprägung mit Randschrift AD LEGEM ANNI MCMXXXI.");
        addYearSpec("Vreneli", "1949 (Nachprägung)", "10.000.000 Stk. (Nachprägung)", "Letzter Prägejahrgang des 20-Franken-Vreneli.");
        addYearSpec("Vreneli", "1935 (ohne L - Original)", "175.000 Stk. (Original)", "Originalprägung des Jahres 1935 vor der Abwertung des Schweizer Frankens.");
        addYearSpec("Vreneli", "1926 (seltenster regulärer Jahrgang!)", "50.000 Stk. (seltenster regulärer Jahrgang)", "Mit nur 50.000 Exemplaren der seltenste reguläre Jahrgang der Vreneli-Serie! Deutlicher Sammleraufschlag.");
        addYearSpec("Vreneli", "1904 (seltener Jahrgang)", "100.000 Stk. (seltener Jahrgang)", "Geringe Jahresauflage. Gesuchter Jahrgang bei Numismatikern.");
        addYearSpec("Vreneli", "1905 (seltener Jahrgang)", "100.000 Stk. (seltener Jahrgang)", "Geringe Jahresauflage. Gesuchter Jahrgang.");
        addYearSpec("Vreneli", "1906 (seltener Jahrgang)", "100.000 Stk. (seltener Jahrgang)", "Geringe Jahresauflage. Gesuchter Jahrgang.");
        addYearSpec("Vreneli", "1903 (gesuchter Jahrgang)", "200.000 Stk.", "Gesuchter Jahrgang mit reduzierter Auflage.");
        addYearSpec("Vreneli", "1897 (Gondo - seltene Rarität)", "29 Stk. (Gondo-Gold)", "Extrem seltene Sonderprägung aus Gold der Gondo-Mine im Wallis. Auktionspreise über 100.000 CHF!");
        addYearSpec("Vreneli", "1897 (Stirnlocke - Probeprägung)", "12 Stk. (Probeprägung)", "Probeprägung mit Stirnlocke, die damals als zu frivol galt. Nur 12 Exemplare bekannt.");
        addYearSpec("Vreneli", "1897 (Normal - Erstausgabe)", "400.000 Stk. (Erstausgabe)", "Offizielle Erstausgabe des Entwurfs von Fritz Ulysse Landry.");
        addYearSpec("Vreneli", "1898–1934 (Reguläre Jahrgänge)", "Je 100.000 bis 500.000 Stk.", "Reguläre Kurantmünzen-Prägungen der Eidgenössischen Münzstätte Bern.");
        addYearSpec("Vreneli", "10 Franken Vreneli (1911–1922)", "Gesamtauflage: 2,65 Mio. Stk.", "Halbes Vreneli (2,903g Feingold, 900/1000). 1911 (100.000), 1912 (250.000), 1913 (600.000), 1914–1915 (je 200.000), 1916 (130.000), 1922 (1.020.000).");

        addGeneral("Helvetia",
            "Gesamtauflage: 1,75 Millionen Stück (1883–1896)",
            "Libertas-Typ von Karl Schwenzer. Vorgängerin des Vreneli. Brustbild der Helvetia mit Diadem.");
    }

    private static void initMarianneSpecs()
    {
        addGeneral("Marianne",
            "Gesamtauflage: ca. 117 Millionen Stück",
            "Lateinische Münzunion (LMU). Entwurf Jules-Clément Chaplain. Marianne mit phrygischer Mütze und stolzer gallischer Hahn auf der Rückseite.");

        addYearSpec("Marianne", "1907–1914 (Nachprägungen 1951–1960 / Pinay)", "ca. 37 Mio. Stk. (Nachprägung)", "Nachprägungen unter Finanzminister Antoine Pinay. Randschrift: LIBERTE EGALITE FRATERNITE.");
        addYearSpec("Marianne", "1899–1906 (Originalprägungen)", "ca. 43 Mio. Stk. (Original)", "Originalprägungen der Dritten Französischen Republik. Randschrift: DIEU PROTEGE LA FRANCE.");
    }

    private static void initNapoleonSpecs()
    {
        addGeneral("Napoleon III",
            "Gesamtauflage: über 230 Millionen Stück",
            "Kaiserreich Frankreich unter Napoléon III. 900er Gold (5,806g Feingold). Porträt von Jean-Jacques Barre.");

        addYearSpec("Napoleon III", "1861–1870 (Mit Lorbeerkranz)", "ca. 85 Mio. Stk.", "Porträt Napoléon III. mit Lorbeerkranz nach militärischen Erfolgen.");
        addYearSpec("Napoleon III", "1853–1860 (Ohne Lorbeerkranz)", "ca. 146 Mio. Stk.", "Frühes Porträt Napoléon III. ohne Lorbeerkranz (Entwurf Jean-Jacques Barre).");
    }

    private static void initGenieSpecs()
    {
        addGeneral("Génie",
            "Gesamtauflage: ca. 86 Millionen Stück (1871–1898)",
            "Augustin Dupré Entwurf. Geflügelter Genius der Verfassung schreibt das Gesetz auf eine Steintafel, daneben gallischer Hahn und Fasces (Liktorenbündel).");
    }

    private static void initSovereignSpecs()
    {
        addGeneral("Sovereign",
            "Über 1 Milliarde Stück weltweit geprägt",
            "The Royal Mint. Legendäres Motiv des Heiligen Georg im Kampf mit dem Drachen von Benedetto Pistrucci. 22 Karat (916,7/1000 Crown Gold, 7,322g Feingold).");

        addYearSpec("Sovereign", "Ab 2022 (König Charles III.)", "Laufende Prägung", "Porträt von Martin Jennings (ohne Krone nach britischer Tradition).");
        addYearSpec("Sovereign", "1957–2022 (Königin Elisabeth II.)", "Millionenauflagen", "Fünf verschiedene Porträts während der 70-jährigen Regentschaft (Gillick, Machin, Maklouf, Rank-Broadley, Clark).");
        addYearSpec("Sovereign", "1911–1932 (König George V.)", "Geprägt in London, Perth, Melbourne, Sydney, Pretoria, Ottawa, Bombay", "Letzte Sovereign-Prägungen im regulären Zahlungsverkehr.");
        addYearSpec("Sovereign", "1902–1910 (König Edward VII.)", "Geprägt in London und Commonwealth-Münzstätten", "Porträt von George William de Saulles.");
        addYearSpec("Sovereign", "1893–1901 (Königin Victoria - Veiled/Old Head)", "Witwenschleier-Porträt von Thomas Brock", "Altersporträt von Königin Victoria mit Schleier.");
        addYearSpec("Sovereign", "1887–1893 (Königin Victoria - Jubilee Head)", "Goldenes Thronjubiläum", "Jubiläumsporträt von Joseph Edgar Boehm.");
        addYearSpec("Sovereign", "1838–1887 (Königin Victoria - Young Head)", "Jugendliches Porträt von William Wyon", "Längste Prägeperiode mit dem jugendlichen Bildnis.");
    }

    private static void initKaiserreichSpecs()
    {
        addGeneral("Kaiserreich",
            "Millionenauflagen der Reichsmünzstätten (Berlin, München, Stuttgart etc.)",
            "Deutsches Kaiserreich (1871–1918). Goldmark-Währung (900/1000). Gekrönter Reichsadler mit preußischem Brustschild. Randschrift GOTT MIT UNS mit Arabesken.");

        addYearSpec("Kaiserreich", "Preußen Wilhelm II (1888–1913)", "Auflagen je 1 bis 10 Mio. Stk.", "Letzter deutscher Kaiser und König von Preußen. Prägestätten A (Berlin), B (Hannover), C (Frankfurt).");
        addYearSpec("Kaiserreich", "Preußen Friedrich III (1888 - Dreikaiserjahr)", "20 Mark: 5.363.501 Stk. / 10 Mark: 4.000.000 Stk.", "Friedrich III. regierte 1888 nur 99 Tage. Einziger Prägejahrgang der Münze! Bedeutendes Sammlerstück.");
        addYearSpec("Kaiserreich", "Preußen Wilhelm I (1871–1888)", "Millionenauflagen", "Erster Deutscher Kaiser. Reichsgründungsära.");
        addYearSpec("Kaiserreich", "Bayern Otto (1886–1913)", "Auflagen je 100.000 bis 1 Mio. Stk.", "König Otto von Bayern (Prägestätte D - München).");
        addYearSpec("Kaiserreich", "Bayern Ludwig II (1872–1886)", "Gesamtauflage: ca. 5,4 Mio. Stk.", "Märchenkönig Ludwig II. von Bayern (Neuschwanstein). Prägestätte D (München).");
        addYearSpec("Kaiserreich", "Sachsen Albert (1873–1902)", "Auflagen je 200.000 bis 1 Mio. Stk.", "König Albert von Sachsen (Prägestätte E - Dresden/Muldenhütten).");
        addYearSpec("Kaiserreich", "Württemberg Karl (1872–1889)", "Auflagen je 100.000 bis 500.000 Stk.", "König Karl von Württemberg (Prägestätte F - Stuttgart).");
        addYearSpec("Kaiserreich", "Württemberg Wilhelm II (1892–1913)", "Auflagen je 100.000 bis 600.000 Stk.", "Letzter König von Württemberg (Prägestätte F - Stuttgart).");
        addYearSpec("Kaiserreich", "Baden Friedrich I (1872–1907)", "Auflagen je 100.000 bis 500.000 Stk.", "Großherzog Friedrich I. von Baden (Prägestätte G - Karlsruhe).");
        addYearSpec("Kaiserreich", "Hamburg Freie und Hansestadt (1875–1913)", "Auflagen je 100.000 bis 1,5 Mio. Stk.", "Wappen der Freien und Hansestadt Hamburg mit Mauerkrone (Prägestätte J - Hamburg).");
        addYearSpec("Kaiserreich", "Kaiserreich 5 Mark Silber (1874–1914)", "Millionenauflagen", "Große 5-Mark-Silbermünze des Kaiserreichs. 27,78g Raugewicht, 25,00g Feinsilber (900/1000).");
    }

    private static void initAustrianHistoricalSpecs()
    {
        addGeneral("Dukat",
            "Offizielle Nachprägungen der Münze Österreich mit fixer Jahreszahl 1915",
            "Dukatengold mit 986/1000 Feinheit (23,6 Karat). Porträt Kaiser Franz Joseph I. mit Lorbeerkranz und habsburgischer Doppeladler.");

        addGeneral("Kronen",
            "Offizielle Nachprägungen der Münze Österreich mit fixer Jahreszahl 1915",
            "900er Gold. Franz Joseph I. Randschrift: VNITIS VIRIBVS ('Mit vereinten Kräften'). 100 Kronen enthalten 30,49g Feingold.");

        addGeneral("Maria-Theresien-Taler",
            "Über 800 Millionen Stück (seit 1780 mit fixer Jahreszahl 1780 geprägt)",
            "Münze Österreich. Berühmteste Silberhandelsmünze der Welt. 833,3er Silber (23,39g Feinsilber). Randschrift: IUSTITIA ET CLEMENTIA ('Gerechtigkeit und Milde').");

        addGeneral("Florin",
            "Offizielle Nachprägungen mit Jahreszahl 1892",
            "Doppelwährung: 10 Florin = 4 Gulden (10 Francs LMU) / 20 Florin = 8 Gulden (20 Francs LMU). 900er Gold.");

        addGeneral("Schilling",
            "Auflagen von 100.000 bis 500.000 Stk. (1926–1934)",
            "Erste Republik Österreich. 100 Schilling Gold (21,17g fein, 900er). Bundesadler.");
    }

    private static void initBrd5DmSpecs()
    {
        addGeneral("5 DM Silberadler",
            "Gesamtauflage: 79,7 Millionen Stück (1951–1974)",
            "Erste 5-DM-Silbermünze der BRD (Albert Holl Entwurf). 625er Silber (7,0g fein). 1974 wegen des Silberspekulationsbooms aus dem Verkehr gezogen.");

        addYearSpec("5 DM Silberadler", "1958 J (Seltenste Kursmünze der BRD!)", "Nur 60.000 Stk. (Prägestätte Hamburg 'J')", "Die seltenste Kursmünze der Bundesrepublik Deutschland! Hoher numismatischer Sammlerwert. Vorsicht vor Fälschungen (manipulierte Jahreszahlen).");
        addYearSpec("5 DM Silberadler", "1951 D/F/G/J (Erstausgabe)", "ca. 79 Mio. Stk.", "Erstausgabe der 5-DM-Silbermünze.");
        addYearSpec("5 DM Silberadler", "1956–1974 (Reguläre Jahrgänge)", "Mehrere Millionen Stück pro Jahrgang", "Reguläre Umlaufmünzen-Prägungen der Münzstätten München (D), Stuttgart (F), Karlsruhe (G), Hamburg (J).");
    }

    private static void initHindenburgSpecs()
    {
        addGeneral("Hindenburg",
            "Gesamtauflage: über 100 Millionen Stück (1935–1939)",
            "900er Silber (12,50g Feinsilber, 13,88g Raugewicht). Prägestätten A (Berlin), D (München), E (Muldenhütten), F (Stuttgart), G (Karlsruhe), J (Hamburg). Randschrift: GEMEINNUTZ GEHT VOR EIGENNUTZ.");

        addYearSpec("Hindenburg", "1936–1939 (Hindenburg mit Reichsadler)", "Über 60 Mio. Stk.", "Zweite Serie mit Reichsadler.");
        addYearSpec("Hindenburg", "1935–1936 (Hindenburg mit Garnisonkirche)", "ca. 35 Mio. Stk.", "Erste Serie mit Garnisonkirche Potsdam ('Tag von Potsdam').");
    }

    private static void initBrd10DmSpecs()
    {
        addGeneral("10 DM Gedenkmünze",
            "Auflagen je Ausgabe ca. 3,5 bis 20 Millionen Stück",
            "Gedenkmünzen der Bundesrepublik Deutschland zu bedeutenden Persönlichkeiten und historischen Jubiläen.");

        addYearSpec("10 DM Gedenkmünze", "1972 (Olympische Spiele München - 5 Motive)", "Je ca. 20 Mio. Stk. (625er Silber)", "Strahlenspirale, Verschlungene Schleifen, Sportler, Stadion, Strahlenspirale In Deutschland.");
        addYearSpec("10 DM Gedenkmünze", "1987–1997 (625er Silber)", "Je ca. 8 Mio. Stk.", "Historische Jubiläen (750 Jahre Berlin, Römische Verträge, etc.).");
        addYearSpec("10 DM Gedenkmünze", "1998–2001 (925er Sterlingsilber)", "Je ca. 3,5–4 Mio. Stk.", "Sterlingsilber-Phase vor der Euro-Einführung (Westfälischer Friede, Goethe, Bach, 50 Jahre DM).");
    }

    private static void initEuroSilverSpecs()
    {
        addGeneral("Euro 10 Euro Gedenkmünze",
            "Auflagen je ca. 1,2 bis 2,0 Millionen Stück",
            "Offizielle Gedenkmünzen der Bundesrepublik Deutschland. 2002–2010 in 925er Sterlingsilber (16,65g fein); 2011–2015 in 625er Silber (10,0g fein).");

        addGeneral("Euro 20 Euro Gedenkmünze",
            "Auflagen je ca. 1 Million Stück (ab 2016)",
            "925er Sterlingsilber (18,00g Raugewicht, 16,65g Feinsilber). Grimms Märchen Serie und bedeutende Jubiläen.");

        addGeneral("Euro 25 Euro Gedenkmünze",
            "Auflagen ca. 1,0 bis 1,5 Millionen Stück",
            "Reines Feinsilber 999/1000 (18,00g feines Silber). Tellerprägung. 25 Jahre Deutsche Einheit (2015) und Weihnachts-Serie (ab 2021).");

        addGeneral("Euro 5 Euro Silbermünze",
            "Auflagen ca. 450.000 bis 600.000 Stück (2002–2011)",
            "Münze Österreich. 800er Silber (8,0g fein). Charakteristische 9-eckige Form, die die 9 österreichischen Bundesländer symbolisiert.");

        addGeneral("Euro 10 Euro Silbermünze",
            "Auflagen ca. 130.000 bis 400.000 Stück",
            "Münze Österreich. 925er Sterlingsilber (16,0g Feinsilber). Kultur-, Sagen- und Bundesländer-Serien.");
    }

    private static void initMorganPeaceSpecs()
    {
        addGeneral("Morgan Dollar",
            "Gesamtauflage: über 650 Millionen Stück (1878–1904, 1921)",
            "United States Mint. George T. Morgan Entwurf. Liberty mit phrygischer Mütze, Baumwoll- und Weizenkranz. 900er Silber (24,06g Feinsilber). Prägestätten Philadelphia, San Francisco, New Orleans, Carson City ('CC').");

        addYearSpec("Morgan Dollar", "1878–1904 (Klassische Ära)", "Hunderte Millionen Stück", "Klassische Ära mit gesuchten Carson-City-Ausgaben ('CC').");
        addYearSpec("Morgan Dollar", "1921 (Letzter Morgan-Jahrgang)", "86,7 Mio. Stk.", "Wiederaufnahme der Prägung nach dem Pittman Act von 1918.");
        addYearSpec("Morgan Dollar", "1889-CC / 1893-S (Extrem seltene Schlüsseljahre)", "1889-CC: 350.000 / 1893-S: 100.000", "Extrem seltene Schlüsseljahrgänge mit herausragendem Sammlerwert.");

        addGeneral("Peace Dollar",
            "Gesamtauflage: ca. 190 Millionen Stück (1921–1935)",
            "United States Mint. Anthony de Francisci Design zum Gedenken an das Ende des 1. Weltkriegs. Freiheitsgöttin mit Strahlenkrone und ruhender Weißkopfseeadler mit Schriftzug PEACE.");

        addYearSpec("Peace Dollar", "1921 (High Relief - Erstausgabe)", "1.063.316 Stk.", "High-Relief Erstausgabe zum Friedensschluss.");
        addYearSpec("Peace Dollar", "1922–1928 (Reguläre Prägungen)", "Millionenauflagen", "Reguläre Umlaufprägungen.");
        addYearSpec("Peace Dollar", "1934–1935 (Späte Jahrgänge)", "Geringere Auflagen", "Letzte Jahrgänge des klassischen US-Silberdollars.");
    }

    private static void initDoubleEagleSpecs()
    {
        addGeneral("Saint-Gaudens",
            "Gesamtauflage: ca. 70 Millionen Stück (1907–1933)",
            "United States Mint. Augustus Saint-Gaudens Entwurf. Gilt als die schönste US-Münze aller Zeiten. Lady Liberty schreitet der Sonne entgegen. 900er Gold (30,09g Feingold).");

        addYearSpec("Saint-Gaudens", "1907 (High Relief - Extrem seltene Rarität)", "12.367 Stk.", "Hohes Relief mit römischen Ziffern MCMVII. Eine der wertvollsten Münzen der Welt.");
        addYearSpec("Saint-Gaudens", "1908 (No Motto)", "5.290.000 Stk.", "Prägung ohne den Wahlspruch 'In God We Trust'.");
        addYearSpec("Saint-Gaudens", "1908–1933 (With Motto)", "Millionenauflagen", "Mit Wahlspruch 'In God We Trust'. Der Jahrgang 1933 wurde durch Roosevelts Goldverbot fast vollständig eingeschmolzen.");

        addGeneral("Indian Head",
            "United States Mint (1907–1933 / 1908–1929)",
            "10 Dollar: Freiheitsgöttin mit indianischem Federschmuck von Saint-Gaudens. 5 Dollar: Bela Lyon Pratt Entwurf mit vertieft geprägtem Motiv (Incuse).");
    }

    private static void initRussianHistoricalSpecs()
    {
        addGeneral("Nikolaus II",
            "Millionenauflagen (Münzstätten St. Petersburg & Paris/Brüssel)",
            "Zarenreich Russland (1897–1911). 900er Gold. Porträt des letzten Zaren Nikolaus II. und zaristischer Doppeladler mit Wappenschildern.");

        addGeneral("Tscherwonetz",
            "Gesamtauflage: ca. 9,4 Millionen Stück (1975–1982 / 1923)",
            "Sowjetunion (UdSSR). 900er Gold (7,74g fein). Bekannt als 'Sämann' (Sower) nach dem Entwurf von Anton Wassjutinski.");
    }

    private static void initPlatinumPalladiumSpecs()
    {
        addGeneral("Platypus",
            "Streng limitiert auf max. 30.000 Stück jährlich",
            "The Perth Mint. Reines 999,5/1000 Platin. Motiv zeigt das australische Schnabeltier (Platypus) unter Wasser.");

        addGeneral("Noble",
            "Streng limitiert (oft ca. 10.000–30.000 Stk.)",
            "Pobjoy Mint für Isle of Man. Reines 999,5/1000 Platin. Legendäres Wikinger-Langschiff mit gehissten Segeln.");

        addGeneral("Ballerina",
            "Ca. 10.000–25.000 Stück (1989–1995)",
            "Münze Moskau / St. Petersburg. 999er Palladium. Motiv: Bolschoi-Ballerina im Tanz. Eine der bekanntesten Palladiummünzen der Welt.");

        addGeneral("Emu",
            "Streng limitiert auf max. 10.000 Stück",
            "The Perth Mint für Cook Islands. Reines 999,5/1000 Palladium. Motiv zeigt den australischen Emu.");
    }
}
