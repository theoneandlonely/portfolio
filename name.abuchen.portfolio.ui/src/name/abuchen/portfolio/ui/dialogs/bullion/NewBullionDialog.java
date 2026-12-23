package name.abuchen.portfolio.ui.dialogs.bullion;

import java.util.List;
import java.util.Locale;

import org.eclipse.jface.dialogs.TitleAreaDialog;
import org.eclipse.jface.layout.GridDataFactory;
import org.eclipse.jface.layout.GridLayoutFactory;
import org.eclipse.swt.SWT;
import org.eclipse.swt.custom.StackLayout;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.RowLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Group;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;

import name.abuchen.portfolio.model.Client;
import name.abuchen.portfolio.model.Security;
import name.abuchen.portfolio.model.bullion.BullionCatalog;
import name.abuchen.portfolio.model.bullion.BullionCoinCategory;
import name.abuchen.portfolio.model.bullion.BullionCoinSpecification;
import name.abuchen.portfolio.model.bullion.BullionItem;
import name.abuchen.portfolio.model.bullion.BullionPricingOption;
import name.abuchen.portfolio.model.bullion.BullionType;
import name.abuchen.portfolio.model.bullion.BullionUnit;
import name.abuchen.portfolio.model.bullion.PreciousMetal;
import name.abuchen.portfolio.ui.Images;
import name.abuchen.portfolio.ui.Messages;

public class NewBullionDialog extends TitleAreaDialog
{
    private final Client client;
    private Security newSecurity;

    private PreciousMetal selectedMetal = PreciousMetal.GOLD;
    private BullionType selectedType = BullionType.COIN;
    private BullionCoinCategory selectedCoinCategory = BullionCoinCategory.MODERN;
    private boolean isUpdatingControls;

    // Controls
    private Button radioGold;
    private Button radioSilver;
    private Button radioPlatinum;
    private Button radioPalladium;

    private Button radioCoin;
    private Button radioBar;
    private Button radioCustom;

    private Button radioCoinCatModern;
    private Button radioCoinCatHistorical;
    private Button radioCoinCatAll;

    private Composite stackContainer;
    private StackLayout stackLayout;
    private Composite coinComposite;
    private Composite barComposite;
    private Composite customComposite;

    private Combo comboCoinName;
    private Combo comboCoinDenom;
    private Label lblCoinSeries;
    private Combo comboCoinSeries;

    private Combo comboBarSize;

    private Text textCustomWeight;
    private Combo comboCustomUnit;
    private Combo comboCustomPurity;

    private Label lblDetailName;
    private Label lblDetailCategory;
    private Label lblDetailFineWeight;
    private Label lblDetailGrossWeight;
    private Label lblDetailPurity;
    private Label lblDetailOrigin;
    private Label lblDetailFaceValue;
    private Label lblDetailMintage;
    private Label lblDetailInfo;

    private Combo comboPricingSource;
    private Combo comboCurrency;

    public NewBullionDialog(Shell parentShell, Client client)
    {
        super(parentShell);
        this.client = client;
    }

    public Security getSecurity()
    {
        return newSecurity;
    }

    @Override
    protected void configureShell(Shell newShell)
    {
        super.configureShell(newShell);
        newShell.setText(Messages.BullionDialogTitle);
    }

    @Override
    protected Point getInitialSize()
    {
        Point size = super.getInitialSize();
        return new Point(Math.max(size.x, 680), Math.max(size.y, 760));
    }

    @Override
    protected Control createDialogArea(Composite parent)
    {
        Composite area = (Composite) super.createDialogArea(parent);

        setTitle(Messages.BullionDialogTitle);
        setMessage(Messages.BullionDialogMessage);
        setTitleImage(Images.BANNER.image());

        Composite container = new Composite(area, SWT.NONE);
        GridDataFactory.fillDefaults().grab(true, true).applyTo(container);
        GridLayoutFactory.fillDefaults().numColumns(1).margins(10, 10).spacing(10, 10).applyTo(container);

        createMetalGroup(container);
        createCategoryGroup(container);
        createStackArea(container);
        createDetailsGroup(container);
        createPricingGroup(container);

        initDefaultValues();
        updateUI();

        return area;
    }

