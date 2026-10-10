package name.abuchen.portfolio.model.bullion;

import name.abuchen.portfolio.Messages;

public enum BullionType
{
    COIN,
    BAR,
    CUSTOM;

    public String getLabel()
    {
        return switch (this)
        {
            case COIN -> Messages.LabelBullionTypeCoin;
            case BAR -> Messages.LabelBullionTypeBar;
            case CUSTOM -> Messages.LabelBullionTypeCustom;
        };
    }
}
