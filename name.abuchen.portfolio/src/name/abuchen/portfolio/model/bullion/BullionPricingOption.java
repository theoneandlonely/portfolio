package name.abuchen.portfolio.model.bullion;

import name.abuchen.portfolio.Messages;

public enum BullionPricingOption
{
    BULLION_FEED,
    YAHOO_SPOT_USD,
    YAHOO_EUR_PROXY,
    COINGECKO,
    HTML_TABLE,
    MANUAL;

    public String getLabel()
    {
        return switch (this)
        {
            case BULLION_FEED -> Messages.LabelBullionPricingBullionFeed;
            case YAHOO_SPOT_USD -> Messages.LabelBullionPricingYahooSpot;
            case YAHOO_EUR_PROXY -> Messages.LabelBullionPricingYahooEurProxy;
            case COINGECKO -> Messages.LabelBullionPricingCoinGecko;
            case HTML_TABLE -> Messages.LabelBullionPricingHtmlTable;
            case MANUAL -> Messages.LabelBullionPricingManual;
        };
    }
}
