package name.abuchen.portfolio.model.bullion;

import java.math.BigDecimal;
import java.math.RoundingMode;

import name.abuchen.portfolio.Messages;

public enum BullionUnit
{
    TROY_OUNCE("oz", 31.1034768, 1.0), //$NON-NLS-1$
    GRAM("g", 1.0, 1.0 / 31.1034768), //$NON-NLS-1$
    KILOGRAM("kg", 1000.0, 1000.0 / 31.1034768); //$NON-NLS-1$

    public static final double TROY_OUNCE_IN_GRAMS = 31.1034768;

    private final String symbol;
    private final double factorToGram;
    private final double factorToTroyOunce;

    BullionUnit(String symbol, double factorToGram, double factorToTroyOunce)
    {
        this.symbol = symbol;
        this.factorToGram = factorToGram;
        this.factorToTroyOunce = factorToTroyOunce;
    }

    public String getSymbol()
    {
        return symbol;
    }

    public double toGrams(double value)
    {
        return value * factorToGram;
    }

    public double toTroyOunces(double value)
    {
        return value * factorToTroyOunce;
    }

    public double fromGrams(double grams)
    {
        return grams / factorToGram;
    }

    public double fromTroyOunces(double ounces)
    {
        return ounces / factorToTroyOunce;
    }

    public String getLabel()
    {
        return switch (this)
        {
            case TROY_OUNCE -> Messages.LabelBullionUnitTroyOunce;
            case GRAM -> Messages.LabelBullionUnitGram;
            case KILOGRAM -> Messages.LabelBullionUnitKilogram;
        };
    }

    public static double round(double value, int places)
    {
        if (places < 0)
            throw new IllegalArgumentException();

        return BigDecimal.valueOf(value).setScale(places, RoundingMode.HALF_UP).doubleValue();
    }
}
