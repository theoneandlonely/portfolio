package name.abuchen.portfolio.model.bullion;

import java.util.Locale;
import java.util.Optional;

import name.abuchen.portfolio.Messages;
import name.abuchen.portfolio.model.Classification;
import name.abuchen.portfolio.model.Client;
import name.abuchen.portfolio.model.Security;
import name.abuchen.portfolio.model.SecurityProperty;
import name.abuchen.portfolio.model.Taxonomy;
import name.abuchen.portfolio.model.TaxonomyTemplate;
import name.abuchen.portfolio.online.QuoteFeed;

public class BullionItem
{
    private final PreciousMetal metal;
    private final BullionType type;
    private final BullionCoinCategory coinCategory;
    private final String name;
    private final String denomination;
    private final double purity;
    private final double fineWeightGram;
    private final double fineWeightOunce;
    private final double grossWeightGram;
    private final String country;
    private final String mint;
    private final String faceValue;

    public BullionItem(PreciousMetal metal, BullionType type, BullionCoinCategory coinCategory, String name,
                    String denomination, double purity, double fineWeightGram, double fineWeightOunce,
                    double grossWeightGram, String country, String mint, String faceValue)
    {
        this.metal = metal;
        this.type = type;
        this.coinCategory = coinCategory;
        this.name = name;
        this.denomination = denomination;
        this.purity = purity;
        this.fineWeightGram = fineWeightGram;
        this.fineWeightOunce = fineWeightOunce;
        this.grossWeightGram = grossWeightGram;
        this.country = country;
        this.mint = mint;
        this.faceValue = faceValue;
    }

    public BullionItem(PreciousMetal metal, BullionType type, String name, String denomination, double purity,
                    double fineWeightGram, double fineWeightOunce, double grossWeightGram, String country, String mint,
                    String faceValue)
    {
        this(metal, type, null, name, denomination, purity, fineWeightGram, fineWeightOunce, grossWeightGram, country,
                        mint, faceValue);
    }

    public PreciousMetal getMetal()
    {
        return metal;
    }

    public BullionType getType()
    {
        return type;
    }

    public BullionCoinCategory getCoinCategory()
    {
        return coinCategory;
    }

    public boolean isHistorical()
    {
        return coinCategory == BullionCoinCategory.HISTORICAL;
    }

    public String getName()
    {
        return name;
    }

    public String getDenomination()
    {
        return denomination;
    }

    public double getPurity()
    {
        return purity;
    }

    public double getFineWeightGram()
    {
        return fineWeightGram;
    }

    public double getFineWeightOunce()
    {
        return fineWeightOunce;
    }

    public double getGrossWeightGram()
    {
        return grossWeightGram;
    }

    public String getCountry()
    {
        return country;
    }

    public String getMint()
    {
        return mint;
    }

    public String getFaceValue()
    {
        return faceValue;
    }

    public String getFullName()
    {
        if (denomination != null && !denomination.isEmpty())
            return name + " " + denomination; //$NON-NLS-1$
        return name;
    }

    public String getFullName(String seriesMotif)
    {
        String base = getFullName();
        if (seriesMotif != null && !seriesMotif.isBlank())
            return base + " (" + seriesMotif + ")"; //$NON-NLS-1$ //$NON-NLS-2$
        return base;
    }

    public String getDisplayName()
    {
        StringBuilder sb = new StringBuilder();
        sb.append(getFullName());
        sb.append(" (").append(metal.getLabel()).append(" - "); //$NON-NLS-1$ //$NON-NLS-2$
        sb.append(String.format(Locale.US, "%.2fg / %.4foz", fineWeightGram, fineWeightOunce)); //$NON-NLS-1$
        sb.append(")"); //$NON-NLS-1$
        return sb.toString();
    }

    public Security createSecurity(Client client, BullionPricingOption pricingOption, String currencyCode)
    {
        return createSecurity(client, pricingOption, currencyCode, null);
    }

