package name.abuchen.portfolio.model.bullion;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.junit.Test;

import name.abuchen.portfolio.Messages;
import name.abuchen.portfolio.model.Classification;
import name.abuchen.portfolio.model.Client;
import name.abuchen.portfolio.model.Security;
import name.abuchen.portfolio.model.SecurityProperty;
import name.abuchen.portfolio.model.Taxonomy;
import name.abuchen.portfolio.model.TaxonomyTemplate;
import name.abuchen.portfolio.online.SecuritySearchProvider.ResultItem;
import name.abuchen.portfolio.online.SecurityType;
import name.abuchen.portfolio.online.impl.BullionQuoteFeed;
import name.abuchen.portfolio.online.impl.BullionSearchProvider;

public class BullionTest
{
    @Test
    public void testBullionUnitConversions()
    {
        assertThat(BullionUnit.TROY_OUNCE.toGrams(1.0), is(31.1034768));
        assertThat(BullionUnit.round(BullionUnit.GRAM.toTroyOunces(31.1034768), 4), is(1.0));
        assertThat(BullionUnit.KILOGRAM.toGrams(1.0), is(1000.0));
        assertThat(BullionUnit.round(BullionUnit.KILOGRAM.toTroyOunces(1.0), 4), is(32.1507));
    }

    @Test
    public void testPreciousMetals()
    {
        assertThat(PreciousMetal.GOLD.getChemicalSymbol(), is("Au")); //$NON-NLS-1$
        assertThat(PreciousMetal.GOLD.getYahooSpotTicker(), is("GC=F")); //$NON-NLS-1$
        assertThat(PreciousMetal.GOLD.getEurProxyTicker(), is("4GLD.DE")); //$NON-NLS-1$

        assertThat(PreciousMetal.SILVER.getChemicalSymbol(), is("Ag")); //$NON-NLS-1$
        assertThat(PreciousMetal.SILVER.getYahooSpotTicker(), is("SI=F")); //$NON-NLS-1$

        assertThat(PreciousMetal.PLATINUM.getChemicalSymbol(), is("Pt")); //$NON-NLS-1$
        assertThat(PreciousMetal.PLATINUM.getYahooSpotTicker(), is("PL=F")); //$NON-NLS-1$

        assertThat(PreciousMetal.PALLADIUM.getChemicalSymbol(), is("Pd")); //$NON-NLS-1$
        assertThat(PreciousMetal.PALLADIUM.getYahooSpotTicker(), is("PA=F")); //$NON-NLS-1$
    }

