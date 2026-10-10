package name.abuchen.portfolio.model.bullion;

public class BullionCoinSpecification
{
    private final String yearOrMotif;
    private final String mintage;
    private final String info;

    public BullionCoinSpecification(String yearOrMotif, String mintage, String info)
    {
        this.yearOrMotif = yearOrMotif;
        this.mintage = mintage;
        this.info = info;
    }

    public String getYearOrMotif()
    {
        return yearOrMotif;
    }

    public String getMintage()
    {
        return mintage;
    }

    public String getInfo()
    {
        return info;
    }
}
