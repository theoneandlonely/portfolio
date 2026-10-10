package name.abuchen.portfolio.model.bullion;

import name.abuchen.portfolio.Messages;

public enum BullionCoinCategory
{
    MODERN,
    HISTORICAL;

    public String getLabel()
    {
        switch (this)
        {
            case MODERN:
                return Messages.LabelBullionCoinCategoryModern;
            case HISTORICAL:
                return Messages.LabelBullionCoinCategoryHistorical;
            default:
                return name();
        }
    }
}
