package name.abuchen.portfolio.online.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import name.abuchen.portfolio.Messages;
import name.abuchen.portfolio.model.Exchange;
import name.abuchen.portfolio.model.LatestSecurityPrice;
import name.abuchen.portfolio.model.Security;
import name.abuchen.portfolio.model.SecurityPrice;
import name.abuchen.portfolio.model.SecurityProperty;
import name.abuchen.portfolio.model.bullion.PreciousMetal;
import name.abuchen.portfolio.online.Factory;
import name.abuchen.portfolio.online.QuoteFeed;
import name.abuchen.portfolio.online.QuoteFeedData;

public class BullionQuoteFeed implements QuoteFeed
{
    public static final String ID = "BULLION"; //$NON-NLS-1$
    public static final String PROPERTY_WEIGHT_OZ = "bullion-weight-oz"; //$NON-NLS-1$
    public static final String PROPERTY_METAL = "bullion-metal"; //$NON-NLS-1$

    @Override
    public String getId()
    {
        return ID;
    }

    @Override
    public String getName()
    {
        return Messages.LabelBullionQuoteFeed;
    }

    @Override
    public String getGroupingCriterion(Security security)
    {
        return "finance.yahoo.com"; //$NON-NLS-1$
    }

    @Override
    public String getLatestGroupingCriterion(Security security)
    {
        return "finance.yahoo.com"; //$NON-NLS-1$
    }

    @Override
    public List<Exchange> getExchanges(Security subject, List<Exception> errors)
    {
        List<Exchange> exchanges = new ArrayList<>();
        double factor = getWeightFactor(subject);
        for (PreciousMetal metal : PreciousMetal.values())
        {
            String market = (metal == PreciousMetal.GOLD || metal == PreciousMetal.SILVER) ? "COMEX" : "NYMEX"; //$NON-NLS-1$ //$NON-NLS-2$
            String label = metal.getLabel() + " (" + market + " " + metal.getYahooSpotTicker() + ")"; //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
            if (Math.abs(factor - 1.0) > 0.0001)
            {
                label += String.format(Locale.US, " - Stückpreis (%.4f oz × Spot)", factor); //$NON-NLS-1$
            }
            else
            {
                label += " - 1 oz Spot"; //$NON-NLS-1$
            }
            exchanges.add(new Exchange(metal.getYahooSpotTicker(), label));
        }
        return exchanges;
    }

    public double getWeightFactor(Security security)
    {
        String weightOzStr = security.getPropertyValue(SecurityProperty.Type.FEED, PROPERTY_WEIGHT_OZ).orElse(null);
        if (weightOzStr != null && !weightOzStr.isBlank())
        {
            try
            {
                double factor = Double.parseDouble(weightOzStr);
                if (factor > 0)
                    return factor;
            }
            catch (NumberFormatException ignore)
            {
            }
        }
        return 1.0;
    }

    public String getYahooTickerForSecurity(Security security)
    {
        String ticker = security.getTickerSymbol();
        if (ticker != null && !ticker.isBlank())
        {
            PreciousMetal metal = PreciousMetal.ofTicker(ticker.trim());
            if (metal != null)
                return metal.getYahooSpotTicker();
            return ticker.trim();
        }

        String metalStr = security.getPropertyValue(SecurityProperty.Type.FEED, PROPERTY_METAL).orElse(null);
        if (metalStr != null && !metalStr.isBlank())
        {
            try
            {
                PreciousMetal metal = PreciousMetal.valueOf(metalStr);
                return metal.getYahooSpotTicker();
            }
            catch (IllegalArgumentException ignore)
            {
            }
        }

        return PreciousMetal.GOLD.getYahooSpotTicker();
    }

    @Override
    public QuoteFeedData previewHistoricalQuotes(Security security)
    {
        String yahooTicker = getYahooTickerForSecurity(security);
        double weightFactor = getWeightFactor(security);

        Security proxy = new Security(security.getName(), security.getCurrencyCode() != null ? security.getCurrencyCode() : "USD"); //$NON-NLS-1$
        proxy.setTickerSymbol(yahooTicker);
        proxy.setFeed(YahooFinanceQuoteFeed.ID);

        YahooFinanceQuoteFeed yahooFeed = Factory.getQuoteFeed(YahooFinanceQuoteFeed.class);
        QuoteFeedData data = yahooFeed.previewHistoricalQuotes(proxy);

        if (weightFactor != 1.0 && data.getLatestPrices() != null)
        {
            for (LatestSecurityPrice p : data.getLatestPrices())
            {
                scalePrice(p, weightFactor);
            }
        }

        return data;
    }

    @Override
    public QuoteFeedData getHistoricalQuotes(Security security, boolean collectRawResponse)
    {
        String yahooTicker = getYahooTickerForSecurity(security);
        double weightFactor = getWeightFactor(security);

        Security proxy = new Security(security.getName(), security.getCurrencyCode() != null ? security.getCurrencyCode() : "USD"); //$NON-NLS-1$
        proxy.setTickerSymbol(yahooTicker);
        proxy.setFeed(YahooFinanceQuoteFeed.ID);
        for (SecurityPrice p : security.getPrices())
            proxy.addPrice(p);

        YahooFinanceQuoteFeed yahooFeed = Factory.getQuoteFeed(YahooFinanceQuoteFeed.class);
        QuoteFeedData data = yahooFeed.getHistoricalQuotes(proxy, collectRawResponse);

        if (weightFactor != 1.0 && data.getLatestPrices() != null)
        {
            for (LatestSecurityPrice p : data.getLatestPrices())
            {
                scalePrice(p, weightFactor);
            }
        }

        return data;
    }

    @Override
    public Optional<LatestSecurityPrice> getLatestQuote(Security security)
    {
        String yahooTicker = getYahooTickerForSecurity(security);
        double weightFactor = getWeightFactor(security);

        Security proxy = new Security(security.getName(), security.getCurrencyCode() != null ? security.getCurrencyCode() : "USD"); //$NON-NLS-1$
        proxy.setTickerSymbol(yahooTicker);
        proxy.setFeed(YahooFinanceQuoteFeed.ID);

        YahooFinanceQuoteFeed yahooFeed = Factory.getQuoteFeed(YahooFinanceQuoteFeed.class);
        Optional<LatestSecurityPrice> opt = yahooFeed.getLatestQuote(proxy);

        if (opt.isPresent() && weightFactor != 1.0)
        {
            scalePrice(opt.get(), weightFactor);
        }

        return opt;
    }

    private void scalePrice(LatestSecurityPrice price, double factor)
    {
        if (price.getValue() > 0)
            price.setValue(Math.round(price.getValue() * factor));
        if (price.getHigh() > 0)
            price.setHigh(Math.round(price.getHigh() * factor));
        if (price.getLow() > 0)
            price.setLow(Math.round(price.getLow() * factor));
    }
}