    public Security createSecurity(Client client, BullionPricingOption pricingOption, String currencyCode,
                    String seriesMotif)
    {
        String currency = currencyCode;
        if (currency == null || currency.isBlank())
        {
            if (pricingOption == BullionPricingOption.YAHOO_EUR_PROXY)
                currency = "EUR"; //$NON-NLS-1$
            else if (pricingOption == BullionPricingOption.YAHOO_SPOT_USD || pricingOption == BullionPricingOption.BULLION_FEED)
                currency = metal.getDefaultCurrency();
            else
                currency = client != null ? client.getBaseCurrency() : "EUR"; //$NON-NLS-1$
        }

        Security security = new Security(getFullName(seriesMotif), currency);

        if (pricingOption == null)
            pricingOption = BullionPricingOption.BULLION_FEED;

        switch (pricingOption)
        {
            case BULLION_FEED:
                security.setFeed("BULLION"); //$NON-NLS-1$
                security.setLatestFeed("BULLION"); //$NON-NLS-1$
                security.setTickerSymbol(metal.getYahooSpotTicker());
                break;
            case YAHOO_SPOT_USD:
                security.setFeed("YAHOO"); //$NON-NLS-1$
                security.setLatestFeed("YAHOO"); //$NON-NLS-1$
                security.setTickerSymbol(metal.getYahooSpotTicker());
                break;
            case YAHOO_EUR_PROXY:
                security.setFeed("YAHOO"); //$NON-NLS-1$
                security.setLatestFeed("YAHOO"); //$NON-NLS-1$
                security.setTickerSymbol(metal.getEurProxyTicker() != null ? metal.getEurProxyTicker() : metal.getYahooSpotTicker());
                break;
            case COINGECKO:
                security.setFeed("COINGECKO"); //$NON-NLS-1$
                security.setLatestFeed(QuoteFeed.MANUAL);
                security.setTickerSymbol("XAUT"); //$NON-NLS-1$
                security.setPropertyValue(SecurityProperty.Type.FEED, "COINGECKOCOINID", //$NON-NLS-1$
                                metal.getCoinGeckoId() != null ? metal.getCoinGeckoId() : "tether-gold"); //$NON-NLS-1$
                break;
            case HTML_TABLE:
                security.setFeed("HTML"); //$NON-NLS-1$
                security.setLatestFeed("HTML"); //$NON-NLS-1$
                break;
            case MANUAL:
            default:
                security.setFeed(QuoteFeed.MANUAL);
                security.setLatestFeed(QuoteFeed.MANUAL);
                break;
        }

        // Bullion specific properties
        security.setPropertyValue(SecurityProperty.Type.FEED, "bullion-metal", metal.name()); //$NON-NLS-1$
        security.setPropertyValue(SecurityProperty.Type.FEED, "bullion-type", type.name()); //$NON-NLS-1$
        if (coinCategory != null)
            security.setPropertyValue(SecurityProperty.Type.FEED, "bullion-coin-category", coinCategory.name()); //$NON-NLS-1$
        if (seriesMotif != null && !seriesMotif.isBlank())
            security.setPropertyValue(SecurityProperty.Type.FEED, "bullion-series-motif", seriesMotif); //$NON-NLS-1$
        security.setPropertyValue(SecurityProperty.Type.FEED, "bullion-weight-oz", String.valueOf(fineWeightOunce)); //$NON-NLS-1$
        security.setPropertyValue(SecurityProperty.Type.FEED, "bullion-weight-g", String.valueOf(fineWeightGram)); //$NON-NLS-1$
        security.setPropertyValue(SecurityProperty.Type.FEED, "bullion-purity", String.valueOf(purity)); //$NON-NLS-1$
        if (denomination != null)
            security.setPropertyValue(SecurityProperty.Type.FEED, "bullion-denomination", denomination); //$NON-NLS-1$

        BullionCoinSpecification spec = BullionCatalog.getSpecification(name, denomination, seriesMotif);
        if (spec != null)
        {
            if (spec.getMintage() != null && !spec.getMintage().isBlank())
                security.setPropertyValue(SecurityProperty.Type.FEED, "bullion-mintage", spec.getMintage()); //$NON-NLS-1$
            if (spec.getInfo() != null && !spec.getInfo().isBlank())
                security.setPropertyValue(SecurityProperty.Type.FEED, "bullion-info", spec.getInfo()); //$NON-NLS-1$
        }

        security.setNote(buildNote(seriesMotif, spec));

        if (client != null)
            autoAssignTaxonomies(client, security, metal, type);

        return security;
    }

