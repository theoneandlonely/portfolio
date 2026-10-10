package name.abuchen.portfolio.online.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import name.abuchen.portfolio.Messages;
import name.abuchen.portfolio.model.Client;
import name.abuchen.portfolio.model.Security;
import name.abuchen.portfolio.model.bullion.BullionCatalog;
import name.abuchen.portfolio.model.bullion.BullionItem;
import name.abuchen.portfolio.model.bullion.BullionPricingOption;
import name.abuchen.portfolio.online.SecuritySearchProvider;

public class BullionSearchProvider implements SecuritySearchProvider
{
    public static final String NAME = "Bullion"; //$NON-NLS-1$

    static class Result implements ResultItem
    {
        private final BullionItem item;

        public Result(BullionItem item)
        {
            this.item = item;
        }

        @Override
        public String getName()
        {
            return item.getFullName();
        }

        @Override
        public String getSymbol()
        {
            return item.getMetal().getYahooSpotTicker();
        }

        @Override
        public String getIsin()
        {
            return null;
        }

        @Override
        public String getWkn()
        {
            return null;
        }

        @Override
        public String getType()
        {
            return Messages.LabelBullion;
        }

        @Override
        public String getExchange()
        {
            return item.getCountry() != null ? item.getCountry() : item.getMetal().getLabel();
        }

        @Override
        public String getSource()
        {
            return NAME;
        }

        @Override
        public String getFeedId()
        {
            return BullionQuoteFeed.ID;
        }

        @Override
        public String getCurrencyCode()
        {
            return "USD, EUR"; //$NON-NLS-1$
        }

        @Override
        public Security create(Client client)
        {
            return item.createSecurity(client, BullionPricingOption.BULLION_FEED, null);
        }
    }

    @Override
    public String getName()
    {
        return NAME;
    }

    @Override
    public List<ResultItem> search(String query) throws IOException
    {
        List<BullionItem> items = BullionCatalog.search(query);
        List<ResultItem> results = new ArrayList<>();
        for (BullionItem item : items)
        {
            results.add(new Result(item));
        }
        return results;
    }
}