    private void createMetalGroup(Composite parent)
    {
        Group group = new Group(parent, SWT.NONE);
        group.setText(Messages.BullionDialogGroupMetal);
        group.setLayout(new RowLayout(SWT.HORIZONTAL));
        GridDataFactory.fillDefaults().grab(true, false).applyTo(group);

        radioGold = new Button(group, SWT.RADIO);
        radioGold.setText(PreciousMetal.GOLD.getLabel() + " (Au)"); //$NON-NLS-1$
        radioGold.setSelection(true);
        radioGold.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                if (radioGold.getSelection())
                {
                    selectedMetal = PreciousMetal.GOLD;
                    onMetalChanged();
                }
            }
        });

        radioSilver = new Button(group, SWT.RADIO);
        radioSilver.setText(PreciousMetal.SILVER.getLabel() + " (Ag)"); //$NON-NLS-1$
        radioSilver.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                if (radioSilver.getSelection())
                {
                    selectedMetal = PreciousMetal.SILVER;
                    onMetalChanged();
                }
            }
        });

        radioPlatinum = new Button(group, SWT.RADIO);
        radioPlatinum.setText(PreciousMetal.PLATINUM.getLabel() + " (Pt)"); //$NON-NLS-1$
        radioPlatinum.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                if (radioPlatinum.getSelection())
                {
                    selectedMetal = PreciousMetal.PLATINUM;
                    onMetalChanged();
                }
            }
        });

        radioPalladium = new Button(group, SWT.RADIO);
        radioPalladium.setText(PreciousMetal.PALLADIUM.getLabel() + " (Pd)"); //$NON-NLS-1$
        radioPalladium.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                if (radioPalladium.getSelection())
                {
                    selectedMetal = PreciousMetal.PALLADIUM;
                    onMetalChanged();
                }
            }
        });
    }

    private void createCategoryGroup(Composite parent)
    {
        Group group = new Group(parent, SWT.NONE);
        group.setText(Messages.BullionDialogGroupCategory);
        group.setLayout(new RowLayout(SWT.HORIZONTAL));
        GridDataFactory.fillDefaults().grab(true, false).applyTo(group);

        radioCoin = new Button(group, SWT.RADIO);
        radioCoin.setText(Messages.BullionDialogOptionCoin);
        radioCoin.setSelection(true);
        radioCoin.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                if (radioCoin.getSelection())
                {
                    selectedType = BullionType.COIN;
                    stackLayout.topControl = coinComposite;
                    stackContainer.layout();
                    updateUI();
                }
            }
        });

        radioBar = new Button(group, SWT.RADIO);
        radioBar.setText(Messages.BullionDialogOptionBar);
        radioBar.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                if (radioBar.getSelection())
                {
                    selectedType = BullionType.BAR;
                    stackLayout.topControl = barComposite;
                    stackContainer.layout();
                    updateUI();
                }
            }
        });

        radioCustom = new Button(group, SWT.RADIO);
        radioCustom.setText(Messages.BullionDialogOptionCustom);
        radioCustom.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                if (radioCustom.getSelection())
                {
                    selectedType = BullionType.CUSTOM;
                    stackLayout.topControl = customComposite;
                    stackContainer.layout();
                    updateUI();
                }
            }
        });
    }

    private void createStackArea(Composite parent)
    {
        stackContainer = new Composite(parent, SWT.NONE);
        stackLayout = new StackLayout();
        stackContainer.setLayout(stackLayout);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(stackContainer);

        // 1. Coin composite
        coinComposite = new Composite(stackContainer, SWT.NONE);
        GridLayoutFactory.fillDefaults().numColumns(2).applyTo(coinComposite);

        new Label(coinComposite, SWT.NONE).setText(Messages.BullionDialogLabelCoinCategory + ":"); //$NON-NLS-1$
        Composite catComp = new Composite(coinComposite, SWT.NONE);
        catComp.setLayout(new RowLayout(SWT.HORIZONTAL));
        GridDataFactory.fillDefaults().grab(true, false).applyTo(catComp);

        radioCoinCatModern = new Button(catComp, SWT.RADIO);
        radioCoinCatModern.setText(Messages.BullionDialogCategoryModern);
        radioCoinCatModern.setSelection(true);
        radioCoinCatModern.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                if (radioCoinCatModern.getSelection())
                {
                    selectedCoinCategory = BullionCoinCategory.MODERN;
                    populateCoinNames();
                    updateUI();
                }
            }
        });

        radioCoinCatHistorical = new Button(catComp, SWT.RADIO);
        radioCoinCatHistorical.setText(Messages.BullionDialogCategoryHistorical);
        radioCoinCatHistorical.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                if (radioCoinCatHistorical.getSelection())
                {
                    selectedCoinCategory = BullionCoinCategory.HISTORICAL;
                    populateCoinNames();
                    updateUI();
                }
            }
        });

        radioCoinCatAll = new Button(catComp, SWT.RADIO);
        radioCoinCatAll.setText(Messages.BullionDialogCategoryAll);
        radioCoinCatAll.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                if (radioCoinCatAll.getSelection())
                {
                    selectedCoinCategory = null;
                    populateCoinNames();
                    updateUI();
                }
            }
        });

        new Label(coinComposite, SWT.NONE).setText(Messages.BullionDialogLabelCoin + ":"); //$NON-NLS-1$
        comboCoinName = new Combo(coinComposite, SWT.READ_ONLY | SWT.BORDER);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(comboCoinName);
        comboCoinName.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                onCoinNameChanged();
            }
        });

        new Label(coinComposite, SWT.NONE).setText(Messages.BullionDialogLabelDenomination + ":"); //$NON-NLS-1$
        comboCoinDenom = new Combo(coinComposite, SWT.READ_ONLY | SWT.BORDER);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(comboCoinDenom);
        comboCoinDenom.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                onCoinDenomChanged();
            }
        });

        lblCoinSeries = new Label(coinComposite, SWT.NONE);
        lblCoinSeries.setText(Messages.BullionDialogLabelSeriesMotif + ":"); //$NON-NLS-1$
        comboCoinSeries = new Combo(coinComposite, SWT.READ_ONLY | SWT.BORDER);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(comboCoinSeries);
        comboCoinSeries.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                onCoinSeriesChanged();
            }
        });

        // 2. Bar composite
        barComposite = new Composite(stackContainer, SWT.NONE);
        GridLayoutFactory.fillDefaults().numColumns(2).applyTo(barComposite);

        new Label(barComposite, SWT.NONE).setText(Messages.BullionDialogLabelBarSize + ":"); //$NON-NLS-1$
        comboBarSize = new Combo(barComposite, SWT.READ_ONLY | SWT.BORDER);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(comboBarSize);
        comboBarSize.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                updateUI();
            }
        });

        // 3. Custom composite
        customComposite = new Composite(stackContainer, SWT.NONE);
        GridLayoutFactory.fillDefaults().numColumns(2).applyTo(customComposite);

        new Label(customComposite, SWT.NONE).setText(Messages.BullionDialogLabelWeight + ":"); //$NON-NLS-1$
        textCustomWeight = new Text(customComposite, SWT.BORDER);
        textCustomWeight.setText("31.10"); //$NON-NLS-1$
        GridDataFactory.fillDefaults().grab(true, false).applyTo(textCustomWeight);
        textCustomWeight.addModifyListener(e -> updateUI());

        new Label(customComposite, SWT.NONE).setText(Messages.BullionDialogLabelUnit + ":"); //$NON-NLS-1$
        comboCustomUnit = new Combo(customComposite, SWT.READ_ONLY | SWT.BORDER);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(comboCustomUnit);
        for (BullionUnit u : BullionUnit.values())
            comboCustomUnit.add(u.getLabel());
        comboCustomUnit.select(1); // Default Gramm
        comboCustomUnit.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                updateUI();
            }
        });

        new Label(customComposite, SWT.NONE).setText(Messages.BullionDialogLabelPurity + ":"); //$NON-NLS-1$
        comboCustomPurity = new Combo(customComposite, SWT.READ_ONLY | SWT.BORDER);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(comboCustomPurity);
        comboCustomPurity.add("999,9 / 1000 (24 Karat)"); //$NON-NLS-1$
        comboCustomPurity.add("999,0 / 1000"); //$NON-NLS-1$
        comboCustomPurity.add("986,0 / 1000 (Dukaten)"); //$NON-NLS-1$
        comboCustomPurity.add("916,7 / 1000 (22 Karat)"); //$NON-NLS-1$
        comboCustomPurity.add("900,0 / 1000 (Münzgold / -silber)"); //$NON-NLS-1$
        comboCustomPurity.add("925,0 / 1000 (Sterlingsilber)"); //$NON-NLS-1$
        comboCustomPurity.add("750,0 / 1000 (18 Karat)"); //$NON-NLS-1$
        comboCustomPurity.add("585,0 / 1000 (14 Karat)"); //$NON-NLS-1$
        comboCustomPurity.add("333,0 / 1000 (8 Karat)"); //$NON-NLS-1$
        comboCustomPurity.select(0);
        comboCustomPurity.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                updateUI();
            }
        });

        stackLayout.topControl = coinComposite;
    }

    private void createDetailsGroup(Composite parent)
    {
        Group group = new Group(parent, SWT.NONE);
        group.setText(Messages.BullionDialogGroupDetails);
        GridLayoutFactory.fillDefaults().numColumns(2).margins(8, 8).applyTo(group);
        GridDataFactory.fillDefaults().grab(true, true).applyTo(group);

        new Label(group, SWT.NONE).setText(Messages.ColumnName + ":"); //$NON-NLS-1$
        lblDetailName = new Label(group, SWT.NONE);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(lblDetailName);

        new Label(group, SWT.NONE).setText(name.abuchen.portfolio.Messages.LabelBullionCoinCategory + ":"); //$NON-NLS-1$
        lblDetailCategory = new Label(group, SWT.NONE);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(lblDetailCategory);

        new Label(group, SWT.NONE).setText(name.abuchen.portfolio.Messages.LabelFineWeight + ":"); //$NON-NLS-1$
        lblDetailFineWeight = new Label(group, SWT.NONE);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(lblDetailFineWeight);

        new Label(group, SWT.NONE).setText(name.abuchen.portfolio.Messages.LabelGrossWeight + ":"); //$NON-NLS-1$
        lblDetailGrossWeight = new Label(group, SWT.NONE);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(lblDetailGrossWeight);

        new Label(group, SWT.NONE).setText(name.abuchen.portfolio.Messages.LabelPurity + ":"); //$NON-NLS-1$
        lblDetailPurity = new Label(group, SWT.NONE);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(lblDetailPurity);

        new Label(group, SWT.NONE).setText(name.abuchen.portfolio.Messages.LabelCountry + " / " + name.abuchen.portfolio.Messages.LabelMint + ":"); //$NON-NLS-1$ //$NON-NLS-2$
        lblDetailOrigin = new Label(group, SWT.NONE);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(lblDetailOrigin);

        new Label(group, SWT.NONE).setText(name.abuchen.portfolio.Messages.LabelFaceValue + ":"); //$NON-NLS-1$
        lblDetailFaceValue = new Label(group, SWT.NONE);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(lblDetailFaceValue);

        new Label(group, SWT.NONE).setText(name.abuchen.portfolio.Messages.LabelBullionMintage + ":"); //$NON-NLS-1$
        lblDetailMintage = new Label(group, SWT.NONE);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(lblDetailMintage);

        Label lblInfoTitle = new Label(group, SWT.NONE);
        lblInfoTitle.setText(name.abuchen.portfolio.Messages.LabelBullionInfo + ":"); //$NON-NLS-1$
        GridDataFactory.fillDefaults().align(SWT.BEGINNING, SWT.BEGINNING).applyTo(lblInfoTitle);

        lblDetailInfo = new Label(group, SWT.WRAP);
        GridDataFactory.fillDefaults().grab(true, false).hint(480, SWT.DEFAULT).applyTo(lblDetailInfo);
    }

    private void createPricingGroup(Composite parent)
    {
        Group group = new Group(parent, SWT.NONE);
        group.setText(Messages.BullionDialogGroupPricing);
        GridLayoutFactory.fillDefaults().numColumns(2).margins(8, 8).applyTo(group);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(group);

        new Label(group, SWT.NONE).setText(Messages.BullionDialogLabelPricingSource + ":"); //$NON-NLS-1$
        comboPricingSource = new Combo(group, SWT.READ_ONLY | SWT.BORDER);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(comboPricingSource);
        comboPricingSource.addSelectionListener(new SelectionAdapter()
        {
            @Override
            public void widgetSelected(SelectionEvent e)
            {
                onPricingSourceChanged();
            }
        });

        new Label(group, SWT.NONE).setText(Messages.BullionDialogLabelCurrency + ":"); //$NON-NLS-1$
        comboCurrency = new Combo(group, SWT.BORDER);
        GridDataFactory.fillDefaults().grab(true, false).applyTo(comboCurrency);

        String baseCurr = client != null ? client.getBaseCurrency() : "EUR"; //$NON-NLS-1$
        if (!"USD".equals(baseCurr)) //$NON-NLS-1$
            comboCurrency.add("USD"); //$NON-NLS-1$
        comboCurrency.add(baseCurr);
        if (!"EUR".equals(baseCurr)) //$NON-NLS-1$
            comboCurrency.add("EUR"); //$NON-NLS-1$
        if (!"CHF".equals(baseCurr)) //$NON-NLS-1$
            comboCurrency.add("CHF"); //$NON-NLS-1$
        if (!"GBP".equals(baseCurr)) //$NON-NLS-1$
            comboCurrency.add("GBP"); //$NON-NLS-1$
        comboCurrency.select(0);
    }

    private void onPricingSourceChanged()
    {
        BullionPricingOption pricing = getSelectedPricingOption();
        if (pricing == BullionPricingOption.YAHOO_EUR_PROXY)
        {
            int idx = comboCurrency.indexOf("EUR"); //$NON-NLS-1$
            if (idx >= 0)
                comboCurrency.select(idx);
            comboCurrency.setEnabled(false);
        }
        else if (pricing == BullionPricingOption.BULLION_FEED || pricing == BullionPricingOption.YAHOO_SPOT_USD)
        {
            int idx = comboCurrency.indexOf("USD"); //$NON-NLS-1$
            if (idx >= 0)
                comboCurrency.select(idx);
            comboCurrency.setEnabled(false);
        }
        else
        {
            comboCurrency.setEnabled(true);
        }
    }

    private void initDefaultValues()
    {
        updateCoinCategoryButtons();
        populateCoinNames();
        populateBarSizes();
        populatePricingSources();
        onPricingSourceChanged();
    }

    private void onMetalChanged()
    {
        updateCoinCategoryButtons();
        populateCoinNames();
        populateBarSizes();
        populatePricingSources();
        onPricingSourceChanged();
        updateUI();
    }

    private void updateCoinCategoryButtons()
    {
        boolean hasHistorical = !BullionCatalog.getCoins(selectedMetal, BullionCoinCategory.HISTORICAL).isEmpty();
        radioCoinCatHistorical.setEnabled(hasHistorical);
        if (!hasHistorical && selectedCoinCategory == BullionCoinCategory.HISTORICAL)
        {
            selectedCoinCategory = BullionCoinCategory.MODERN;
            radioCoinCatModern.setSelection(true);
            radioCoinCatHistorical.setSelection(false);
            radioCoinCatAll.setSelection(false);
        }
    }

    private void populateCoinNames()
    {
        String prevSelectedName = comboCoinName.getText();
        comboCoinName.removeAll();
        List<String> names = BullionCatalog.getCoinNames(selectedMetal, selectedCoinCategory);
        for (String n : names)
            comboCoinName.add(n);
        if (!names.isEmpty())
        {
            int idx = (prevSelectedName != null && !prevSelectedName.isBlank()) ? names.indexOf(prevSelectedName) : -1;
            comboCoinName.select(idx >= 0 ? idx : 0);
            populateCoinDenominations();
            populateCoinSeries();
        }
        else
        {
            comboCoinDenom.removeAll();
            comboCoinSeries.removeAll();
        }
    }

    private void onCoinNameChanged()
    {
        populateCoinDenominations();
        populateCoinSeries();
        updateUI();
    }

    private void onCoinDenomChanged()
    {
        if (isUpdatingControls)
            return;

        updateUI();
    }

    private void onCoinSeriesChanged()
    {
        if (isUpdatingControls)
            return;

        String coinName = comboCoinName.getText();
        if (coinName.contains("Panda")) //$NON-NLS-1$
        {
            String currentDenom = comboCoinDenom.getText();
            String currentMotif = getSelectedSeriesMotif();
            Integer year = BullionCatalog.extractYear(currentMotif);

            if (year != null)
            {
                boolean yearIsMetric = year >= 2016;
                String targetDenom = BullionCatalog.convertPandaDenomination(currentDenom, yearIsMetric);
                repopulateCoinDenominations(currentMotif, targetDenom);
            }
            else
            {
                repopulateCoinDenominations(null, currentDenom);
            }
        }
        updateUI();
    }

    private void populateCoinDenominations()
    {
        String currentMotif = getSelectedSeriesMotif();
        repopulateCoinDenominations(currentMotif, null);
    }

    private void repopulateCoinDenominations(String motif, String preferredDenom)
    {
        isUpdatingControls = true;
        try
        {
            comboCoinDenom.removeAll();
            String coinName = comboCoinName.getText();
            List<String> denoms = BullionCatalog.getDenominationsForCoin(selectedMetal, coinName, motif);
            for (String d : denoms)
                comboCoinDenom.add(d);

            if (!denoms.isEmpty())
            {
                String cleanPref = BullionCatalog.cleanDenomination(preferredDenom);
                int selIdx = 0;
                if (cleanPref != null)
                {
                    for (int i = 0; i < denoms.size(); i++)
                    {
                        if (BullionCatalog.cleanDenomination(denoms.get(i)).equals(cleanPref))
                        {
                            selIdx = i;
                            break;
                        }
                    }
                }
                comboCoinDenom.select(selIdx);
            }
        }
        finally
        {
            isUpdatingControls = false;
        }
    }

    private void populateCoinSeries()
    {
        String currentMotif = getSelectedSeriesMotif();
        repopulateCoinSeries(currentMotif);
    }

    private void repopulateCoinSeries(String preferredMotif)
    {
        isUpdatingControls = true;
        try
        {
            comboCoinSeries.removeAll();
            String coinName = comboCoinName.getText();
            List<String> motifs = BullionCatalog.getAvailableYearsOrMotifs(coinName);
            comboCoinSeries.add(Messages.BullionDialogSeriesMotifNone);
            if (!motifs.isEmpty())
            {
                for (String m : motifs)
                    comboCoinSeries.add(m);

                int selIdx = 0;
                if (preferredMotif != null)
                {
                    for (int i = 0; i < comboCoinSeries.getItemCount(); i++)
                    {
                        if (comboCoinSeries.getItem(i).equals(preferredMotif))
                        {
                            selIdx = i;
                            break;
                        }
                    }
                }
                comboCoinSeries.select(selIdx);
                comboCoinSeries.setEnabled(true);
                lblCoinSeries.setEnabled(true);
            }
            else
            {
                comboCoinSeries.select(0);
                comboCoinSeries.setEnabled(false);
                lblCoinSeries.setEnabled(false);
            }
        }
        finally
        {
            isUpdatingControls = false;
        }
    }

    private String getSelectedSeriesMotif()
    {
        if (comboCoinSeries != null && comboCoinSeries.isEnabled())
        {
            int idx = comboCoinSeries.getSelectionIndex();
            if (idx > 0)
                return comboCoinSeries.getItem(idx);
        }
        return null;
    }

    private void populateBarSizes()
    {
        comboBarSize.removeAll();
        List<BullionItem> bars = BullionCatalog.getBars(selectedMetal);
        for (BullionItem b : bars)
            comboBarSize.add(b.getDenomination());
        if (comboBarSize.getItemCount() > 0)
        {
            // default to 1 oz or 100g if available
            int idx = comboBarSize.indexOf("1 oz"); //$NON-NLS-1$
            comboBarSize.select(idx >= 0 ? idx : 0);
        }
    }

    private void populatePricingSources()
    {
        int prevSelection = comboPricingSource.getSelectionIndex();
        comboPricingSource.removeAll();

        comboPricingSource.add(BullionPricingOption.BULLION_FEED.getLabel());
        comboPricingSource.add(BullionPricingOption.YAHOO_SPOT_USD.getLabel());

        if (selectedMetal == PreciousMetal.GOLD)
        {
            comboPricingSource.add(BullionPricingOption.YAHOO_EUR_PROXY.getLabel());
            comboPricingSource.add(BullionPricingOption.COINGECKO.getLabel());
        }

        comboPricingSource.add(BullionPricingOption.HTML_TABLE.getLabel());
        comboPricingSource.add(BullionPricingOption.MANUAL.getLabel());

        if (prevSelection >= 0 && prevSelection < comboPricingSource.getItemCount())
            comboPricingSource.select(prevSelection);
        else
            comboPricingSource.select(0);
    }

    private BullionItem getCurrentBullionItem()
    {
        switch (selectedType)
        {
            case COIN:
                return BullionCatalog.getCoin(selectedMetal, comboCoinName.getText(), comboCoinDenom.getText());
            case BAR:
                return BullionCatalog.getBar(selectedMetal, comboBarSize.getText());
            case CUSTOM:
            default:
                double weight = 31.10;
                try
                {
                    weight = Double.parseDouble(textCustomWeight.getText().replace(',', '.'));
                }
                catch (NumberFormatException ignore)
                {
                }
                BullionUnit unit = BullionUnit.values()[Math.max(0, comboCustomUnit.getSelectionIndex())];
                double purity = parsePurity(comboCustomPurity.getText());
                return BullionCatalog.createCustom(selectedMetal, Math.max(0.001, weight), unit, purity);
        }
    }

    private double parsePurity(String text)
    {
        if (text != null && text.contains("999,9")) //$NON-NLS-1$
            return 0.9999;
        if (text != null && text.contains("999,0")) //$NON-NLS-1$
            return 0.9990;
        if (text != null && text.contains("986,0")) //$NON-NLS-1$
            return 0.9860;
        if (text != null && text.contains("916,7")) //$NON-NLS-1$
            return 0.9167;
        if (text != null && text.contains("900,0")) //$NON-NLS-1$
            return 0.9000;
        if (text != null && text.contains("925,0")) //$NON-NLS-1$
            return 0.9250;
        if (text != null && text.contains("750,0")) //$NON-NLS-1$
            return 0.7500;
        if (text != null && text.contains("585,0")) //$NON-NLS-1$
            return 0.5850;
        if (text != null && text.contains("333,0")) //$NON-NLS-1$
            return 0.3330;
        return 0.9999;
    }

    private BullionPricingOption getSelectedPricingOption()
    {
        String text = comboPricingSource.getText();
        for (BullionPricingOption opt : BullionPricingOption.values())
        {
            if (opt.getLabel().equals(text))
                return opt;
        }
        return BullionPricingOption.BULLION_FEED;
    }

    private void updateUI()
    {
        BullionItem item = getCurrentBullionItem();
        if (item != null)
        {
            String seriesMotif = (selectedType == BullionType.COIN) ? getSelectedSeriesMotif() : null;
            lblDetailName.setText(item.getFullName(seriesMotif));
            if (item.getType() == BullionType.COIN && item.getCoinCategory() != null)
                lblDetailCategory.setText(item.getCoinCategory().getLabel());
            else
                lblDetailCategory.setText(item.getType().getLabel());
            lblDetailFineWeight.setText(String.format(Locale.US, "%.4f oz  (%.2f g)", item.getFineWeightOunce(), item.getFineWeightGram())); //$NON-NLS-1$
            lblDetailGrossWeight.setText(item.getGrossWeightGram() > 0 ? String.format(Locale.US, "%.2f g", item.getGrossWeightGram()) : "-"); //$NON-NLS-1$ //$NON-NLS-2$
            lblDetailPurity.setText(String.format(Locale.US, "%.1f / 1000", item.getPurity() * 1000)); //$NON-NLS-1$

            String origin = ""; //$NON-NLS-1$
            if (item.getCountry() != null)
                origin = item.getCountry();
            if (item.getMint() != null)
                origin += (origin.isEmpty() ? "" : " - ") + item.getMint(); //$NON-NLS-1$ //$NON-NLS-2$
            lblDetailOrigin.setText(!origin.isEmpty() ? origin : "-"); //$NON-NLS-1$

            lblDetailFaceValue.setText(item.getFaceValue() != null ? item.getFaceValue() : "-"); //$NON-NLS-1$

            BullionCoinSpecification spec = BullionCatalog.getSpecification(item.getName(), item.getDenomination(), seriesMotif);
            if (spec != null)
            {
                lblDetailMintage.setText(spec.getMintage() != null && !spec.getMintage().isBlank() ? spec.getMintage() : "-"); //$NON-NLS-1$
                lblDetailInfo.setText(spec.getInfo() != null && !spec.getInfo().isBlank() ? spec.getInfo() : "-"); //$NON-NLS-1$
            }
            else
            {
                lblDetailMintage.setText("-"); //$NON-NLS-1$
                lblDetailInfo.setText("-"); //$NON-NLS-1$
            }
        }
        else
        {
            lblDetailName.setText("-"); //$NON-NLS-1$
            lblDetailCategory.setText("-"); //$NON-NLS-1$
            lblDetailFineWeight.setText("-"); //$NON-NLS-1$
            lblDetailGrossWeight.setText("-"); //$NON-NLS-1$
            lblDetailPurity.setText("-"); //$NON-NLS-1$
            lblDetailOrigin.setText("-"); //$NON-NLS-1$
            lblDetailFaceValue.setText("-"); //$NON-NLS-1$
            lblDetailMintage.setText("-"); //$NON-NLS-1$
            lblDetailInfo.setText("-"); //$NON-NLS-1$
        }
    }

    @Override
    protected void okPressed()
    {
        BullionItem item = getCurrentBullionItem();
        if (item != null)
        {
            BullionPricingOption pricing = getSelectedPricingOption();
            String currency = comboCurrency.getText();
            String seriesMotif = (selectedType == BullionType.COIN) ? getSelectedSeriesMotif() : null;
            newSecurity = item.createSecurity(client, pricing, currency, seriesMotif);
        }
        super.okPressed();
    }
}