    public static boolean isBullionSecurity(Security security)
    {
        if (security == null)
            return false;
        if ("BULLION".equals(security.getFeed()) || "BULLION".equals(security.getLatestFeed())) //$NON-NLS-1$ //$NON-NLS-2$
            return true;
        if (security.getPropertyValue(SecurityProperty.Type.FEED, "bullion-metal").isPresent()) //$NON-NLS-1$
            return true;
        return false;
    }

    public static PreciousMetal getBullionMetal(Security security)
    {
        if (security == null)
            return PreciousMetal.GOLD;
        Optional<String> metalStr = security.getPropertyValue(SecurityProperty.Type.FEED, "bullion-metal"); //$NON-NLS-1$
        if (metalStr.isPresent())
        {
            try
            {
                return PreciousMetal.valueOf(metalStr.get());
            }
            catch (IllegalArgumentException ignored)
            {
            }
        }
        String ticker = security.getTickerSymbol();
        if (ticker != null)
        {
            if (ticker.contains("GOLD") || ticker.contains("GC=F")) //$NON-NLS-1$ //$NON-NLS-2$
                return PreciousMetal.GOLD;
            if (ticker.contains("SILVER") || ticker.contains("SI=F")) //$NON-NLS-1$ //$NON-NLS-2$
                return PreciousMetal.SILVER;
            if (ticker.contains("PLAT") || ticker.contains("PL=F")) //$NON-NLS-1$ //$NON-NLS-2$
                return PreciousMetal.PLATINUM;
            if (ticker.contains("PALL") || ticker.contains("PA=F")) //$NON-NLS-1$ //$NON-NLS-2$
                return PreciousMetal.PALLADIUM;
        }
        return PreciousMetal.GOLD;
    }

    public static BullionType getBullionType(Security security)
    {
        if (security == null)
            return BullionType.COIN;
        Optional<String> typeStr = security.getPropertyValue(SecurityProperty.Type.FEED, "bullion-type"); //$NON-NLS-1$
        if (typeStr.isPresent())
        {
            try
            {
                return BullionType.valueOf(typeStr.get());
            }
            catch (IllegalArgumentException ignored)
            {
            }
        }
        return BullionType.COIN;
    }

    public static void autoAssignTaxonomies(Client client, Security security, PreciousMetal metal, BullionType type)
    {
        if (client == null || security == null)
            return;

        for (Taxonomy taxonomy : client.getTaxonomies())
        {
            String rootKey = taxonomy.getRoot() != null ? taxonomy.getRoot().getKey() : null;
            String taxId = taxonomy.getId();
            String taxName = taxonomy.getName();

            boolean isAssetClasses = "assetclasses".equalsIgnoreCase(taxId) //$NON-NLS-1$
                            || "assetclasses".equalsIgnoreCase(rootKey) //$NON-NLS-1$
                            || (TaxonomyTemplate.byId("assetclasses") != null //$NON-NLS-1$
                                            && TaxonomyTemplate.byId("assetclasses").getName().equalsIgnoreCase(taxName)); //$NON-NLS-1$

            boolean isSecurityType = "security-type".equalsIgnoreCase(taxId) //$NON-NLS-1$
                            || "security-type".equalsIgnoreCase(rootKey) //$NON-NLS-1$
                            || (TaxonomyTemplate.byId("security-type") != null //$NON-NLS-1$
                                            && TaxonomyTemplate.byId("security-type").getName().equalsIgnoreCase(taxName)); //$NON-NLS-1$

            if (isAssetClasses)
            {
                if (!isAssigned(taxonomy, security))
                {
                    Classification target = null;
                    if (metal != null)
                    {
                        target = findClassification(taxonomy, "BULLION_" + metal.name()); //$NON-NLS-1$
                    }
                    if (target == null)
                        target = findClassification(taxonomy, "BULLION"); //$NON-NLS-1$

                    if (target != null)
                        target.addAssignment(new Classification.Assignment(security));
                }
            }
            else if (isSecurityType)
            {
                if (!isAssigned(taxonomy, security))
                {
                    Classification target = null;
                    if (type == BullionType.COIN)
                        target = findClassification(taxonomy, "BullionCoin"); //$NON-NLS-1$
                    else if (type == BullionType.BAR)
                        target = findClassification(taxonomy, "BullionBar"); //$NON-NLS-1$

                    if (target == null)
                        target = findClassification(taxonomy, "Bullion"); //$NON-NLS-1$

                    if (target != null)
                        target.addAssignment(new Classification.Assignment(security));
                }
            }
        }
    }

