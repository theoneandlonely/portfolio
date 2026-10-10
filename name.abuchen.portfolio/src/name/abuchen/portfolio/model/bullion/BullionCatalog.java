package name.abuchen.portfolio.model.bullion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class BullionCatalog
{
    private static final List<BullionItem> ITEMS = new ArrayList<>();

    @SuppressWarnings("nls")
    private static final List<String> LUNAR_MOTIFS = List.of(
        "2026 - Pferd (Lunar III)",
        "2025 - Schlange (Lunar III)",
        "2024 - Drache (Lunar III)",
        "2023 - Hase (Lunar III)",
        "2022 - Tiger (Lunar III)",
        "2021 - Ochse (Lunar III)",
        "2020 - Maus (Lunar III)",
        "2019 - Schwein (Lunar II)",
        "2018 - Hund (Lunar II)",
        "2017 - Hahn (Lunar II)",
        "2016 - Affe (Lunar II)",
        "2015 - Ziege (Lunar II)",
        "2014 - Pferd (Lunar II)",
        "2013 - Schlange (Lunar II)",
        "2012 - Drache (Lunar II)",
        "2011 - Hase (Lunar II)",
        "2010 - Tiger (Lunar II)",
        "2009 - Ochse (Lunar II)",
        "2008 - Maus (Lunar II)",
        "2007 - Schwein (Lunar I)",
        "2006 - Hund (Lunar I)",
        "2005 - Hahn (Lunar I)",
        "2004 - Affe (Lunar I)",
        "2003 - Ziege (Lunar I)",
        "2002 - Pferd (Lunar I)",
        "2001 - Schlange (Lunar I)",
        "2000 - Drache (Lunar I)",
        "1999 - Hase (Lunar I)",
        "1998 - Tiger (Lunar I)",
        "1997 - Ochse (Lunar I)",
        "1996 - Maus (Lunar I)"
    );

    @SuppressWarnings("nls")
    private static final List<String> ELEPHANT_MOTIFS = List.of(
        "2026 - Elefant", "2025 - Elefant", "2024 - Elefant", "2023 - Elefant", "2022 - Elefant",
        "2021 - Elefant", "2020 - Elefant", "2019 - Elefant", "2018 - Elefant", "2017 - Elefant",
        "2016 - Elefant", "2015 - Elefant", "2014 - Elefant", "2013 - Elefant", "2012 - Elefant",
        "2011 - Elefant", "2010 - Elefant", "2009 - Elefant", "2008 - Elefant", "2007 - Elefant",
        "2006 - Elefant", "2005 - Elefant", "2004 - Elefant"
    );

    private static final List<String> PANDA_MOTIFS;
    static
    {
        List<String> list = new ArrayList<>();
        for (int y = 2026; y >= 1982; y--)
            list.add(y + " - Panda"); //$NON-NLS-1$
        PANDA_MOTIFS = Collections.unmodifiableList(list);
    }

    @SuppressWarnings("nls")
    private static final List<String> KOOKABURRA_MOTIFS = List.of(
        "2026 - Kookaburra", "2025 - Kookaburra", "2024 - Kookaburra", "2023 - Kookaburra",
        "2022 - Kookaburra", "2021 - Kookaburra", "2020 - Kookaburra", "2019 - Kookaburra",
        "2018 - Kookaburra", "2017 - Kookaburra", "2016 - Kookaburra", "2015 - Kookaburra",
        "2014 - Kookaburra", "2013 - Kookaburra", "2012 - Kookaburra", "2011 - Kookaburra",
        "2010 - Kookaburra"
    );

    @SuppressWarnings("nls")
    private static final List<String> KOALA_MOTIFS = List.of(
        "2026 - Koala", "2025 - Koala", "2024 - Koala", "2023 - Koala", "2022 - Koala",
        "2021 - Koala", "2020 - Koala", "2019 - Koala", "2018 - Koala", "2017 - Koala",
        "2016 - Koala", "2015 - Koala", "2014 - Koala", "2013 - Koala", "2012 - Koala",
        "2011 - Koala", "2010 - Koala"
    );

    @SuppressWarnings("nls")
    private static final List<String> QUEENS_BEASTS_MOTIFS = List.of(
        "2021 - The Completer Coin",
        "2021 - White Greyhound of Richmond",
        "2020 - White Horse of Hanover",
        "2019 - White Lion of Mortimer",
        "2019 - Yale of Beaufort",
        "2018 - Falcon of the Plantagenets",
        "2018 - Black Bull of Clarence",
        "2017 - Red Dragon of Wales",
        "2017 - Griffin of Edward III",
        "2016 - Lion of England"
    );

    @SuppressWarnings("nls")
    private static final List<String> TUDOR_BEASTS_MOTIFS = List.of(
        "2026 - Greyhound of Richmond",
        "2025 - Queen's Panther",
        "2024 - Tudor Dragon",
        "2024 - Seymour Unicorn",
        "2023 - Bull of Clarence",
        "2023 - Yale of Beaufort",
        "2022 - Lion of England",
        "2022 - Seymour Panther"
    );

    @SuppressWarnings("nls")
    private static final List<String> RUANDA_AFRICAN_OUNCE_MOTIFS = List.of(
        "2026 - Pavian",
        "2025 - Flamingo",
        "2024 - Impala / Gazelle",
        "2023 - Nilpferd (Hippo)",
        "2022 - Pelikan",
        "2021 - Okapi",
        "2020 - Buschbaby",
        "2019 - Schuhschnabel",
        "2018 - Schuppentier",
        "2017 - Flusspferd",
        "2016 - Weißkopfseeadler",
        "2015 - Meerkatze",
        "2014 - Büffel",
        "2013 - Gepard",
        "2012 - Nashorn",
        "2011 - Zebra",
        "2010 - Löwe",
        "2009 - Elefant",
        "2008 - Gorilla"
    );

    @SuppressWarnings("nls")
    private static final List<String> BIG_FIVE_MOTIFS = List.of(
        "Serie II: Leopard",
        "Serie II: Büffel",
        "Serie II: Nashorn",
        "Serie II: Löwe",
        "Serie II: Elefant",
        "Serie I: Büffel",
        "Serie I: Leopard",
        "Serie I: Nashorn",
        "Serie I: Löwe",
        "Serie I: Elefant"
    );

    static
    {
        initGoldCoins();
        initSilverCoins();
        initPlatinumCoins();
        initPalladiumCoins();
        initBars();
    }

    private BullionCatalog()
    {
    }

    public static List<BullionItem> getAll()
    {
        return Collections.unmodifiableList(ITEMS);
    }

    public static List<BullionItem> getByMetal(PreciousMetal metal)
    {
        return ITEMS.stream().filter(i -> i.getMetal() == metal).toList();
    }

    public static List<BullionItem> getCoins(PreciousMetal metal)
    {
        return getCoins(metal, null);
    }

    public static List<BullionItem> getCoins(PreciousMetal metal, BullionCoinCategory category)
    {
        return ITEMS.stream()
                        .filter(i -> i.getMetal() == metal && i.getType() == BullionType.COIN
                                        && (category == null || i.getCoinCategory() == category))
                        .toList();
    }

    public static List<BullionItem> getBars(PreciousMetal metal)
    {
        return ITEMS.stream().filter(i -> i.getMetal() == metal && i.getType() == BullionType.BAR).toList();
    }

    public static List<String> getCoinNames(PreciousMetal metal)
    {
        return getCoinNames(metal, null);
    }

    public static List<String> getCoinNames(PreciousMetal metal, BullionCoinCategory category)
    {
        Set<String> names = new LinkedHashSet<>();
        for (BullionItem item : getCoins(metal, category))
            names.add(item.getName());
        return new ArrayList<>(names);
    }

    public static List<String> getDenominationsForCoin(PreciousMetal metal, String coinName)
    {
        return getDenominationsForCoin(metal, coinName, null);
    }

    public static List<String> getDenominationsForCoin(PreciousMetal metal, String coinName, String seriesMotif)
    {
        Integer year = extractYear(seriesMotif);
        List<String> list = new ArrayList<>();
        boolean isPanda = coinName != null && coinName.contains("Panda"); //$NON-NLS-1$

        for (BullionItem item : getCoins(metal))
        {
            if (Objects.equals(item.getName(), coinName))
            {
                String denom = item.getDenomination();
                if (isPanda)
                {
                    if (year != null)
                    {
                        if (year >= 2016 && isOunceDenomination(denom))
                            continue;
                        if (year < 2016 && isMetricDenomination(denom) && !denom.equals("1 kg")) //$NON-NLS-1$
                            continue;
                        list.add(denom);
                    }
                    else
                    {
                        if (isMetricDenomination(denom) && !denom.equals("1 kg")) //$NON-NLS-1$
                            list.add(denom + " (ab 2016)"); //$NON-NLS-1$
                        else if (isOunceDenomination(denom))
                            list.add(denom + " (bis 2015)"); //$NON-NLS-1$
                        else
                            list.add(denom);
                    }
                }
                else
                {
                    list.add(denom);
                }
            }
        }
        return list;
    }

    public static List<String> getSeriesMotifsForCoin(String coinName)
    {
        if (coinName == null)
            return Collections.emptyList();
        if (coinName.contains("Lunar")) //$NON-NLS-1$
            return LUNAR_MOTIFS;
        if (coinName.contains("Elefant")) //$NON-NLS-1$
            return ELEPHANT_MOTIFS;
        if (coinName.contains("Panda")) //$NON-NLS-1$
            return PANDA_MOTIFS;
        if (coinName.contains("Kookaburra")) //$NON-NLS-1$
            return KOOKABURRA_MOTIFS;
        if (coinName.contains("Koala")) //$NON-NLS-1$
            return KOALA_MOTIFS;
        if (coinName.contains("Queen's Beasts")) //$NON-NLS-1$
            return QUEENS_BEASTS_MOTIFS;
        if (coinName.contains("Tudor Beasts")) //$NON-NLS-1$
            return TUDOR_BEASTS_MOTIFS;
        if (coinName.contains("Ruanda")) //$NON-NLS-1$
            return RUANDA_AFRICAN_OUNCE_MOTIFS;
        if (coinName.contains("Big Five")) //$NON-NLS-1$
            return BIG_FIVE_MOTIFS;
        return Collections.emptyList();
    }

    public static List<String> getAvailableYearsOrMotifs(String coinName)
    {
        List<String> seriesMotifs = getSeriesMotifsForCoin(coinName);
        if (!seriesMotifs.isEmpty())
            return seriesMotifs;
        return BullionSpecifications.getAvailableYearsOrMotifs(coinName);
    }

    public static List<String> getAvailableYearsOrMotifs(String coinName, String denomination)
    {
        List<String> all = getAvailableYearsOrMotifs(coinName);
        if (all.isEmpty() || coinName == null || !coinName.contains("Panda")) //$NON-NLS-1$
            return all;

        if (denomination == null)
            return all;

        if (isMetricDenomination(denomination))
        {
            List<String> filtered = new ArrayList<>();
            for (String motif : all)
            {
                Integer year = extractYear(motif);
                if (year == null || year >= 2016)
                    filtered.add(motif);
            }
            return filtered;
        }
        else if (isOunceDenomination(denomination))
        {
            List<String> filtered = new ArrayList<>();
            for (String motif : all)
            {
                Integer year = extractYear(motif);
                if (year == null || year <= 2015)
                    filtered.add(motif);
            }
            return filtered;
        }

        return all;
    }

    public static Integer extractYear(String text)
    {
        if (text == null || text.isBlank())
            return null;
        Matcher m = Pattern.compile("\\b(\\d{4})\\b").matcher(text); //$NON-NLS-1$
        if (m.find())
        {
            try
            {
                return Integer.parseInt(m.group(1));
            }
            catch (NumberFormatException ignore)
            {
            }
        }
        return null;
    }

    public static boolean isMetricDenomination(String denomination)
    {
        if (denomination == null)
            return false;
        String clean = cleanDenomination(denomination);
        return clean.endsWith("g") || clean.endsWith("kg"); //$NON-NLS-1$ //$NON-NLS-2$
    }

    public static boolean isOunceDenomination(String denomination)
    {
        if (denomination == null)
            return false;
        String clean = cleanDenomination(denomination);
        return clean.contains("oz"); //$NON-NLS-1$
    }

    public static String cleanDenomination(String denomination)
    {
        if (denomination == null)
            return null;
        if (denomination.endsWith(" (ab 2016)") || denomination.endsWith(" (bis 2015)")) //$NON-NLS-1$ //$NON-NLS-2$
            return denomination.substring(0, denomination.indexOf(" (")).trim(); //$NON-NLS-1$
        return denomination.trim();
    }

    public static String convertPandaDenomination(String denomination, boolean toMetric)
    {
        if (denomination == null)
            return null;
        String clean = cleanDenomination(denomination);
        if (toMetric)
        {
            return switch (clean)
            {
                case "1 oz" -> "30 g"; //$NON-NLS-1$ //$NON-NLS-2$
                case "1/2 oz" -> "15 g"; //$NON-NLS-1$ //$NON-NLS-2$
                case "1/4 oz" -> "8 g"; //$NON-NLS-1$ //$NON-NLS-2$
                case "1/10 oz" -> "3 g"; //$NON-NLS-1$ //$NON-NLS-2$
                case "1/20 oz" -> "1 g"; //$NON-NLS-1$ //$NON-NLS-2$
                case "5 oz" -> "150 g"; //$NON-NLS-1$ //$NON-NLS-2$
                default -> clean;
            };
        }
        else
        {
            return switch (clean)
            {
                case "30 g" -> "1 oz"; //$NON-NLS-1$ //$NON-NLS-2$
                case "15 g" -> "1/2 oz"; //$NON-NLS-1$ //$NON-NLS-2$
                case "8 g" -> "1/4 oz"; //$NON-NLS-1$ //$NON-NLS-2$
                case "3 g" -> "1/10 oz"; //$NON-NLS-1$ //$NON-NLS-2$
                case "1 g" -> "1/20 oz"; //$NON-NLS-1$ //$NON-NLS-2$
                case "150 g" -> "5 oz"; //$NON-NLS-1$ //$NON-NLS-2$
                default -> clean;
            };
        }
    }

    public static BullionCoinSpecification getSpecification(String coinName, String denomination, String yearOrMotif)
    {
        return BullionSpecifications.getSpecification(coinName, cleanDenomination(denomination), yearOrMotif);
    }

    public static BullionItem getCoin(PreciousMetal metal, String coinName, String denomination)
    {
        String clean = cleanDenomination(denomination);
        for (BullionItem item : getCoins(metal))
        {
            if (Objects.equals(item.getName(), coinName) && Objects.equals(item.getDenomination(), clean))
                return item;
        }
        return null;
    }

    public static BullionItem getBar(PreciousMetal metal, String denomination)
    {
        for (BullionItem item : getBars(metal))
        {
            if (Objects.equals(item.getDenomination(), denomination))
                return item;
        }
        return null;
    }

    public static BullionItem createCustom(PreciousMetal metal, double weight, BullionUnit unit, double purity)
    {
        if (weight <= 0)
            throw new IllegalArgumentException("Weight must be positive"); //$NON-NLS-1$
        if (purity <= 0 || purity > 1.0)
            purity = 0.9999;

        double grossGrams = unit.toGrams(weight);
        double fineGrams = grossGrams * purity;
        double fineOz = unit.toTroyOunces(weight) * purity;

        String denom = String.format(Locale.US, "%.2f %s", weight, unit.getSymbol()); //$NON-NLS-1$
        String name = metal.getLabel() + " (" + denom + ")"; //$NON-NLS-1$ //$NON-NLS-2$

        return new BullionItem(metal, BullionType.CUSTOM, null, name, denom, purity,
                        BullionUnit.round(fineGrams, 4), BullionUnit.round(fineOz, 5),
                        BullionUnit.round(grossGrams, 4), null, null, null);
    }

    public static List<BullionItem> search(String query)
    {
        if (query == null || query.isBlank())
            return getAll();

        String q = query.trim().toLowerCase();
        return ITEMS.stream().filter(item -> {
            if (item.getFullName().toLowerCase().contains(q))
                return true;
            if (item.getMetal().getLabel().toLowerCase().contains(q))
                return true;
            if (item.getMetal().getChemicalSymbol().toLowerCase().contains(q))
                return true;
            if (item.getCoinCategory() != null && item.getCoinCategory().getLabel().toLowerCase().contains(q))
                return true;
            if (item.getCountry() != null && item.getCountry().toLowerCase().contains(q))
                return true;
            if (item.getMint() != null && item.getMint().toLowerCase().contains(q))
                return true;
            return false;
        }).toList();
    }

    private static void addCoin(PreciousMetal metal, BullionCoinCategory category, String name, String denomination,
                    double purity, double fineWeightGram, double fineWeightOz, double grossWeightGram, String country,
                    String mint, String faceValue)
    {
        ITEMS.add(new BullionItem(metal, BullionType.COIN, category, name, denomination, purity, fineWeightGram,
                        fineWeightOz, grossWeightGram, country, mint, faceValue));
    }

    private static void addBar(PreciousMetal metal, String denomination, double fineWeightGram, double fineWeightOz)
    {
        String name = metal.getLabel() + "barren"; //$NON-NLS-1$
        ITEMS.add(new BullionItem(metal, BullionType.BAR, null, name, denomination, 0.9999, fineWeightGram, fineWeightOz,
                        fineWeightGram, null, null, null));
    }

    @SuppressWarnings("nls")
    private static void initGoldCoins()
    {
        // ==========================================
        // 1. Aktuelle Anlagemünzen (Modern Bullion)
        // ==========================================

        // Südafrika
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Südafrika: Krügerrand", "1 oz", 0.9167, 31.1035, 1.0, 33.93, "Südafrika", "Rand Refinery", "1 Rand");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Südafrika: Krügerrand", "1/2 oz", 0.9167, 15.5517, 0.5, 16.97, "Südafrika", "Rand Refinery", null);
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Südafrika: Krügerrand", "1/4 oz", 0.9167, 7.7759, 0.25, 8.48, "Südafrika", "Rand Refinery", null);
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Südafrika: Krügerrand", "1/10 oz", 0.9167, 3.1103, 0.1, 3.39, "Südafrika", "Rand Refinery", null);

        // Kanada
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Kanada: Maple Leaf", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Kanada", "Royal Canadian Mint", "50 CAD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Kanada: Maple Leaf", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Kanada", "Royal Canadian Mint", "20 CAD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Kanada: Maple Leaf", "1/4 oz", 0.9999, 7.7759, 0.25, 7.7759, "Kanada", "Royal Canadian Mint", "10 CAD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Kanada: Maple Leaf", "1/10 oz", 0.9999, 3.1103, 0.1, 3.1103, "Kanada", "Royal Canadian Mint", "5 CAD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Kanada: Maple Leaf", "1/20 oz", 0.9999, 1.5552, 0.05, 1.5552, "Kanada", "Royal Canadian Mint", "1 CAD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Kanada: Maple Leaf", "1 g", 0.9999, 1.0, 0.0322, 1.0, "Kanada", "Royal Canadian Mint", "0.50 CAD");

        // Österreich
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Österreich: Wiener Philharmoniker", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Österreich", "Münze Österreich", "100 EUR");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Österreich: Wiener Philharmoniker", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Österreich", "Münze Österreich", "50 EUR");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Österreich: Wiener Philharmoniker", "1/4 oz", 0.9999, 7.7759, 0.25, 7.7759, "Österreich", "Münze Österreich", "25 EUR");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Österreich: Wiener Philharmoniker", "1/10 oz", 0.9999, 3.1103, 0.1, 3.1103, "Österreich", "Münze Österreich", "10 EUR");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Österreich: Wiener Philharmoniker", "1/25 oz", 0.9999, 1.2441, 0.04, 1.2441, "Österreich", "Münze Österreich", "4 EUR");

        // USA
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "USA: American Eagle", "1 oz", 0.9167, 31.1035, 1.0, 33.93, "USA", "United States Mint", "50 USD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "USA: American Eagle", "1/2 oz", 0.9167, 15.5517, 0.5, 16.97, "USA", "United States Mint", "25 USD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "USA: American Eagle", "1/4 oz", 0.9167, 7.7759, 0.25, 8.48, "USA", "United States Mint", "10 USD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "USA: American Eagle", "1/10 oz", 0.9167, 3.1103, 0.1, 3.39, "USA", "United States Mint", "5 USD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "USA: American Buffalo", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "USA", "United States Mint", "50 USD");

        // Großbritannien
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Großbritannien", "The Royal Mint", "100 GBP");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Großbritannien", "The Royal Mint", "50 GBP");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "1/4 oz", 0.9999, 7.7759, 0.25, 7.7759, "Großbritannien", "The Royal Mint", "25 GBP");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "1/10 oz", 0.9999, 3.1103, 0.1, 3.1103, "Großbritannien", "The Royal Mint", "10 GBP");

        // Australien
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Australien: Kangaroo (Känguru)", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Australien", "The Perth Mint", "100 AUD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Australien: Kangaroo (Känguru)", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Australien", "The Perth Mint", "50 AUD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Australien: Kangaroo (Känguru)", "1/4 oz", 0.9999, 7.7759, 0.25, 7.7759, "Australien", "The Perth Mint", "25 AUD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Australien: Kangaroo (Känguru)", "1/10 oz", 0.9999, 3.1103, 0.1, 3.1103, "Australien", "The Perth Mint", "15 AUD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Australien: Kangaroo (Känguru)", "1 kg", 0.9999, 1000.0, 32.1507, 1000.0, "Australien", "The Perth Mint", "3000 AUD");

        // China: Panda (ab 2016 metrisch)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "China: Panda", "30 g", 0.999, 30.0, 0.9645, 30.0, "China", "People's Bank of China", "500 CNY");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "China: Panda", "15 g", 0.999, 15.0, 0.4823, 15.0, "China", "People's Bank of China", "200 CNY");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "China: Panda", "8 g", 0.999, 8.0, 0.2572, 8.0, "China", "People's Bank of China", "100 CNY");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "China: Panda", "3 g", 0.999, 3.0, 0.0965, 3.0, "China", "People's Bank of China", "50 CNY");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "China: Panda", "1 g", 0.999, 1.0, 0.0322, 1.0, "China", "People's Bank of China", "10 CNY");

        // China: Panda (bis 2015 in Unzen)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "China: Panda", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "China", "People's Bank of China", "500 CNY");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "China: Panda", "1/2 oz", 0.999, 15.5517, 0.5, 15.5517, "China", "People's Bank of China", "200 CNY");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "China: Panda", "1/4 oz", 0.999, 7.7759, 0.25, 7.7759, "China", "People's Bank of China", "100 CNY");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "China: Panda", "1/10 oz", 0.999, 3.1103, 0.1, 3.1103, "China", "People's Bank of China", "50 CNY");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "China: Panda", "1/20 oz", 0.999, 1.5552, 0.05, 1.5552, "China", "People's Bank of China", "20 CNY");

        // Somalia
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Somalia: Elefant", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Somalia", "Bayerisches Hauptmünzamt", "1000 SOS");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Somalia: Elefant", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Somalia", "Bayerisches Hauptmünzamt", "500 SOS");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Somalia: Elefant", "1/4 oz", 0.9999, 7.7759, 0.25, 7.7759, "Somalia", "Bayerisches Hauptmünzamt", "200 SOS");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Somalia: Elefant", "1/10 oz", 0.9999, 3.1103, 0.1, 3.1103, "Somalia", "Bayerisches Hauptmünzamt", "100 SOS");

        // Armenien
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Armenien: Arche Noah", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Armenien", "Leipziger Edelmetallverarbeitung", "10000 AMD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Armenien: Arche Noah", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Armenien", "Leipziger Edelmetallverarbeitung", "5000 AMD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Armenien: Arche Noah", "1/4 oz", 0.9999, 7.7759, 0.25, 7.7759, "Armenien", "Leipziger Edelmetallverarbeitung", "2500 AMD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Armenien: Arche Noah", "1 g", 0.9999, 1.0, 0.0322, 1.0, "Armenien", "Leipziger Edelmetallverarbeitung", "500 AMD");

        // Mexiko
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1/2 oz", 0.999, 15.5517, 0.5, 15.5517, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1/4 oz", 0.999, 7.7759, 0.25, 7.7759, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1/10 oz", 0.999, 3.1103, 0.1, 3.1103, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1/20 oz", 0.999, 1.5552, 0.05, 1.5552, "Mexiko", "Casa de Moneda de México", null);

        // Australien: Lunar Serie (Perth Mint)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Australien: Lunar", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Australien", "The Perth Mint", "100 AUD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Australien: Lunar", "2 oz", 0.9999, 62.2070, 2.0, 62.2070, "Australien", "The Perth Mint", "200 AUD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Australien: Lunar", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Australien", "The Perth Mint", "50 AUD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Australien: Lunar", "1/4 oz", 0.9999, 7.7759, 0.25, 7.7759, "Australien", "The Perth Mint", "25 AUD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Australien: Lunar", "1/10 oz", 0.9999, 3.1103, 0.1, 3.1103, "Australien", "The Perth Mint", "15 AUD");

        // Cook Islands
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Cook Islands", "Heimerle + Meule", "100 CID");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Cook Islands", "Heimerle + Meule", "50 CID");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "1/4 oz", 0.9999, 7.7759, 0.25, 7.7759, "Cook Islands", "Heimerle + Meule", "25 CID");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "1/10 oz", 0.9999, 3.1103, 0.1, 3.1103, "Cook Islands", "Heimerle + Meule", "10 CID");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "1 g", 0.9999, 1.0, 0.0322, 1.0, "Cook Islands", "Heimerle + Meule", "5 CID");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "100 g", 0.9999, 100.0, 3.2151, 100.0, "Cook Islands", "Heimerle + Meule", "1000 CID");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "1 kg", 0.9999, 1000.0, 32.1507, 1000.0, "Cook Islands", "Heimerle + Meule", "10000 CID");

        // =======================================================
        // 2. Historische Münzen & Kurantmünzen (nach Land benannt)
        // =======================================================

        // Deutschland (Kaiserreich 900er Gold)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Preußen (Wilhelm II.)", "20 Mark", 0.900, 7.168, 0.2305, 7.965, "Deutschland", "Staatliche Münzen", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Preußen (Wilhelm II.)", "10 Mark", 0.900, 3.584, 0.1152, 3.982, "Deutschland", "Staatliche Münzen", "10 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Preußen (Wilhelm I.)", "20 Mark", 0.900, 7.168, 0.2305, 7.965, "Deutschland", "Staatliche Münzen", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Preußen (Wilhelm I.)", "10 Mark", 0.900, 3.584, 0.1152, 3.982, "Deutschland", "Staatliche Münzen", "10 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Preußen (Friedrich III.)", "20 Mark", 0.900, 7.168, 0.2305, 7.965, "Deutschland", "Staatliche Münzen", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Bayern (Otto)", "20 Mark", 0.900, 7.168, 0.2305, 7.965, "Deutschland", "Bayerisches Hauptmünzamt", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Bayern (Ludwig II.)", "20 Mark", 0.900, 7.168, 0.2305, 7.965, "Deutschland", "Bayerisches Hauptmünzamt", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Hamburg (Wappen)", "20 Mark", 0.900, 7.168, 0.2305, 7.965, "Deutschland", "Hamburgische Münze", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Württemberg (Wilhelm II.)", "20 Mark", 0.900, 7.168, 0.2305, 7.965, "Deutschland", "Staatliche Münze Stuttgart", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Sachsen (Albert)", "20 Mark", 0.900, 7.168, 0.2305, 7.965, "Deutschland", "Münzstätte Muldenhütten", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich - Baden (Friedrich I.)", "20 Mark", 0.900, 7.168, 0.2305, 7.965, "Deutschland", "Staatliche Münze Karlsruhe", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$

        // Schweiz (LMU 900er Gold)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Schweiz: Goldvreneli (Vreneli)", "20 Franken", 0.900, 5.807, 0.1867, 6.452, "Schweiz", "Swissmint", "20 CHF"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Schweiz: Goldvreneli (Vreneli)", "10 Franken", 0.900, 2.903, 0.0933, 3.226, "Schweiz", "Swissmint", "10 CHF"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Schweiz: Helvetia", "20 Franken", 0.900, 5.807, 0.1867, 6.452, "Schweiz", "Swissmint", "20 CHF"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$

        // Frankreich (LMU 900er Gold)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Frankreich: Marianne / Coq", "20 Francs", 0.900, 5.807, 0.1867, 6.452, "Frankreich", "Monnaie de Paris", "20 Francs");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Frankreich: Napoleon III.", "20 Francs", 0.900, 5.807, 0.1867, 6.452, "Frankreich", "Monnaie de Paris", "20 Francs");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Frankreich: Napoleon III.", "10 Francs", 0.900, 2.903, 0.0933, 3.226, "Frankreich", "Monnaie de Paris", "10 Francs");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Frankreich: Ceres", "20 Francs", 0.900, 5.807, 0.1867, 6.452, "Frankreich", "Monnaie de Paris", "20 Francs");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Frankreich: Génie", "20 Francs", 0.900, 5.807, 0.1867, 6.452, "Frankreich", "Monnaie de Paris", "20 Francs");

        // Belgien (LMU 900er Gold)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Belgien: Léopold II.", "20 Francs", 0.900, 5.807, 0.1867, 6.452, "Belgien", "Königliche Belgische Münze", "20 Francs");

        // Italien (LMU 900er Gold)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Italien: Umberto I.", "20 Lire", 0.900, 5.807, 0.1867, 6.452, "Italien", "Regia Zecca", "20 Lire");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Italien: Vittorio Emanuele II.", "20 Lire", 0.900, 5.807, 0.1867, 6.452, "Italien", "Regia Zecca", "20 Lire");

        // Großbritannien (Sovereign 916.7er Gold)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Großbritannien: Sovereign", "1 Sovereign", 0.9167, 7.322, 0.2354, 7.988, "Großbritannien", "The Royal Mint", "1 Pound");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Großbritannien: Sovereign", "1/2 Sovereign", 0.9167, 3.661, 0.1177, 3.994, "Großbritannien", "The Royal Mint", "1/2 Pound");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Großbritannien: Sovereign", "2 Sovereigns", 0.9167, 14.644, 0.4708, 15.976, "Großbritannien", "The Royal Mint", "2 Pounds");

        // Österreich (Dukaten, Kronen, Gulden, Schilling)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Österreich: Dukaten", "1 Dukat", 0.986, 3.442, 0.1107, 3.491, "Österreich", "Münze Österreich", "1 Dukat");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Österreich: Dukaten", "4 Dukaten", 0.986, 13.768, 0.4427, 13.964, "Österreich", "Münze Österreich", "4 Dukaten");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Österreich: Kronen", "100 Kronen", 0.900, 30.487, 0.9802, 33.875, "Österreich", "Münze Österreich", "100 Kronen");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Österreich: Kronen", "20 Kronen", 0.900, 6.098, 0.1960, 6.775, "Österreich", "Münze Österreich", "20 Kronen");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Österreich: Kronen", "10 Kronen", 0.900, 3.049, 0.0980, 3.387, "Österreich", "Münze Österreich", "10 Kronen");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Österreich: Gulden / Florin", "8 Florin / 20 Francs", 0.900, 5.807, 0.1867, 6.452, "Österreich", "Münze Österreich", "8 Fl / 20 Fr");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Österreich: Gulden / Florin", "4 Florin / 10 Francs", 0.900, 2.903, 0.0933, 3.226, "Österreich", "Münze Österreich", "4 Fl / 10 Fr");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Österreich: Babenberger (1000 Schilling)", "1000 Schilling", 0.900, 12.15, 0.3906, 13.50, "Österreich", "Münze Österreich", "1000 ATS");

        // USA (Pre-1933 900er Gold)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "USA: $20 Double Eagle", "20 Dollar", 0.900, 30.093, 0.9675, 33.436, "USA", "United States Mint", "20 USD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "USA: $10 Eagle", "10 Dollar", 0.900, 15.046, 0.4838, 16.718, "USA", "United States Mint", "10 USD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "USA: $5 Half Eagle", "5 Dollar", 0.900, 7.523, 0.2419, 8.359, "USA", "United States Mint", "5 USD");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "USA: $2.50 Quarter Eagle", "2.50 Dollar", 0.900, 3.762, 0.1209, 4.180, "USA", "United States Mint", "2.50 USD");

        // Mexiko (900er Gold)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Mexiko: Centenario (50 Pesos)", "50 Pesos", 0.900, 37.50, 1.2057, 41.67, "Mexiko", "Casa de Moneda de México", "50 Pesos");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Mexiko: Aztekenkalender (20 Pesos)", "20 Pesos", 0.900, 15.00, 0.4823, 16.67, "Mexiko", "Casa de Moneda de México", "20 Pesos");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Mexiko: Hidalgo", "10 Pesos", 0.900, 7.50, 0.2411, 8.33, "Mexiko", "Casa de Moneda de México", "10 Pesos");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Mexiko: Hidalgo", "5 Pesos", 0.900, 3.75, 0.1206, 4.17, "Mexiko", "Casa de Moneda de México", "5 Pesos");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Mexiko: Hidalgo", "2.5 Pesos", 0.900, 1.875, 0.0603, 2.08, "Mexiko", "Casa de Moneda de México", "2.5 Pesos");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Mexiko: 2 Pesos", "2 Pesos", 0.900, 1.50, 0.0482, 1.67, "Mexiko", "Casa de Moneda de México", "2 Pesos");

        // Russland (900er Gold)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Russland: Nikolaus II.", "10 Rubel", 0.900, 7.742, 0.2489, 8.60, "Russland", "Münzhof St. Petersburg", "10 Rubel");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Russland: Nikolaus II.", "5 Rubel", 0.900, 3.871, 0.1245, 4.30, "Russland", "Münzhof St. Petersburg", "5 Rubel");
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Russland: Tscherwonez (Sämann)", "10 Rubel", 0.900, 7.742, 0.2489, 8.60, "Russland", "Gosnak", "10 Rubel");

        // Niederlande (900er Gold)
        addCoin(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL, "Niederlande: 10 Gulden Wilhelmina", "10 Gulden", 0.900, 6.048, 0.1944, 6.72, "Niederlande", "Koninklijke Nederlandse Munt", "10 Gulden");
    }

    @SuppressWarnings("nls")
    private static void initSilverCoins()
    {
        // ==========================================
        // 1. Aktuelle Anlagemünzen (Modern Bullion)
        // ==========================================

        // Kanada
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Kanada: Maple Leaf", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Kanada", "Royal Canadian Mint", "5 CAD");

        // Österreich
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Österreich: Wiener Philharmoniker", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Österreich", "Münze Österreich", "1.50 EUR");

        // USA
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "USA: American Eagle", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "USA", "United States Mint", "1 USD");

        // Großbritannien
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Großbritannien", "The Royal Mint", "2 GBP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "1/10 oz", 0.999, 3.1103, 0.1, 3.1103, "Großbritannien", "The Royal Mint", "20 Pence");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "2 oz", 0.999, 62.2070, 2.0, 62.2070, "Großbritannien", "The Royal Mint", "5 GBP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "10 oz", 0.999, 311.0348, 10.0, 311.0348, "Großbritannien", "The Royal Mint", "10 GBP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "1 kg", 0.999, 1000.0, 32.1507, 1000.0, "Großbritannien", "The Royal Mint", "500 GBP");

        // Südafrika
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Südafrika: Krügerrand", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Südafrika", "Rand Refinery", "1 Rand");

        // Australien
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Kangaroo (Känguru)", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Australien", "The Perth Mint", "1 AUD");

        // Australien: Lunar Serie (Perth Mint)
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Lunar", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Australien", "The Perth Mint", "1 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Lunar", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Australien", "The Perth Mint", "50 Cents");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Lunar", "2 oz", 0.9999, 62.2070, 2.0, 62.2070, "Australien", "The Perth Mint", "2 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Lunar", "5 oz", 0.9999, 155.5174, 5.0, 155.5174, "Australien", "The Perth Mint", "8 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Lunar", "10 oz", 0.9999, 311.0348, 10.0, 311.0348, "Australien", "The Perth Mint", "10 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Lunar", "1 kg", 0.9999, 1000.0, 32.1507, 1000.0, "Australien", "The Perth Mint", "30 AUD");

        // Australien: Kookaburra
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Kookaburra", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Australien", "The Perth Mint", "1 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Kookaburra", "2 oz", 0.9999, 62.2070, 2.0, 62.2070, "Australien", "The Perth Mint", "2 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Kookaburra", "10 oz", 0.9999, 311.0348, 10.0, 311.0348, "Australien", "The Perth Mint", "10 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Kookaburra", "1 kg", 0.9999, 1000.0, 32.1507, 1000.0, "Australien", "The Perth Mint", "30 AUD");

        // Australien: Koala
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Koala", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Australien", "The Perth Mint", "1 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Koala", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Australien", "The Perth Mint", "50 Cents");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Koala", "10 oz", 0.9999, 311.0348, 10.0, 311.0348, "Australien", "The Perth Mint", "10 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Koala", "1 kg", 0.9999, 1000.0, 32.1507, 1000.0, "Australien", "The Perth Mint", "30 AUD");

        // Somalia
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Somalia: Elefant", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Somalia", "Bayerisches Hauptmünzamt", "100 SOS");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Somalia: Elefant", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Somalia", "Bayerisches Hauptmünzamt", "50 SOS");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Somalia: Elefant", "2 oz", 0.9999, 62.2070, 2.0, 62.2070, "Somalia", "Bayerisches Hauptmünzamt", "200 SOS");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Somalia: Elefant", "5 oz", 0.9999, 155.5174, 5.0, 155.5174, "Somalia", "Bayerisches Hauptmünzamt", "500 SOS");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Somalia: Elefant", "10 oz", 0.9999, 311.0348, 10.0, 311.0348, "Somalia", "Bayerisches Hauptmünzamt", "1000 SOS");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Somalia: Elefant", "1 kg", 0.9999, 1000.0, 32.1507, 1000.0, "Somalia", "Bayerisches Hauptmünzamt", "5000 SOS");

        // China: Panda (ab 2016 metrisch)
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "China: Panda", "30 g", 0.999, 30.0, 0.9645, 30.0, "China", "People's Bank of China", "10 CNY");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "China: Panda", "150 g", 0.999, 150.0, 4.8226, 150.0, "China", "People's Bank of China", "50 CNY");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "China: Panda", "1 kg", 0.999, 1000.0, 32.1507, 1000.0, "China", "People's Bank of China", "300 CNY");

        // China: Panda (bis 2015 in Unzen)
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "China: Panda", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "China", "People's Bank of China", "10 CNY");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "China: Panda", "5 oz", 0.999, 155.5174, 5.0, 155.5174, "China", "People's Bank of China", "50 CNY");

        // Armenien
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Armenien: Arche Noah", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Armenien", "Leipziger Edelmetallverarbeitung", "500 AMD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Armenien: Arche Noah", "1/2 oz", 0.9999, 15.5517, 0.5, 15.5517, "Armenien", "Leipziger Edelmetallverarbeitung", "250 AMD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Armenien: Arche Noah", "1/4 oz", 0.9999, 7.7759, 0.25, 7.7759, "Armenien", "Leipziger Edelmetallverarbeitung", "100 AMD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Armenien: Arche Noah", "5 oz", 0.9999, 155.5174, 5.0, 155.5174, "Armenien", "Leipziger Edelmetallverarbeitung", "2500 AMD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Armenien: Arche Noah", "10 oz", 0.9999, 311.0348, 10.0, 311.0348, "Armenien", "Leipziger Edelmetallverarbeitung", "5000 AMD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Armenien: Arche Noah", "1 kg", 0.9999, 1000.0, 32.1507, 1000.0, "Armenien", "Leipziger Edelmetallverarbeitung", "10000 AMD");

        // Mexiko
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1/2 oz", 0.999, 15.5517, 0.5, 15.5517, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1/4 oz", 0.999, 7.7759, 0.25, 7.7759, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1/10 oz", 0.999, 3.1103, 0.1, 3.1103, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1/20 oz", 0.999, 1.5552, 0.05, 1.5552, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Mexiko: Libertad", "2 oz", 0.999, 62.2070, 2.0, 62.2070, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Mexiko: Libertad", "5 oz", 0.999, 155.5174, 5.0, 155.5174, "Mexiko", "Casa de Moneda de México", null);
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Mexiko: Libertad", "1 kg", 0.999, 1000.0, 32.1507, 1000.0, "Mexiko", "Casa de Moneda de México", null);

        // Cook Islands
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Cook Islands", "Sunshine Minting", "1 CID");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "10 oz", 0.9999, 311.0348, 10.0, 311.0348, "Cook Islands", "Sunshine Minting", "10 CID");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "100 oz", 0.9999, 3110.3477, 100.0, 3110.3477, "Cook Islands", "Sunshine Minting", "100 CID");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "100 g", 0.9999, 100.0, 3.2151, 100.0, "Cook Islands", "Sunshine Minting", "2 CID");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "250 g", 0.9999, 250.0, 8.0377, 250.0, "Cook Islands", "Sunshine Minting", "5 CID");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "500 g", 0.9999, 500.0, 16.0754, 500.0, "Cook Islands", "Sunshine Minting", "15 CID");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "1 kg", 0.9999, 1000.0, 32.1507, 1000.0, "Cook Islands", "Sunshine Minting", "30 CID");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Cook Islands: Bounty", "5 kg", 0.9999, 5000.0, 160.7537, 5000.0, "Cook Islands", "Sunshine Minting", "150 CID");

        // Niue
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Niue: Athener Eule", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Niue", "Sunshine Minting", "2 NZD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Niue: Schildkröte (Turtle)", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Niue", "New Zealand Mint", "2 NZD");

        // Tschechien
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Tschechien: Czech Lion (Tschechischer Löwe)", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Tschechien", "Czech Mint", "2 NZD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Tschechien: Czech Lion (Tschechischer Löwe)", "2 oz", 0.999, 62.2070, 2.0, 62.2070, "Tschechien", "Czech Mint", "5 NZD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Tschechien: Czech Lion (Tschechischer Löwe)", "5 oz", 0.999, 155.5174, 5.0, 155.5174, "Tschechien", "Czech Mint", "10 NZD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Tschechien: Czech Lion (Tschechischer Löwe)", "10 oz", 0.999, 311.0348, 10.0, 311.0348, "Tschechien", "Czech Mint", "25 NZD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Tschechien: Czech Lion (Tschechischer Löwe)", "1 kg", 0.999, 1000.0, 32.1507, 1000.0, "Tschechien", "Czech Mint", "80 NZD");

        // Großbritannien
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: The Royal Arms", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Großbritannien", "The Royal Mint", "2 GBP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: The Royal Arms", "10 oz", 0.999, 311.0348, 10.0, 311.0348, "Großbritannien", "The Royal Mint", "10 GBP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: Queen's Beasts", "2 oz", 0.9999, 62.2070, 2.0, 62.2070, "Großbritannien", "The Royal Mint", "5 GBP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: Queen's Beasts", "10 oz", 0.9999, 311.0348, 10.0, 311.0348, "Großbritannien", "The Royal Mint", "10 GBP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: Queen's Beasts", "1 kg", 0.9999, 1000.0, 32.1507, 1000.0, "Großbritannien", "The Royal Mint", "500 GBP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: Tudor Beasts", "2 oz", 0.9999, 62.2070, 2.0, 62.2070, "Großbritannien", "The Royal Mint", "5 GBP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Großbritannien: Tudor Beasts", "10 oz", 0.9999, 311.0348, 10.0, 311.0348, "Großbritannien", "The Royal Mint", "10 GBP");

        // Ruanda
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Ruanda: African Ounce", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Ruanda", "B.H. Mayer", "50 RWF");

        // St. Helena
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "St. Helena: Spade Guinea", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "St. Helena", "The East India Company", "1 SHP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "St. Helena: Queen's Virtues", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "St. Helena", "The East India Company", "1 SHP");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "St. Helena: Münzbarren", "250 g", 0.999, 250.0, 8.0377, 250.0, "St. Helena", "The East India Company", "10 SHP");

        // Weitere moderne Silbermünzen
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Wedge-Tailed Eagle", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Australien", "The Perth Mint", "1 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Wedge-Tailed Eagle", "2 oz", 0.9999, 62.2070, 2.0, 62.2070, "Australien", "The Perth Mint", "2 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Wedge-Tailed Eagle", "10 oz", 0.9999, 311.0348, 10.0, 311.0348, "Australien", "The Perth Mint", "10 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Australien: Dragon (Rechteckmünze)", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Australien", "The Perth Mint", "1 AUD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Südafrika: Big Five", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Südafrika", "South African Mint", "5 Rand");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Deutschland: Germania", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Deutschland / Polen", "Germania Mint", "5 Mark");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Deutschland: Germania", "2 oz", 0.9999, 62.2070, 2.0, 62.2070, "Deutschland / Polen", "Germania Mint", "10 Mark");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.MODERN, "Tuvalu: Perth Mint", "1 oz", 0.9999, 31.1035, 1.0, 31.1035, "Tuvalu", "The Perth Mint", "1 TVD");

        // =======================================================
        // 2. Historische Silbermünzen, Kurantsilber & Euro-Silber
        // =======================================================

        // Österreich (Maria-Theresien-Taler 833.3er Silber)
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Österreich: Maria-Theresien-Taler", "1 Taler", 0.8333, 23.389, 0.7520, 28.067, "Österreich", "Münze Österreich", "1 Taler");

        // Deutschland (Kaiserreich 5 Mark 900er Silber)
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Deutschland: Kaiserreich (5 Mark)", "5 Mark", 0.900, 25.00, 0.8038, 27.778, "Deutschland", "Staatliche Münzen", "5 Mark"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$

        // Deutschland (Drittes Reich 5 Reichsmark Hindenburg 900er Silber)
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Deutschland: Drittes Reich (5 Reichsmark Hindenburg)", "5 Reichsmark", 0.900, 12.50, 0.4019, 13.889, "Deutschland", "Staatliche Münzen", "5 RM"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$

        // Deutschland (5 DM Silberadler BRD 1951-1974 625er Silber)
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Deutschland: BRD 5 DM Silberadler", "5 DM", 0.625, 7.00, 0.2251, 11.20, "Deutschland", "Deutsche Bundesbank", "5 DEM"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$

        // Deutschland (10 DM Gedenkmünzen BRD 1970-1997 625er Silber)
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Deutschland: BRD 10 DM Gedenkmünze (625er)", "10 DM", 0.625, 9.688, 0.3115, 15.50, "Deutschland", "Deutsche Bundesbank", "10 DEM"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$

        // Deutschland (10 DM Gedenkmünzen BRD 1998-2001 925er Sterlingsilber)
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Deutschland: BRD 10 DM Gedenkmünze (925er)", "10 DM", 0.925, 14.338, 0.4609, 15.50, "Deutschland", "Deutsche Bundesbank", "10 DEM"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$

        // Euro-Silbermünzen Deutschland
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Deutschland: Euro 10 Euro Gedenkmünze (925er)", "10 Euro (2002–2010)", 0.925, 16.65, 0.5353, 18.00, "Deutschland", "Deutsche Bundesbank", "10 EUR"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Deutschland: Euro 10 Euro Gedenkmünze (625er)", "10 Euro (2011–2015)", 0.625, 10.00, 0.3215, 16.00, "Deutschland", "Deutsche Bundesbank", "10 EUR"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Deutschland: Euro 20 Euro Gedenkmünze (925er)", "20 Euro (ab 2016)", 0.925, 16.65, 0.5353, 18.00, "Deutschland", "Deutsche Bundesbank", "20 EUR"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Deutschland: Euro 25 Euro Gedenkmünze (999er)", "25 Euro (Feinsilber)", 0.999, 17.982, 0.5781, 18.00, "Deutschland", "Deutsche Bundesbank", "25 EUR"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$

        // Euro-Silbermünzen Österreich
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Österreich: Euro 5 Euro Silbermünze (800er)", "5 Euro (2002–2011)", 0.800, 8.00, 0.2572, 10.00, "Österreich", "Münze Österreich", "5 EUR"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "Österreich: Euro 10 Euro Silbermünze (925er)", "10 Euro (Sterling)", 0.925, 16.00, 0.5144, 17.30, "Österreich", "Münze Österreich", "10 EUR"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$

        // USA (Morgan & Peace Dollar 900er Silber)
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "USA: Morgan Dollar", "1 Dollar", 0.900, 24.057, 0.7734, 26.73, "USA", "United States Mint", "1 USD");
        addCoin(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL, "USA: Peace Dollar", "1 Dollar", 0.900, 24.057, 0.7734, 26.73, "USA", "United States Mint", "1 USD");
    }

    @SuppressWarnings("nls")
    private static void initPlatinumCoins()
    {
        addCoin(PreciousMetal.PLATINUM, BullionCoinCategory.MODERN, "Kanada: Maple Leaf", "1 oz", 0.9995, 31.1035, 1.0, 31.1035, "Kanada", "Royal Canadian Mint", "50 CAD");
        addCoin(PreciousMetal.PLATINUM, BullionCoinCategory.MODERN, "Österreich: Wiener Philharmoniker", "1 oz", 0.9995, 31.1035, 1.0, 31.1035, "Österreich", "Münze Österreich", "100 EUR");
        addCoin(PreciousMetal.PLATINUM, BullionCoinCategory.MODERN, "Österreich: Wiener Philharmoniker", "1/25 oz", 0.9995, 1.2441, 0.04, 1.2441, "Österreich", "Münze Österreich", "4 EUR");
        addCoin(PreciousMetal.PLATINUM, BullionCoinCategory.MODERN, "USA: American Eagle", "1 oz", 0.9995, 31.1035, 1.0, 31.1035, "USA", "United States Mint", "100 USD");
        addCoin(PreciousMetal.PLATINUM, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "1 oz", 0.9995, 31.1035, 1.0, 31.1035, "Großbritannien", "The Royal Mint", "100 GBP");
        addCoin(PreciousMetal.PLATINUM, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "1/10 oz", 0.9995, 3.1103, 0.1, 3.1103, "Großbritannien", "The Royal Mint", "10 GBP");
        addCoin(PreciousMetal.PLATINUM, BullionCoinCategory.MODERN, "Australien: Platypus", "1 oz", 0.9995, 31.1035, 1.0, 31.1035, "Australien", "The Perth Mint", "100 AUD");
        addCoin(PreciousMetal.PLATINUM, BullionCoinCategory.MODERN, "Isle of Man: Noble", "1 oz", 0.9995, 31.1035, 1.0, 31.1035, "Isle of Man", "Pobjoy Mint", "1 Noble");
        addCoin(PreciousMetal.PLATINUM, BullionCoinCategory.MODERN, "China: Panda", "30 g", 0.999, 30.0, 0.9645, 30.0, "China", "People's Bank of China", "1000 CNY");
        addCoin(PreciousMetal.PLATINUM, BullionCoinCategory.MODERN, "China: Panda", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "China", "People's Bank of China", "100 CNY");
    }

    @SuppressWarnings("nls")
    private static void initPalladiumCoins()
    {
        addCoin(PreciousMetal.PALLADIUM, BullionCoinCategory.MODERN, "Kanada: Maple Leaf", "1 oz", 0.9995, 31.1035, 1.0, 31.1035, "Kanada", "Royal Canadian Mint", "50 CAD");
        addCoin(PreciousMetal.PALLADIUM, BullionCoinCategory.MODERN, "USA: American Eagle", "1 oz", 0.9995, 31.1035, 1.0, 31.1035, "USA", "United States Mint", "25 USD");
        addCoin(PreciousMetal.PALLADIUM, BullionCoinCategory.MODERN, "Großbritannien: Britannia", "1 oz", 0.9995, 31.1035, 1.0, 31.1035, "Großbritannien", "The Royal Mint", null);
        addCoin(PreciousMetal.PALLADIUM, BullionCoinCategory.MODERN, "Russland: Ballerina", "1 oz", 0.999, 31.1035, 1.0, 31.1035, "Russland", "Münze Moskau / St. Petersburg", "25 Rubel");
        addCoin(PreciousMetal.PALLADIUM, BullionCoinCategory.MODERN, "Russland: Ballerina", "1/2 oz", 0.999, 15.5517, 0.5, 15.5517, "Russland", "Münze Moskau / St. Petersburg", "10 Rubel");
        addCoin(PreciousMetal.PALLADIUM, BullionCoinCategory.MODERN, "Cook Islands: Emu", "1 oz", 0.9995, 31.1035, 1.0, 31.1035, "Cook Islands", "The Perth Mint", "50 CID");
    }

    @SuppressWarnings("nls")
    private static void initBars()
    {
        for (PreciousMetal metal : PreciousMetal.values())
        {
            // Gram bars
            addBar(metal, "1 g", 1.0, 1.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);
            addBar(metal, "2.5 g", 2.5, 2.5 / BullionUnit.TROY_OUNCE_IN_GRAMS);
            addBar(metal, "5 g", 5.0, 5.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);
            addBar(metal, "10 g", 10.0, 10.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);
            addBar(metal, "20 g", 20.0, 20.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);
            addBar(metal, "50 g", 50.0, 50.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);
            addBar(metal, "100 g", 100.0, 100.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);
            addBar(metal, "250 g", 250.0, 250.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);
            addBar(metal, "500 g", 500.0, 500.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);
            addBar(metal, "1 kg", 1000.0, 1000.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);

            // Troy Ounce bars
            addBar(metal, "1/10 oz", 3.1103, 0.1);
            addBar(metal, "1/4 oz", 7.7759, 0.25);
            addBar(metal, "1/2 oz", 15.5517, 0.5);
            addBar(metal, "1 oz", 31.1035, 1.0);
            addBar(metal, "2 oz", 62.2070, 2.0);
            addBar(metal, "5 oz", 155.5174, 5.0);
            addBar(metal, "10 oz", 311.0348, 10.0);
            addBar(metal, "100 oz", 3110.3477, 100.0);

            // CombiBar for Gold & Silver
            if (metal == PreciousMetal.GOLD || metal == PreciousMetal.SILVER)
            {
                addBar(metal, "CombiBar 50x1 g", 50.0, 50.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);
                addBar(metal, "CombiBar 100x1 g", 100.0, 100.0 / BullionUnit.TROY_OUNCE_IN_GRAMS);
            }
        }
    }
}
