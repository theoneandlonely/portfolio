package name.abuchen.portfolio.model.bullion;

import name.abuchen.portfolio.Messages;

public enum PreciousMetal
{
    GOLD("Au", "GC=F", "4GLD.DE", "tether-gold", "USD"), //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
    SILVER("Ag", "SI=F", null, null, "USD"), //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
    PLATINUM("Pt", "PL=F", null, null, "USD"), //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
    PALLADIUM("Pd", "PA=F", null, null, "USD"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

    private final String chemicalSymbol;
    private final String yahooSpotTicker;
    private final String eurProxyTicker;
    private final String coinGeckoId;
    private final String defaultCurrency;

    PreciousMetal(String chemicalSymbol, String yahooSpotTicker, String eurProxyTicker, String coinGeckoId,
                    String defaultCurrency)
    {
        this.chemicalSymbol = chemicalSymbol;
        this.yahooSpotTicker = yahooSpotTicker;
        this.eurProxyTicker = eurProxyTicker;
        this.coinGeckoId = coinGeckoId;
        this.defaultCurrency = defaultCurrency;
    }

    public String getChemicalSymbol()
    {
        return chemicalSymbol;
    }

    public String getYahooSpotTicker()
    {
        return yahooSpotTicker;
    }

    public String getEurProxyTicker()
    {
        return eurProxyTicker;
    }

    public String getCoinGeckoId()
    {
        return coinGeckoId;
    }

    public String getDefaultCurrency()
    {
        return defaultCurrency;
    }

    public String getLabel()
    {
        return switch (this)
        {
            case GOLD -> Messages.LabelMetalGold;
            case SILVER -> Messages.LabelMetalSilver;
            case PLATINUM -> Messages.LabelMetalPlatinum;
            case PALLADIUM -> Messages.LabelMetalPalladium;
        };
    }

    public static PreciousMetal ofTicker(String ticker)
    {
        if (ticker == null || ticker.isBlank())
            return null;
        for (PreciousMetal metal : values())
        {
            if (metal.getYahooSpotTicker().equalsIgnoreCase(ticker) || metal.name().equalsIgnoreCase(ticker))
                return metal;
        }
        return null;
    }
}