    private static Classification findClassification(Taxonomy taxonomy, String keyOrId)
    {
        for (Classification c : taxonomy.getAllClassifications())
        {
            if (keyOrId.equalsIgnoreCase(c.getKey()) || keyOrId.equalsIgnoreCase(c.getId()))
                return c;
            if ("BULLION".equalsIgnoreCase(keyOrId)) //$NON-NLS-1$
            {
                String name = c.getName();
                if ("Bullion".equalsIgnoreCase(name) || "Bullion/Edelmetalle".equalsIgnoreCase(name) //$NON-NLS-1$ //$NON-NLS-2$
                                || "Bullion / Precious Metals".equalsIgnoreCase(name)) //$NON-NLS-1$
                    return c;
            }
            if ("Bullion".equalsIgnoreCase(keyOrId)) //$NON-NLS-1$
            {
                String name = c.getName();
                if ("Bullion".equalsIgnoreCase(name)) //$NON-NLS-1$
                    return c;
            }
        }
        return null;
    }

    private static boolean isAssigned(Taxonomy taxonomy, Security security)
    {
        final boolean[] assigned = new boolean[1];
        taxonomy.foreach(new Taxonomy.Visitor()
        {
            @Override
            public void visit(Classification classification, Classification.Assignment assignment)
            {
                if (assignment.getInvestmentVehicle().equals(security))
                    assigned[0] = true;
            }
        });
        return assigned[0];
    }

    public String buildNote()
    {
        return buildNote(null);
    }

    public String buildNote(String seriesMotif)
    {
        return buildNote(seriesMotif, BullionCatalog.getSpecification(name, denomination, seriesMotif));
    }

    public String buildNote(String seriesMotif, BullionCoinSpecification spec)
    {
        StringBuilder sb = new StringBuilder();
        sb.append(Messages.LabelMetal).append(": ").append(metal.getLabel()) //$NON-NLS-1$
                        .append(" (").append(metal.getChemicalSymbol()).append(")\n"); //$NON-NLS-1$ //$NON-NLS-2$
        sb.append(Messages.LabelBullionType).append(": ").append(type.getLabel()).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
        if (coinCategory != null)
            sb.append(Messages.LabelBullionCoinCategory).append(": ").append(coinCategory.getLabel()).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
        if (seriesMotif != null && !seriesMotif.isBlank())
            sb.append(Messages.LabelBullionSeriesMotif).append(": ").append(seriesMotif).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
        sb.append(Messages.LabelFineWeight).append(": ") //$NON-NLS-1$
                        .append(String.format(Locale.US, "%.4f oz (%.2f g)", fineWeightOunce, fineWeightGram)).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
        if (grossWeightGram > 0)
        {
            sb.append(Messages.LabelGrossWeight).append(": ") //$NON-NLS-1$
                            .append(String.format(Locale.US, "%.2f g", grossWeightGram)).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
        }
        sb.append(Messages.LabelPurity).append(": ") //$NON-NLS-1$
                        .append(String.format(Locale.US, "%.1f/1000", purity * 1000)).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
        if (country != null && !country.isBlank())
            sb.append(Messages.LabelCountry).append(": ").append(country).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
        if (mint != null && !mint.isBlank())
            sb.append(Messages.LabelMint).append(": ").append(mint).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
        if (faceValue != null && !faceValue.isBlank())
            sb.append(Messages.LabelFaceValue).append(": ").append(faceValue).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
        if (spec != null)
        {
            if (spec.getMintage() != null && !spec.getMintage().isBlank())
                sb.append(Messages.LabelBullionMintage).append(": ").append(spec.getMintage()).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
            if (spec.getInfo() != null && !spec.getInfo().isBlank())
                sb.append(Messages.LabelBullionInfo).append(": ").append(spec.getInfo()).append("\n"); //$NON-NLS-1$ //$NON-NLS-2$
        }

        return sb.toString().trim();
    }
}