    @Test
    public void testCatalogCoinsForGold()
    {
        List<BullionItem> goldCoins = BullionCatalog.getCoins(PreciousMetal.GOLD);
        assertFalse(goldCoins.isEmpty());

        List<String> names = BullionCatalog.getCoinNames(PreciousMetal.GOLD);
        // Modern
        assertTrue(names.contains("Südafrika: Krügerrand")); //$NON-NLS-1$
        assertTrue(names.contains("Kanada: Maple Leaf")); //$NON-NLS-1$
        assertTrue(names.contains("Österreich: Wiener Philharmoniker")); //$NON-NLS-1$
        assertTrue(names.contains("USA: American Eagle")); //$NON-NLS-1$
        assertTrue(names.contains("USA: American Buffalo")); //$NON-NLS-1$
        assertTrue(names.contains("Großbritannien: Britannia")); //$NON-NLS-1$
        assertTrue(names.contains("Australien: Kangaroo (Känguru)")); //$NON-NLS-1$
        assertTrue(names.contains("China: Panda")); //$NON-NLS-1$
        assertTrue(names.contains("Somalia: Elefant")); //$NON-NLS-1$
        assertTrue(names.contains("Armenien: Arche Noah")); //$NON-NLS-1$
        assertTrue(names.contains("Mexiko: Libertad")); //$NON-NLS-1$
        assertTrue(names.contains("Australien: Lunar")); //$NON-NLS-1$

        // Historical
        assertTrue(names.contains("Deutschland: Kaiserreich - Preußen (Wilhelm II.)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Kaiserreich - Preußen (Wilhelm I.)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Kaiserreich - Preußen (Friedrich III.)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Kaiserreich - Bayern (Otto)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Kaiserreich - Hamburg (Wappen)")); //$NON-NLS-1$
        assertTrue(names.contains("Schweiz: Goldvreneli (Vreneli)")); //$NON-NLS-1$
        assertTrue(names.contains("Schweiz: Helvetia")); //$NON-NLS-1$
        assertTrue(names.contains("Frankreich: Marianne / Coq")); //$NON-NLS-1$
        assertTrue(names.contains("Frankreich: Napoleon III.")); //$NON-NLS-1$
        assertTrue(names.contains("Belgien: Léopold II.")); //$NON-NLS-1$
        assertTrue(names.contains("Italien: Umberto I.")); //$NON-NLS-1$
        assertTrue(names.contains("Großbritannien: Sovereign")); //$NON-NLS-1$
        assertTrue(names.contains("Österreich: Dukaten")); //$NON-NLS-1$
        assertTrue(names.contains("Österreich: Kronen")); //$NON-NLS-1$
        assertTrue(names.contains("Österreich: Gulden / Florin")); //$NON-NLS-1$
        assertTrue(names.contains("Österreich: Babenberger (1000 Schilling)")); //$NON-NLS-1$
        assertTrue(names.contains("USA: $20 Double Eagle")); //$NON-NLS-1$
        assertTrue(names.contains("Mexiko: Centenario (50 Pesos)")); //$NON-NLS-1$
        assertTrue(names.contains("Russland: Nikolaus II.")); //$NON-NLS-1$
        assertTrue(names.contains("Russland: Tscherwonez (Sämann)")); //$NON-NLS-1$
        assertTrue(names.contains("Niederlande: 10 Gulden Wilhelmina")); //$NON-NLS-1$

        BullionItem krueger1oz = BullionCatalog.getCoin(PreciousMetal.GOLD, "Südafrika: Krügerrand", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(krueger1oz, notNullValue());
        assertThat(krueger1oz.getCoinCategory(), is(BullionCoinCategory.MODERN));
        assertThat(krueger1oz.getFineWeightOunce(), is(1.0));
        assertThat(krueger1oz.getPurity(), is(0.9167));
        assertThat(krueger1oz.getGrossWeightGram(), is(33.93));

        // Test Vreneli fine weight: 5.807 g / 0.1867 oz
        BullionItem vreneli20 = BullionCatalog.getCoin(PreciousMetal.GOLD, "Schweiz: Goldvreneli (Vreneli)", "20 Franken"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(vreneli20, notNullValue());
        assertThat(vreneli20.getCoinCategory(), is(BullionCoinCategory.HISTORICAL));
        assertThat(vreneli20.getFineWeightGram(), is(5.807));
        assertThat(vreneli20.getFineWeightOunce(), is(0.1867));
        assertThat(vreneli20.getGrossWeightGram(), is(6.452));

        // Test Kaiserreich 20 Mark: 7.168 g / 0.2305 oz
        BullionItem wilhelm20 = BullionCatalog.getCoin(PreciousMetal.GOLD, "Deutschland: Kaiserreich - Preußen (Wilhelm II.)", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(wilhelm20, notNullValue());
        assertThat(wilhelm20.getCoinCategory(), is(BullionCoinCategory.HISTORICAL));
        assertThat(wilhelm20.getFineWeightGram(), is(7.168));
        assertThat(wilhelm20.getFineWeightOunce(), is(0.2305));
        assertThat(wilhelm20.getGrossWeightGram(), is(7.965));
    }

    @Test
    public void testCatalogCoinsForSilver()
    {
        List<BullionItem> silverCoins = BullionCatalog.getCoins(PreciousMetal.SILVER);
        assertFalse(silverCoins.isEmpty());

        List<String> names = BullionCatalog.getCoinNames(PreciousMetal.SILVER);
        // Modern
        assertTrue(names.contains("Kanada: Maple Leaf")); //$NON-NLS-1$
        assertTrue(names.contains("Österreich: Wiener Philharmoniker")); //$NON-NLS-1$
        assertTrue(names.contains("USA: American Eagle")); //$NON-NLS-1$
        assertTrue(names.contains("Großbritannien: Britannia")); //$NON-NLS-1$
        assertTrue(names.contains("Südafrika: Krügerrand")); //$NON-NLS-1$
        assertTrue(names.contains("Australien: Kangaroo (Känguru)")); //$NON-NLS-1$
        assertTrue(names.contains("Australien: Lunar")); //$NON-NLS-1$
        assertTrue(names.contains("Australien: Kookaburra")); //$NON-NLS-1$
        assertTrue(names.contains("Australien: Koala")); //$NON-NLS-1$
        assertTrue(names.contains("Somalia: Elefant")); //$NON-NLS-1$
        assertTrue(names.contains("China: Panda")); //$NON-NLS-1$
        assertTrue(names.contains("Armenien: Arche Noah")); //$NON-NLS-1$
        assertTrue(names.contains("Mexiko: Libertad")); //$NON-NLS-1$
        assertTrue(names.contains("Cook Islands: Bounty")); //$NON-NLS-1$
        assertTrue(names.contains("Niue: Athener Eule")); //$NON-NLS-1$
        assertTrue(names.contains("Niue: Schildkröte (Turtle)")); //$NON-NLS-1$
        assertTrue(names.contains("Tschechien: Czech Lion (Tschechischer Löwe)")); //$NON-NLS-1$
        assertTrue(names.contains("Großbritannien: The Royal Arms")); //$NON-NLS-1$
        assertTrue(names.contains("Großbritannien: Queen's Beasts")); //$NON-NLS-1$
        assertTrue(names.contains("Großbritannien: Tudor Beasts")); //$NON-NLS-1$
        assertTrue(names.contains("Ruanda: African Ounce")); //$NON-NLS-1$
        assertTrue(names.contains("St. Helena: Spade Guinea")); //$NON-NLS-1$
        assertTrue(names.contains("Australien: Wedge-Tailed Eagle")); //$NON-NLS-1$
        assertTrue(names.contains("Australien: Dragon (Rechteckmünze)")); //$NON-NLS-1$
        assertTrue(names.contains("Südafrika: Big Five")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Germania")); //$NON-NLS-1$
        assertTrue(names.contains("Tuvalu: Perth Mint")); //$NON-NLS-1$

        // Historical
        assertTrue(names.contains("Österreich: Maria-Theresien-Taler")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Kaiserreich (5 Mark)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Drittes Reich (5 Reichsmark Hindenburg)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: BRD 5 DM Silberadler")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: BRD 10 DM Gedenkmünze (625er)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: BRD 10 DM Gedenkmünze (925er)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Euro 10 Euro Gedenkmünze (925er)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Euro 10 Euro Gedenkmünze (625er)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Euro 20 Euro Gedenkmünze (925er)")); //$NON-NLS-1$
        assertTrue(names.contains("Deutschland: Euro 25 Euro Gedenkmünze (999er)")); //$NON-NLS-1$
        assertTrue(names.contains("Österreich: Euro 5 Euro Silbermünze (800er)")); //$NON-NLS-1$
        assertTrue(names.contains("Österreich: Euro 10 Euro Silbermünze (925er)")); //$NON-NLS-1$
        assertTrue(names.contains("USA: Morgan Dollar")); //$NON-NLS-1$
        assertTrue(names.contains("USA: Peace Dollar")); //$NON-NLS-1$

        // Test Maria-Theresien-Taler: 23.389 g fine silver / 0.7520 oz
        BullionItem mtt = BullionCatalog.getCoin(PreciousMetal.SILVER, "Österreich: Maria-Theresien-Taler", "1 Taler"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(mtt, notNullValue());
        assertThat(mtt.getCoinCategory(), is(BullionCoinCategory.HISTORICAL));
        assertThat(mtt.getFineWeightGram(), is(23.389));
        assertThat(mtt.getFineWeightOunce(), is(0.7520));
        assertThat(mtt.getGrossWeightGram(), is(28.067));

        // Test German 10 Euro 925er
        BullionItem eur10 = BullionCatalog.getCoin(PreciousMetal.SILVER, "Deutschland: Euro 10 Euro Gedenkmünze (925er)", "10 Euro (2002–2010)"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(eur10, notNullValue());
        assertThat(eur10.getFineWeightGram(), is(16.65));
        assertThat(eur10.getPurity(), is(0.925));

        // Test Austrian 5 Euro 800er
        BullionItem aut5 = BullionCatalog.getCoin(PreciousMetal.SILVER, "Österreich: Euro 5 Euro Silbermünze (800er)", "5 Euro (2002–2011)"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(aut5, notNullValue());
        assertThat(aut5.getFineWeightGram(), is(8.0));
        assertThat(aut5.getPurity(), is(0.800));

        // Test Silver Australian Lunar 1 oz
        BullionItem silverLunar1oz = BullionCatalog.getCoin(PreciousMetal.SILVER, "Australien: Lunar", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(silverLunar1oz, notNullValue());
        assertThat(silverLunar1oz.getCoinCategory(), is(BullionCoinCategory.MODERN));
        assertThat(silverLunar1oz.getFineWeightOunce(), is(1.0));
        assertThat(silverLunar1oz.getPurity(), is(0.9999));

        // Test Niue Athener Eule 1 oz
        BullionItem eule1oz = BullionCatalog.getCoin(PreciousMetal.SILVER, "Niue: Athener Eule", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(eule1oz, notNullValue());
        assertThat(eule1oz.getFineWeightOunce(), is(1.0));
        assertThat(eule1oz.getPurity(), is(0.999));
    }

    @Test
    public void testCoinCategoriesFiltering()
    {
        List<BullionItem> modernGold = BullionCatalog.getCoins(PreciousMetal.GOLD, BullionCoinCategory.MODERN);
        List<BullionItem> historicalGold = BullionCatalog.getCoins(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL);

        assertFalse(modernGold.isEmpty());
        assertFalse(historicalGold.isEmpty());

        List<String> modernNames = BullionCatalog.getCoinNames(PreciousMetal.GOLD, BullionCoinCategory.MODERN);
        List<String> historicalNames = BullionCatalog.getCoinNames(PreciousMetal.GOLD, BullionCoinCategory.HISTORICAL);

        assertTrue(modernNames.contains("Südafrika: Krügerrand")); //$NON-NLS-1$
        assertTrue(modernNames.contains("Kanada: Maple Leaf")); //$NON-NLS-1$
        assertFalse(modernNames.contains("Deutschland: Kaiserreich - Preußen (Wilhelm II.)")); //$NON-NLS-1$
        assertFalse(modernNames.contains("Schweiz: Goldvreneli (Vreneli)")); //$NON-NLS-1$

        assertTrue(historicalNames.contains("Deutschland: Kaiserreich - Preußen (Wilhelm II.)")); //$NON-NLS-1$
        assertTrue(historicalNames.contains("Schweiz: Goldvreneli (Vreneli)")); //$NON-NLS-1$
        assertFalse(historicalNames.contains("Südafrika: Krügerrand")); //$NON-NLS-1$
        assertFalse(historicalNames.contains("Kanada: Maple Leaf")); //$NON-NLS-1$

        // Silver filtering
        List<String> modernSilver = BullionCatalog.getCoinNames(PreciousMetal.SILVER, BullionCoinCategory.MODERN);
        List<String> historicalSilver = BullionCatalog.getCoinNames(PreciousMetal.SILVER, BullionCoinCategory.HISTORICAL);

        assertTrue(modernSilver.contains("Kanada: Maple Leaf")); //$NON-NLS-1$
        assertFalse(modernSilver.contains("Österreich: Maria-Theresien-Taler")); //$NON-NLS-1$

        assertTrue(historicalSilver.contains("Österreich: Maria-Theresien-Taler")); //$NON-NLS-1$
        assertTrue(historicalSilver.contains("Deutschland: BRD 5 DM Silberadler")); //$NON-NLS-1$
        assertTrue(historicalSilver.contains("Deutschland: Euro 10 Euro Gedenkmünze (925er)")); //$NON-NLS-1$
        assertFalse(historicalSilver.contains("Kanada: Maple Leaf")); //$NON-NLS-1$
    }

    @Test
    public void testCatalogCoinsForPlatinumAndPalladium()
    {
        List<BullionItem> ptCoins = BullionCatalog.getCoins(PreciousMetal.PLATINUM);
        assertFalse(ptCoins.isEmpty());
        List<String> ptNames = BullionCatalog.getCoinNames(PreciousMetal.PLATINUM);
        assertTrue(ptNames.contains("Kanada: Maple Leaf")); //$NON-NLS-1$
        assertTrue(ptNames.contains("Österreich: Wiener Philharmoniker")); //$NON-NLS-1$
        assertTrue(ptNames.contains("USA: American Eagle")); //$NON-NLS-1$
        assertTrue(ptNames.contains("Isle of Man: Noble")); //$NON-NLS-1$

        List<BullionItem> pdCoins = BullionCatalog.getCoins(PreciousMetal.PALLADIUM);
        assertFalse(pdCoins.isEmpty());
        List<String> pdNames = BullionCatalog.getCoinNames(PreciousMetal.PALLADIUM);
        assertTrue(pdNames.contains("Kanada: Maple Leaf")); //$NON-NLS-1$
        assertTrue(pdNames.contains("USA: American Eagle")); //$NON-NLS-1$
        assertTrue(pdNames.contains("Russland: Ballerina")); //$NON-NLS-1$
    }

    @Test
    public void testCatalogBars()
    {
        for (PreciousMetal metal : PreciousMetal.values())
        {
            List<BullionItem> bars = BullionCatalog.getBars(metal);
            assertFalse(bars.isEmpty());

            BullionItem bar100g = BullionCatalog.getBar(metal, "100 g"); //$NON-NLS-1$
            assertThat(bar100g, notNullValue());
            assertThat(bar100g.getFineWeightGram(), is(100.0));

            BullionItem bar1oz = BullionCatalog.getBar(metal, "1 oz"); //$NON-NLS-1$
            assertThat(bar1oz, notNullValue());
            assertThat(bar1oz.getFineWeightOunce(), is(1.0));
        }
    }

    @Test
    public void testCustomBullionCreation()
    {
        BullionItem custom = BullionCatalog.createCustom(PreciousMetal.GOLD, 50.0, BullionUnit.GRAM, 0.9999);
        assertThat(custom.getType(), is(BullionType.CUSTOM));
        assertThat(custom.getFineWeightGram(), is(49.995));
        assertTrue(custom.getFineWeightOunce() > 1.6);
    }

    @Test
    public void testCatalogSearch()
    {
        List<BullionItem> results = BullionCatalog.search("Krügerrand"); //$NON-NLS-1$
        assertFalse(results.isEmpty());
        for (BullionItem item : results)
            assertTrue(item.getFullName().contains("Krügerrand")); //$NON-NLS-1$

        List<BullionItem> maples = BullionCatalog.search("Maple Leaf"); //$NON-NLS-1$
        assertTrue(maples.size() >= 5);

        List<BullionItem> wilhelm = BullionCatalog.search("Wilhelm"); //$NON-NLS-1$
        assertFalse(wilhelm.isEmpty());
        for (BullionItem item : wilhelm)
            assertTrue(item.getFullName().contains("Wilhelm")); //$NON-NLS-1$
    }

    @Test
    public void testCreateSecurity()
    {
        Client client = new Client();
        BullionItem krueger1oz = BullionCatalog.getCoin(PreciousMetal.GOLD, "Südafrika: Krügerrand", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$

        Security sec = krueger1oz.createSecurity(client, BullionPricingOption.BULLION_FEED, null);
        assertThat(sec.getName(), is("Südafrika: Krügerrand 1 oz")); //$NON-NLS-1$
        assertThat(sec.getFeed(), is("BULLION")); //$NON-NLS-1$
        assertThat(sec.getTickerSymbol(), is("GC=F")); //$NON-NLS-1$
        assertThat(sec.getPropertyValue(SecurityProperty.Type.FEED, "bullion-weight-oz").orElse(null), is("1.0")); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(sec.getPropertyValue(SecurityProperty.Type.FEED, "bullion-metal").orElse(null), is("GOLD")); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(sec.getPropertyValue(SecurityProperty.Type.FEED, "bullion-coin-category").orElse(null), is("MODERN")); //$NON-NLS-1$ //$NON-NLS-2$
        assertTrue(sec.getNote().contains("Krügerrand") || sec.getNote().contains("Gold")); //$NON-NLS-1$ //$NON-NLS-2$

        BullionItem wilhelm = BullionCatalog.getCoin(PreciousMetal.GOLD, "Deutschland: Kaiserreich - Preußen (Wilhelm II.)", "20 Mark"); //$NON-NLS-1$ //$NON-NLS-2$
        Security secWilhelm = wilhelm.createSecurity(client, BullionPricingOption.BULLION_FEED, null);
        assertThat(secWilhelm.getPropertyValue(SecurityProperty.Type.FEED, "bullion-coin-category").orElse(null), is("HISTORICAL")); //$NON-NLS-1$ //$NON-NLS-2$
    }

    @Test
    public void testCookIslandsDenominations()
    {
        List<String> silverCookDenoms = BullionCatalog.getDenominationsForCoin(PreciousMetal.SILVER, "Cook Islands: Bounty"); //$NON-NLS-1$
        assertTrue(silverCookDenoms.contains("100 g")); //$NON-NLS-1$
        assertTrue(silverCookDenoms.contains("250 g")); //$NON-NLS-1$
        assertTrue(silverCookDenoms.contains("500 g")); //$NON-NLS-1$
        assertTrue(silverCookDenoms.contains("1 kg")); //$NON-NLS-1$
        assertTrue(silverCookDenoms.contains("5 kg")); //$NON-NLS-1$
        assertTrue(silverCookDenoms.contains("1 oz")); //$NON-NLS-1$
        assertTrue(silverCookDenoms.contains("10 oz")); //$NON-NLS-1$
        assertTrue(silverCookDenoms.contains("100 oz")); //$NON-NLS-1$

        BullionItem silver5kg = BullionCatalog.getCoin(PreciousMetal.SILVER, "Cook Islands: Bounty", "5 kg"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(silver5kg, notNullValue());
        assertThat(silver5kg.getFineWeightGram(), is(5000.0));

        List<String> goldCookDenoms = BullionCatalog.getDenominationsForCoin(PreciousMetal.GOLD, "Cook Islands: Bounty"); //$NON-NLS-1$
        assertTrue(goldCookDenoms.contains("1 g")); //$NON-NLS-1$
        assertTrue(goldCookDenoms.contains("1 oz")); //$NON-NLS-1$
        assertTrue(goldCookDenoms.contains("100 g")); //$NON-NLS-1$
        assertTrue(goldCookDenoms.contains("1 kg")); //$NON-NLS-1$
    }

    @Test
    public void testSeriesMotifs()
    {
        List<String> lunarMotifs = BullionCatalog.getSeriesMotifsForCoin("Australien: Lunar"); //$NON-NLS-1$
        assertFalse(lunarMotifs.isEmpty());
        assertTrue(lunarMotifs.stream().anyMatch(m -> m.contains("Drache"))); //$NON-NLS-1$
        assertTrue(lunarMotifs.stream().anyMatch(m -> m.contains("Lunar III"))); //$NON-NLS-1$

        List<String> pandaMotifs = BullionCatalog.getSeriesMotifsForCoin("China: Panda"); //$NON-NLS-1$
        assertFalse(pandaMotifs.isEmpty());

        List<String> elephantMotifs = BullionCatalog.getSeriesMotifsForCoin("Somalia: Elefant"); //$NON-NLS-1$
        assertFalse(elephantMotifs.isEmpty());

        List<String> kookaburraMotifs = BullionCatalog.getSeriesMotifsForCoin("Australien: Kookaburra"); //$NON-NLS-1$
        assertFalse(kookaburraMotifs.isEmpty());

        List<String> qbMotifs = BullionCatalog.getSeriesMotifsForCoin("Großbritannien: Queen's Beasts"); //$NON-NLS-1$
        assertFalse(qbMotifs.isEmpty());
        assertTrue(qbMotifs.stream().anyMatch(m -> m.contains("Lion of England"))); //$NON-NLS-1$

        List<String> tbMotifs = BullionCatalog.getSeriesMotifsForCoin("Großbritannien: Tudor Beasts"); //$NON-NLS-1$
        assertFalse(tbMotifs.isEmpty());

        List<String> ruandaMotifs = BullionCatalog.getSeriesMotifsForCoin("Ruanda: African Ounce"); //$NON-NLS-1$
        assertFalse(ruandaMotifs.isEmpty());

        List<String> bigFiveMotifs = BullionCatalog.getSeriesMotifsForCoin("Südafrika: Big Five"); //$NON-NLS-1$
        assertFalse(bigFiveMotifs.isEmpty());

        List<String> emptyMotifs = BullionCatalog.getSeriesMotifsForCoin("Südafrika: Krügerrand"); //$NON-NLS-1$
        assertTrue(emptyMotifs.isEmpty());
    }

    @Test
    public void testCreateSecurityWithSeriesMotif()
    {
        Client client = new Client();
        BullionItem lunar1oz = BullionCatalog.getCoin(PreciousMetal.GOLD, "Australien: Lunar", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(lunar1oz, notNullValue());

        Security sec = lunar1oz.createSecurity(client, BullionPricingOption.BULLION_FEED, "EUR", "2024 - Drache (Lunar III)"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(sec.getName(), is("Australien: Lunar 1 oz (2024 - Drache (Lunar III))")); //$NON-NLS-1$
        assertThat(sec.getPropertyValue(SecurityProperty.Type.FEED, "bullion-series-motif").orElse(null), is("2024 - Drache (Lunar III)")); //$NON-NLS-1$ //$NON-NLS-2$
        assertTrue(sec.getNote().contains("2024 - Drache (Lunar III)")); //$NON-NLS-1$

        // Also test creating silver coin with series motif
        BullionItem silverLunar = BullionCatalog.getCoin(PreciousMetal.SILVER, "Australien: Lunar", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$
        Security secSilver = silverLunar.createSecurity(client, BullionPricingOption.BULLION_FEED, "EUR", "2024 - Drache (Lunar III)"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(secSilver.getName(), is("Australien: Lunar 1 oz (2024 - Drache (Lunar III))")); //$NON-NLS-1$
        assertThat(secSilver.getPropertyValue(SecurityProperty.Type.FEED, BullionQuoteFeed.PROPERTY_METAL).orElse(null), is("SILVER")); //$NON-NLS-1$ //$NON-NLS-2$
    }

    @Test
    public void testPreciousMetalOfTicker()
    {
        assertThat(PreciousMetal.ofTicker("GC=F"), is(PreciousMetal.GOLD)); //$NON-NLS-1$
        assertThat(PreciousMetal.ofTicker("GOLD"), is(PreciousMetal.GOLD)); //$NON-NLS-1$
        assertThat(PreciousMetal.ofTicker("SI=F"), is(PreciousMetal.SILVER)); //$NON-NLS-1$
        assertThat(PreciousMetal.ofTicker("SILVER"), is(PreciousMetal.SILVER)); //$NON-NLS-1$
        assertThat(PreciousMetal.ofTicker("PL=F"), is(PreciousMetal.PLATINUM)); //$NON-NLS-1$
        assertThat(PreciousMetal.ofTicker("PA=F"), is(PreciousMetal.PALLADIUM)); //$NON-NLS-1$
    }

    @Test
    public void testBullionQuoteFeedWeightFactorAndExchanges()
    {
        BullionQuoteFeed feed = new BullionQuoteFeed();
        Security sec = new Security();
        assertThat(feed.getWeightFactor(sec), is(1.0));

        sec.setPropertyValue(SecurityProperty.Type.FEED, BullionQuoteFeed.PROPERTY_WEIGHT_OZ, "0.5"); //$NON-NLS-1$
        assertThat(feed.getWeightFactor(sec), is(0.5));

        sec.setPropertyValue(SecurityProperty.Type.FEED, BullionQuoteFeed.PROPERTY_METAL, "SILVER"); //$NON-NLS-1$
        assertThat(feed.getYahooTickerForSecurity(sec), is("SI=F")); //$NON-NLS-1$

        sec.setTickerSymbol("GC=F"); //$NON-NLS-1$
        assertThat(feed.getYahooTickerForSecurity(sec), is("GC=F")); //$NON-NLS-1$

        var exchanges = feed.getExchanges(sec, null);
        assertThat(exchanges.size(), is(4));
        assertThat(exchanges.get(0).getId(), is("GC=F")); //$NON-NLS-1$
        assertTrue(exchanges.get(0).getName().contains("COMEX")); //$NON-NLS-1$
        assertThat(exchanges.get(1).getId(), is("SI=F")); //$NON-NLS-1$
        assertTrue(exchanges.get(1).getName().contains("COMEX")); //$NON-NLS-1$
    }

    @Test
    public void testBullionSearchProvider() throws IOException
    {
        BullionSearchProvider provider = new BullionSearchProvider();
        List<ResultItem> results = provider.search("Krügerrand"); //$NON-NLS-1$
        assertFalse(results.isEmpty());
        ResultItem first = results.get(0);
        assertTrue(first.getName().contains("Krügerrand")); //$NON-NLS-1$
        assertThat(first.getSource(), is("Bullion")); //$NON-NLS-1$
        assertThat(first.getFeedId(), is("BULLION")); //$NON-NLS-1$
    }

    @Test
    public void testAvailableYearsAndSpecifications()
    {
        // 1. Available years
        List<String> kruegerYears = BullionCatalog.getAvailableYearsOrMotifs("Südafrika: Krügerrand"); //$NON-NLS-1$
        assertFalse(kruegerYears.isEmpty());
        assertTrue(kruegerYears.contains("2017 (50 Jahre Jubiläum)")); //$NON-NLS-1$
        assertTrue(kruegerYears.contains("1967–1969 (Erstjahrgänge)")); //$NON-NLS-1$

        List<String> vreneliYears = BullionCatalog.getAvailableYearsOrMotifs("Schweiz: 20 Franken Vreneli"); //$NON-NLS-1$
        assertFalse(vreneliYears.isEmpty());
        assertTrue(vreneliYears.contains("1926 (seltenster regulärer Jahrgang!)")); //$NON-NLS-1$
        assertTrue(vreneliYears.contains("1935 LB (Nachprägung 1945–1947)")); //$NON-NLS-1$

        List<String> brd5dmYears = BullionCatalog.getAvailableYearsOrMotifs("Deutschland: BRD 5 DM Silberadler"); //$NON-NLS-1$
        assertFalse(brd5dmYears.isEmpty());
        assertTrue(brd5dmYears.contains("1958 J (Seltenste Kursmünze der BRD!)")); //$NON-NLS-1$

        // 2. Specifications with specific year
        BullionCoinSpecification vreneli1926Spec = BullionCatalog.getSpecification("Schweiz: 20 Franken Vreneli", "20 Franken", "1926 (seltenster regulärer Jahrgang!)"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        assertThat(vreneli1926Spec, notNullValue());
        assertTrue(vreneli1926Spec.getMintage().contains("50.000")); //$NON-NLS-1$
        assertTrue(vreneli1926Spec.getInfo().contains("seltenste")); //$NON-NLS-1$

        BullionCoinSpecification brd1958Spec = BullionCatalog.getSpecification("Deutschland: BRD 5 DM Silberadler", "5 DM", "1958 J (Seltenste Kursmünze der BRD!)"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        assertThat(brd1958Spec, notNullValue());
        assertTrue(brd1958Spec.getMintage().contains("60.000")); //$NON-NLS-1$
        assertTrue(brd1958Spec.getMintage().contains("Hamburg")); //$NON-NLS-1$

        // 3. General specifications without specific year
        BullionCoinSpecification mapleGeneral = BullionCatalog.getSpecification("Kanada: Maple Leaf", "1 oz", null); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(mapleGeneral, notNullValue());
        assertTrue(mapleGeneral.getInfo().contains("999,9") || mapleGeneral.getInfo().contains("Royal Canadian Mint")); //$NON-NLS-1$ //$NON-NLS-2$
    }

    @Test
    public void testCreateSecurityWithSpecification()
    {
        Client client = new Client();
        BullionItem vreneli = BullionCatalog.getCoin(PreciousMetal.GOLD, "Schweiz: Goldvreneli (Vreneli)", "20 Franken"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(vreneli, notNullValue());

        Security sec = vreneli.createSecurity(client, BullionPricingOption.BULLION_FEED, "CHF", "1926 (seltenster regulärer Jahrgang!)"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(sec.getPropertyValue(SecurityProperty.Type.FEED, "bullion-mintage").orElse(null), is("50.000 Stk. (seltenster regulärer Jahrgang)")); //$NON-NLS-1$ //$NON-NLS-2$
        assertTrue(sec.getPropertyValue(SecurityProperty.Type.FEED, "bullion-info").orElse("").contains("Vreneli")); //$NON-NLS-1$ //$NON-NLS-2$
        assertTrue(sec.getNote().contains("50.000")); //$NON-NLS-1$
        assertTrue(sec.getNote().contains("Auflage")); //$NON-NLS-1$
    }

    @Test
    public void testBullionTaxonomyTemplates()
    {
        // 1. security-type taxonomy template contains Bullion and children
        TaxonomyTemplate secTypeTemplate = TaxonomyTemplate.byId("security-type"); //$NON-NLS-1$
        assertThat(secTypeTemplate, notNullValue());
        Taxonomy secTypeTaxonomy = secTypeTemplate.buildOriginal();
        Classification bullionTypeClass = secTypeTaxonomy.getClassificationById("Bullion"); //$NON-NLS-1$
        assertThat(bullionTypeClass, notNullValue());
        assertThat(bullionTypeClass.getName(), is("Bullion")); //$NON-NLS-1$
        assertThat(bullionTypeClass.getChildren().size(), is(2));
        assertThat(secTypeTaxonomy.getClassificationById("BullionCoin"), notNullValue()); //$NON-NLS-1$
        assertThat(secTypeTaxonomy.getClassificationById("BullionBar"), notNullValue()); //$NON-NLS-1$

        // 2. assetclasses taxonomy template contains BULLION and children
        TaxonomyTemplate assetClassTemplate = TaxonomyTemplate.byId("assetclasses"); //$NON-NLS-1$
        assertThat(assetClassTemplate, notNullValue());
        Taxonomy assetTaxonomy = assetClassTemplate.buildOriginal();
        Classification bullionAssetClass = assetTaxonomy.getClassificationById("BULLION"); //$NON-NLS-1$
        assertThat(bullionAssetClass, notNullValue());
        assertTrue(bullionAssetClass.getName().contains("Bullion")); //$NON-NLS-1$
        assertThat(bullionAssetClass.getChildren().size(), is(4));
        assertThat(assetTaxonomy.getClassificationById("BULLION_GOLD"), notNullValue()); //$NON-NLS-1$
        assertThat(assetTaxonomy.getClassificationById("BULLION_SILVER"), notNullValue()); //$NON-NLS-1$
        assertThat(assetTaxonomy.getClassificationById("BULLION_PLATINUM"), notNullValue()); //$NON-NLS-1$
        assertThat(assetTaxonomy.getClassificationById("BULLION_PALLADIUM"), notNullValue()); //$NON-NLS-1$
    }

    @Test
    public void testAutoAssignTaxonomiesOnCreateSecurity()
    {
        Client client = new Client();
        Taxonomy secTypeTaxonomy = TaxonomyTemplate.byId("security-type").build(); //$NON-NLS-1$
        client.addTaxonomy(secTypeTaxonomy);
        Taxonomy assetTaxonomy = TaxonomyTemplate.byId("assetclasses").build(); //$NON-NLS-1$
        client.addTaxonomy(assetTaxonomy);

        // Gold coin
        BullionItem krueger = BullionCatalog.getCoin(PreciousMetal.GOLD, "Südafrika: Krügerrand", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$
        Security sec = krueger.createSecurity(client, BullionPricingOption.BULLION_FEED, "EUR"); //$NON-NLS-1$

        List<Classification> secTypeClasses = secTypeTaxonomy.getClassifications(sec);
        assertThat(secTypeClasses.size(), is(1));
        assertThat(secTypeClasses.get(0).getKey(), is("BullionCoin")); //$NON-NLS-1$

        List<Classification> assetClasses = assetTaxonomy.getClassifications(sec);
        assertThat(assetClasses.size(), is(1));
        assertThat(assetClasses.get(0).getKey(), is("BULLION_GOLD")); //$NON-NLS-1$

        // Silver bar
        BullionItem silverBar = BullionCatalog.getBar(PreciousMetal.SILVER, "1 kg"); //$NON-NLS-1$
        Security secBar = silverBar.createSecurity(client, BullionPricingOption.BULLION_FEED, "EUR"); //$NON-NLS-1$

        List<Classification> barTypeClasses = secTypeTaxonomy.getClassifications(secBar);
        assertThat(barTypeClasses.size(), is(1));
        assertThat(barTypeClasses.get(0).getKey(), is("BullionBar")); //$NON-NLS-1$

        List<Classification> barAssetClasses = assetTaxonomy.getClassifications(secBar);
        assertThat(barAssetClasses.size(), is(1));
        assertThat(barAssetClasses.get(0).getKey(), is("BULLION_SILVER")); //$NON-NLS-1$
    }

    @Test
    public void testUpgradeModelInitializesTaxonomiesForBullionClient()
    {
        Client client = new Client();
        BullionItem krueger = BullionCatalog.getCoin(PreciousMetal.GOLD, "Südafrika: Krügerrand", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$
        Security sec = krueger.createSecurity(null, BullionPricingOption.BULLION_FEED, "EUR"); //$NON-NLS-1$
        client.addSecurity(sec);

        assertThat(client.getTaxonomies().size(), is(0));

        // When upgraded via ClientFactory
        name.abuchen.portfolio.model.ClientFactory.upgradeModel(client);

        assertThat(client.getTaxonomies().size(), is(2));
        Taxonomy assetTax = client.getTaxonomies().stream().filter(t -> "assetclasses".equals(t.getRoot().getKey())).findFirst().orElse(null); //$NON-NLS-1$
        assertThat(assetTax, notNullValue());
        List<Classification> classes = assetTax.getClassifications(sec);
        assertThat(classes.size(), is(1));
        assertThat(classes.get(0).getKey(), is("BULLION_GOLD")); //$NON-NLS-1$
    }

    @Test
    public void testSecurityTypeConversion()
    {
        assertThat(SecurityType.convertType("bullion"), is(Messages.LabelBullion)); //$NON-NLS-1$
        assertThat(SecurityType.convertType("BULLION"), is(Messages.LabelBullion)); //$NON-NLS-1$
    }

    @Test
    public void testChinaPandaTransition()
    {
        // 1. Both metric (2016+) and ounce (pre-2016) exist in catalog
        BullionItem gold30g = BullionCatalog.getCoin(PreciousMetal.GOLD, "China: Panda", "30 g"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(gold30g, notNullValue());
        assertThat(gold30g.getFineWeightGram(), is(30.0));
        assertThat(gold30g.getFaceValue(), is("500 CNY")); //$NON-NLS-1$

        BullionItem gold1oz = BullionCatalog.getCoin(PreciousMetal.GOLD, "China: Panda", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(gold1oz, notNullValue());
        assertThat(gold1oz.getFineWeightGram(), is(31.1035));
        assertThat(gold1oz.getFineWeightOunce(), is(1.0));

        BullionItem silver30g = BullionCatalog.getCoin(PreciousMetal.SILVER, "China: Panda", "30 g"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(silver30g, notNullValue());
        assertThat(silver30g.getFineWeightGram(), is(30.0));

        BullionItem silver1oz = BullionCatalog.getCoin(PreciousMetal.SILVER, "China: Panda", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(silver1oz, notNullValue());
        assertThat(silver1oz.getFineWeightGram(), is(31.1035));

        // 2. Denominations filtered by year (Gold)
        List<String> metricGold = BullionCatalog.getDenominationsForCoin(PreciousMetal.GOLD, "China: Panda", "2024 - Panda"); //$NON-NLS-1$ //$NON-NLS-2$
        assertTrue(metricGold.contains("30 g")); //$NON-NLS-1$
        assertTrue(metricGold.contains("15 g")); //$NON-NLS-1$
        assertFalse(metricGold.contains("1 oz")); //$NON-NLS-1$

        List<String> ounceGold = BullionCatalog.getDenominationsForCoin(PreciousMetal.GOLD, "China: Panda", "2014 - Panda"); //$NON-NLS-1$ //$NON-NLS-2$
        assertTrue(ounceGold.contains("1 oz")); //$NON-NLS-1$
        assertTrue(ounceGold.contains("1/2 oz")); //$NON-NLS-1$
        assertFalse(ounceGold.contains("30 g")); //$NON-NLS-1$

        // 2b. Denominations filtered by year (Silver)
        List<String> metricSilver = BullionCatalog.getDenominationsForCoin(PreciousMetal.SILVER, "China: Panda", "2024 - Panda"); //$NON-NLS-1$ //$NON-NLS-2$
        assertTrue(metricSilver.contains("30 g")); //$NON-NLS-1$
        assertTrue(metricSilver.contains("150 g")); //$NON-NLS-1$
        assertTrue(metricSilver.contains("1 kg")); //$NON-NLS-1$
        assertFalse(metricSilver.contains("1 oz")); //$NON-NLS-1$
        assertFalse(metricSilver.contains("5 oz")); //$NON-NLS-1$

        List<String> ounceSilver = BullionCatalog.getDenominationsForCoin(PreciousMetal.SILVER, "China: Panda", "2014 - Panda"); //$NON-NLS-1$ //$NON-NLS-2$
        assertTrue(ounceSilver.contains("1 oz")); //$NON-NLS-1$
        assertTrue(ounceSilver.contains("5 oz")); //$NON-NLS-1$
        assertTrue(ounceSilver.contains("1 kg")); //$NON-NLS-1$
        assertFalse(ounceSilver.contains("30 g")); //$NON-NLS-1$
        assertFalse(ounceSilver.contains("150 g")); //$NON-NLS-1$

        // 3. Denomination conversion
        assertThat(BullionCatalog.convertPandaDenomination("1 oz", true), is("30 g")); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(BullionCatalog.convertPandaDenomination("1/2 oz", true), is("15 g")); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(BullionCatalog.convertPandaDenomination("30 g", false), is("1 oz")); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(BullionCatalog.convertPandaDenomination("15 g", false), is("1/2 oz")); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(BullionCatalog.convertPandaDenomination("5 oz", true), is("150 g")); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(BullionCatalog.convertPandaDenomination("150 g", false), is("5 oz")); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(BullionCatalog.convertPandaDenomination("1 kg", true), is("1 kg")); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(BullionCatalog.convertPandaDenomination("1 kg", false), is("1 kg")); //$NON-NLS-1$ //$NON-NLS-2$

        // 4. Years filtered by denomination
        List<String> yearsFor30g = BullionCatalog.getAvailableYearsOrMotifs("China: Panda", "30 g"); //$NON-NLS-1$ //$NON-NLS-2$
        assertTrue(yearsFor30g.stream().allMatch(y -> {
            Integer year = BullionCatalog.extractYear(y);
            return year != null && year >= 2016;
        }));
        assertTrue(yearsFor30g.contains("2024 - Panda")); //$NON-NLS-1$
        assertFalse(yearsFor30g.contains("2014 - Panda")); //$NON-NLS-1$

        List<String> yearsFor1oz = BullionCatalog.getAvailableYearsOrMotifs("China: Panda", "1 oz"); //$NON-NLS-1$ //$NON-NLS-2$
        assertTrue(yearsFor1oz.stream().allMatch(y -> {
            Integer year = BullionCatalog.extractYear(y);
            return year != null && year <= 2015;
        }));
        assertTrue(yearsFor1oz.contains("2014 - Panda")); //$NON-NLS-1$
        assertFalse(yearsFor1oz.contains("2024 - Panda")); //$NON-NLS-1$

        // 5. getCoin works with cleanDenomination / labels
        BullionItem itemFromLabel = BullionCatalog.getCoin(PreciousMetal.GOLD, "China: Panda", "30 g (ab 2016)"); //$NON-NLS-1$ //$NON-NLS-2$
        assertThat(itemFromLabel, notNullValue());
        assertThat(itemFromLabel.getDenomination(), is("30 g")); //$NON-NLS-1$
    }
}
