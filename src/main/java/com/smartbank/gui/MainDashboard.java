
package com.smartbank.gui;

import com.smartbank.model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Arc2D;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;

public class MainDashboard extends JFrame {

    private boolean darkMode = false;

    private final Color accent = new Color(15, 151, 119);
    private final Color gold = new Color(190, 158, 101);
    private final Color blue = new Color(78, 139, 205);
    private final Color purple = new Color(151, 116, 193);

    private CardLayout cardLayout;
    private FadePanel contentPanel;

    private JLabel pageTitle;
    private JLabel pageSubtitle;

    private JLabel totalAccountsLabel;
    private JLabel totalBalanceLabel;
    private JLabel savingsLabel;
    private JLabel currentLabel;

    private DefaultTableModel accountModel;
    private DefaultTableModel customerModel;
    private DefaultTableModel transactionModel;
    private DefaultTableModel recentModel;

    private JTable accountTable;
    private JTextField accountSearchField;

    private JButton dashboardNav;
    private JButton accountsNav;
    private JButton customersNav;
    private JButton transactionsNav;

    private ChartPanel portfolioChart;
    private ChartPanel balanceChart;

    private String activePage = "dashboard";

    private double savingsBalance;
    private double currentBalance;
    private int savingsCount;
    private int currentCount;

    private final DecimalFormat moneyFormat = new DecimalFormat("#,##0.00");

    private Color background() {
        return darkMode
                ? new Color(17, 25, 36)
                : new Color(244, 247, 250);
    }

    private Color surface() {
        return darkMode
                ? new Color(27, 38, 52)
                : Color.WHITE;
    }

    private Color surfaceAlt() {
        return darkMode
                ? new Color(35, 48, 63)
                : new Color(247, 249, 251);
    }

    private Color textColor() {
        return darkMode
                ? new Color(237, 243, 248)
                : new Color(29, 43, 56);
    }

    private Color muted() {
        return darkMode
                ? new Color(153, 169, 185)
                : new Color(119, 134, 148);
    }

    private Color borderColor() {
        return darkMode
                ? new Color(53, 68, 85)
                : new Color(229, 235, 239);
    }

    private Color sidebarColor() {
        return darkMode
                ? new Color(10, 19, 30)
                : new Color(15, 29, 43);
    }

    private Color sidebarHover() {
        return darkMode
                ? new Color(31, 49, 65)
                : new Color(36, 57, 72);
    }

    private Color red() {
        return new Color(190, 76, 68);
    }

    public MainDashboard() {
        setTitle("SmartBank | Banking Management Platform");
        setSize(1480, 940);
        setMinimumSize(new Dimension(1150, 740));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        buildInterface();
    }

    private String formatMoney(double amount) {
        return moneyFormat.format(amount);
    }

    private double parseAmount(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter an amount.");
        }

        String cleaned = value.trim().replaceAll("[,\\s]", "");

        double amount;

        try {
            amount = Double.parseDouble(cleaned);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid amount.");
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "The amount must be greater than zero.");
        }

        return amount;
    }

    private void buildInterface() {
        getContentPane().removeAll();
        getContentPane().setBackground(background());
        getContentPane().setLayout(new BorderLayout());

        createSidebar();
        createMainArea();

        refreshAllData();

        revalidate();
        repaint();
    }

    private void toggleTheme() {
        darkMode = !darkMode;
        buildInterface();
    }

    // SIDEBAR

    private void createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(255, 0));
        sidebar.setBackground(sidebarColor());
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(30, 18, 22, 18));

        JPanel brand = new JPanel(new BorderLayout(12, 0));
        brand.setOpaque(false);
        brand.setMaximumSize(new Dimension(220, 55));

        RoundedPanel logoPanel = new RoundedPanel(accent, 13);
        logoPanel.setPreferredSize(new Dimension(46, 46));
        logoPanel.setLayout(new GridBagLayout());

        JLabel logo = new JLabel("S");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 27));
        logo.setForeground(Color.WHITE);
        logoPanel.add(logo);

        JPanel brandText = new JPanel();
        brandText.setOpaque(false);
        brandText.setLayout(new BoxLayout(brandText, BoxLayout.Y_AXIS));

        JLabel brandName = new JLabel("SmartBank");
        brandName.setForeground(Color.WHITE);
        brandName.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JLabel brandSubtitle = new JLabel("FINANCIAL PLATFORM");
        brandSubtitle.setForeground(new Color(145, 168, 185));
        brandSubtitle.setFont(new Font("Segoe UI", Font.BOLD, 8));

        brandText.add(brandName);
        brandText.add(Box.createVerticalStrut(4));
        brandText.add(brandSubtitle);

        brand.add(logoPanel, BorderLayout.WEST);
        brand.add(brandText, BorderLayout.CENTER);

        sidebar.add(brand);
        sidebar.add(Box.createVerticalStrut(48));

        JLabel section = new JLabel("MAIN WORKSPACE");
        section.setForeground(new Color(119, 143, 160));
        section.setFont(new Font("Segoe UI", Font.BOLD, 9));
        section.setBorder(new EmptyBorder(0, 9, 13, 0));
        section.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(section);

        dashboardNav = createNavButton("▦", "Dashboard", "dashboard");
        accountsNav = createNavButton("▤", "Accounts", "accounts");
        customersNav = createNavButton("♙", "Customers", "customers");
        transactionsNav = createNavButton("⇄", "Transactions", "transactions");

        sidebar.add(dashboardNav);
        sidebar.add(Box.createVerticalStrut(7));
        sidebar.add(accountsNav);
        sidebar.add(Box.createVerticalStrut(7));
        sidebar.add(customersNav);
        sidebar.add(Box.createVerticalStrut(7));
        sidebar.add(transactionsNav);

        updateNavigation();

        sidebar.add(Box.createVerticalGlue());

        RoundedPanel systemCard = new RoundedPanel(
                new Color(27, 43, 58), 14);

        systemCard.setLayout(new BoxLayout(systemCard, BoxLayout.Y_AXIS));
        systemCard.setBorder(new EmptyBorder(16, 14, 16, 14));
        systemCard.setMaximumSize(new Dimension(220, 100));

        JLabel online = new JLabel("●  SYSTEM ONLINE");
        online.setForeground(new Color(88, 220, 165));
        online.setFont(new Font("Segoe UI", Font.BOLD, 10));

        JLabel version = new JLabel("SmartBank Desktop v1.0");
        version.setForeground(new Color(166, 185, 198));
        version.setFont(new Font("Segoe UI", Font.PLAIN, 10));

        JLabel environment = new JLabel("Java Banking Application");
        environment.setForeground(new Color(129, 153, 170));
        environment.setFont(new Font("Segoe UI", Font.PLAIN, 9));

        systemCard.add(online);
        systemCard.add(Box.createVerticalStrut(12));
        systemCard.add(version);
        systemCard.add(Box.createVerticalStrut(4));
        systemCard.add(environment);

        sidebar.add(systemCard);
        sidebar.add(Box.createVerticalStrut(18));

        JLabel footer = new JLabel("SMARTBANK MANAGEMENT SUITE");
        footer.setForeground(new Color(105, 130, 148));
        footer.setFont(new Font("Segoe UI", Font.BOLD, 8));

        sidebar.add(footer);

        add(sidebar, BorderLayout.WEST);
    }

    private JButton createNavButton(
            String icon,
            String title,
            String page) {

        JButton button = new JButton();
        button.setLayout(new BorderLayout(12, 0));
        button.setPreferredSize(new Dimension(220, 48));
        button.setMaximumSize(new Dimension(220, 48));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(0, 13, 0, 12));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 19));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));

        JLabel arrow = new JLabel("›");
        arrow.setFont(new Font("Segoe UI", Font.BOLD, 19));

        JPanel left = new JPanel(new BorderLayout(12, 0));
        left.setOpaque(false);
        left.add(iconLabel, BorderLayout.WEST);
        left.add(titleLabel, BorderLayout.CENTER);

        button.add(left, BorderLayout.CENTER);
        button.add(arrow, BorderLayout.EAST);

        button.putClientProperty("navIcon", iconLabel);
        button.putClientProperty("navTitle", titleLabel);
        button.putClientProperty("navArrow", arrow);

        button.addActionListener(e -> navigateTo(page));

        return button;
    }

    private void updateNavigation() {
        if (dashboardNav == null) return;

        JButton[] buttons = {
                dashboardNav,
                accountsNav,
                customersNav,
                transactionsNav
        };

        String[] pages = {
                "dashboard",
                "accounts",
                "customers",
                "transactions"
        };

        for (int i = 0; i < buttons.length; i++) {
            JButton button = buttons[i];
            boolean selected = pages[i].equals(activePage);

            button.setOpaque(selected);
            button.setBackground(
                    selected ? sidebarHover() : sidebarColor());

            JLabel icon = (JLabel) button.getClientProperty("navIcon");
            JLabel title = (JLabel) button.getClientProperty("navTitle");
            JLabel arrow = (JLabel) button.getClientProperty("navArrow");

            icon.setForeground(
                    selected ? new Color(103, 228, 185)
                            : new Color(165, 184, 197));

            title.setForeground(
                    selected ? Color.WHITE
                            : new Color(197, 210, 220));

            arrow.setForeground(
                    selected ? accent
                            : new Color(125, 155, 173));

            button.setBorder(selected
                    ? BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(
                            0, 3, 0, 0, accent),
                    new EmptyBorder(0, 10, 0, 12))
                    : new EmptyBorder(0, 13, 0, 12));
        }
    }

    // NAVIGATION - CORRECTED CARDLAYOUT

    private void showPage(String page) {
        if (contentPanel == null) {
            return;
        }

        CardLayout layout =
                (CardLayout) contentPanel.getLayout();

        layout.show(contentPanel, page);
    }

    private void navigateTo(String page) {
        activePage = page;

        showPage(page);

        pageTitle.setText(getPageTitle(page));
        pageSubtitle.setText(getPageDescription(page));

        updateNavigation();
        refreshAllData();

        contentPanel.animateFade();
    }

    private String getPageTitle(String page) {
        switch (page) {
            case "dashboard":
                return "Dashboard";
            case "accounts":
                return "Account Management";
            case "customers":
                return "Customer Directory";
            case "transactions":
                return "Transaction History";
            default:
                return "SmartBank";
        }
    }

    private String getPageDescription(String page) {
        switch (page) {
            case "dashboard":
                return "Your banking operations at a glance.";
            case "accounts":
                return "Manage accounts, balances and banking operations.";
            case "customers":
                return "Customer profiles and verification information.";
            case "transactions":
                return "Review deposits, withdrawals and account activity.";
            default:
                return "SmartBank management platform.";
        }
    }

    private void createMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(background());

        main.add(createTopBar(), BorderLayout.NORTH);

        // IMPORTANT:
        // FadePanel already owns a CardLayout.
        // Reuse that layout instead of creating a different one.

        contentPanel = new FadePanel();

        cardLayout = (CardLayout) contentPanel.getLayout();

        contentPanel.setBackground(background());

        contentPanel.add(createDashboardPage(), "dashboard");
        contentPanel.add(createAccountsPage(), "accounts");
        contentPanel.add(createCustomersPage(), "customers");
        contentPanel.add(createTransactionsPage(), "transactions");

        main.add(contentPanel, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);

        showPage(activePage);
    }

    // TOP BAR

    private JPanel createTopBar() {
        JPanel top = new JPanel(new BorderLayout());

        top.setBackground(surface());

        top.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                        0, 0, 1, 0, borderColor()),
                new EmptyBorder(17, 29, 17, 29)
        ));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(
                new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        pageTitle = new JLabel(getPageTitle(activePage));
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 23));
        pageTitle.setForeground(textColor());

        pageSubtitle = new JLabel(getPageDescription(activePage));
        pageSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        pageSubtitle.setForeground(muted());

        titlePanel.add(pageTitle);
        titlePanel.add(Box.createVerticalStrut(4));
        titlePanel.add(pageSubtitle);

        JPanel right = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 12, 4));

        right.setOpaque(false);

        JButton themeButton = createSecondaryButton(
                darkMode ? "Light mode" : "Dark mode");

        themeButton.addActionListener(e -> toggleTheme());

        RoundedPanel status = new RoundedPanel(
                darkMode
                        ? new Color(28, 69, 62)
                        : new Color(226, 245, 238),
                18);

        status.setLayout(
                new FlowLayout(FlowLayout.CENTER, 8, 7));

        JLabel statusText = new JLabel("● ONLINE");
        statusText.setForeground(accent);
        statusText.setFont(new Font("Segoe UI", Font.BOLD, 9));

        status.add(statusText);

        JPanel admin = new JPanel();
        admin.setOpaque(false);
        admin.setLayout(
                new BoxLayout(admin, BoxLayout.Y_AXIS));

        JLabel adminName = new JLabel("Administrator");
        adminName.setForeground(textColor());
        adminName.setFont(new Font("Segoe UI", Font.BOLD, 11));

        JLabel adminRole = new JLabel("System Manager");
        adminRole.setForeground(muted());
        adminRole.setFont(new Font("Segoe UI", Font.PLAIN, 9));

        admin.add(adminName);
        admin.add(Box.createVerticalStrut(3));
        admin.add(adminRole);

        right.add(themeButton);
        right.add(status);
        right.add(admin);

        top.add(titlePanel, BorderLayout.WEST);
        top.add(right, BorderLayout.EAST);

        return top;
    }

    // DASHBOARD PAGE

    private JPanel createDashboardPage() {
        JPanel page = createPageContainer();

        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(
                new BoxLayout(body, BoxLayout.Y_AXIS));

        RoundedPanel welcome = new RoundedPanel(
                darkMode
                        ? new Color(25, 55, 67)
                        : new Color(15, 40, 55),
                18);

        welcome.setLayout(new BorderLayout());
        welcome.setBorder(new EmptyBorder(22, 25, 22, 25));
        welcome.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 108));
        welcome.setPreferredSize(
                new Dimension(900, 108));

        JPanel welcomeText = new JPanel();
        welcomeText.setOpaque(false);
        welcomeText.setLayout(
                new BoxLayout(welcomeText, BoxLayout.Y_AXIS));

        JLabel welcomeTitle = new JLabel(
                "Welcome to SmartBank");

        welcomeTitle.setForeground(Color.WHITE);
        welcomeTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 21));

        JLabel welcomeDescription = new JLabel(
                "Manage your financial operations from one central workspace.");

        welcomeDescription.setForeground(
                new Color(193, 210, 220));

        welcomeDescription.setFont(
                new Font("Segoe UI", Font.PLAIN, 11));

        welcomeText.add(welcomeTitle);
        welcomeText.add(Box.createVerticalStrut(6));
        welcomeText.add(welcomeDescription);

        welcome.add(welcomeText, BorderLayout.WEST);

        body.add(welcome);
        body.add(Box.createVerticalStrut(19));

        body.add(createSectionHeading(
                "Quick operations",
                "Your most-used banking actions, ready when you need them."));

        body.add(Box.createVerticalStrut(11));

        JPanel actions = new JPanel(
                new GridLayout(1, 4, 13, 0));

        actions.setOpaque(false);
        actions.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 105));
        actions.setPreferredSize(
                new Dimension(900, 105));

        actions.add(createActionCard(
                "01", "Open account",
                "Register a customer", this::openAccount));

        actions.add(createActionCard(
                "02", "Deposit funds",
                "Add money to an account", this::depositMoney));

        actions.add(createActionCard(
                "03", "Withdraw funds",
                "Withdraw available funds", this::withdrawMoney));

        actions.add(createActionCard(
                "04", "Transfer funds",
                "Move money between accounts", this::transferMoney));

        body.add(actions);
        body.add(Box.createVerticalStrut(22));

        body.add(createSectionHeading(
                "Financial overview",
                "Live statistics calculated from your registered accounts."));

        body.add(Box.createVerticalStrut(11));

        JPanel stats = new JPanel(
                new GridLayout(1, 4, 14, 0));

        stats.setOpaque(false);
        stats.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 120));
        stats.setPreferredSize(
                new Dimension(900, 120));

        totalAccountsLabel = new JLabel("0");
        totalBalanceLabel = new JLabel("BDT 0.00");
        savingsLabel = new JLabel("0");
        currentLabel = new JLabel("0");

        stats.add(createStatCard(
                "TOTAL ACCOUNTS",
                totalAccountsLabel,
                "All registered accounts",
                "AC", accent));

        stats.add(createStatCard(
                "TOTAL BALANCE",
                totalBalanceLabel,
                "Combined account balance",
                "BDT", gold));

        stats.add(createStatCard(
                "SAVINGS ACCOUNTS",
                savingsLabel,
                "Savings account portfolio",
                "SA", blue));

        stats.add(createStatCard(
                "CURRENT ACCOUNTS",
                currentLabel,
                "Current account portfolio",
                "CA", purple));

        body.add(stats);
        body.add(Box.createVerticalStrut(23));

        body.add(createSectionHeading(
                "Portfolio analytics",
                "Visual insights into your account distribution and balances."));

        body.add(Box.createVerticalStrut(11));

        JPanel charts = new JPanel(
                new GridLayout(1, 2, 15, 0));

        charts.setOpaque(false);
        charts.setPreferredSize(
                new Dimension(900, 285));
        charts.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 285));

        portfolioChart = new ChartPanel(true);
        balanceChart = new ChartPanel(false);

        charts.add(createChartCard(
                "Account distribution",
                "Savings and current account portfolio",
                portfolioChart));

        charts.add(createChartCard(
                "Account balance overview",
                "Balance by account",
                balanceChart));

        body.add(charts);
        body.add(Box.createVerticalStrut(23));

        JPanel recentCard = createCard(16);

        recentCard.setLayout(
                new BorderLayout(0, 13));

        recentCard.setBorder(
                new EmptyBorder(18, 19, 17, 19));

        JPanel recentHeader = new JPanel(
                new BorderLayout());

        recentHeader.setOpaque(false);

        recentHeader.add(createSectionHeading(
                "Recent activity",
                "Latest recorded transactions across accounts."),
                BorderLayout.WEST);

        JButton viewAll = createTextButton("View all");

        viewAll.addActionListener(
                e -> navigateTo("transactions"));

        recentHeader.add(viewAll, BorderLayout.EAST);

        recentModel = createTableModel(new String[]{
                "ACCOUNT NUMBER",
                "CUSTOMER",
                "TRANSACTION DETAILS"
        });

        JTable recentTable = createTable(recentModel);

        recentCard.add(recentHeader, BorderLayout.NORTH);
        recentCard.add(
                createTableScroll(recentTable),
                BorderLayout.CENTER);

        recentCard.setPreferredSize(
                new Dimension(900, 245));

        recentCard.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 265));

        body.add(recentCard);
        body.add(Box.createVerticalStrut(12));

        JScrollPane scroll = new JScrollPane(body);

        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setBackground(background());

        scroll.getViewport().setBackground(background());
        scroll.getVerticalScrollBar().setUnitIncrement(18);

        scroll.setHorizontalScrollBarPolicy(
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        page.add(scroll, BorderLayout.CENTER);

        return page;
    }

    private JPanel createChartCard(
            String title,
            String subtitle,
            ChartPanel chart) {

        JPanel card = createCard(16);

        card.setLayout(new BorderLayout(0, 12));
        card.setBorder(new EmptyBorder(17, 18, 17, 18));

        card.add(
                createSectionHeading(title, subtitle),
                BorderLayout.NORTH);

        card.add(chart, BorderLayout.CENTER);

        return card;
    }

    private JPanel createStatCard(
            String title,
            JLabel value,
            String description,
            String symbol,
            Color iconColor) {

        JPanel card = createCard(15);

        card.setLayout(
                new BorderLayout(8, 10));

        card.setBorder(
                new EmptyBorder(16, 17, 16, 17));

        JLabel heading = new JLabel(title);
        heading.setForeground(muted());
        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 9));

        value.setForeground(textColor());
        value.setFont(
                new Font("Segoe UI", Font.BOLD, 21));

        JLabel detail = new JLabel(description);
        detail.setForeground(muted());
        detail.setFont(
                new Font("Segoe UI", Font.PLAIN, 9));

        JPanel bottom = new JPanel();

        bottom.setOpaque(false);
        bottom.setLayout(
                new BoxLayout(bottom, BoxLayout.Y_AXIS));

        bottom.add(value);
        bottom.add(Box.createVerticalStrut(5));
        bottom.add(detail);

        card.add(heading, BorderLayout.NORTH);
        card.add(bottom, BorderLayout.CENTER);

        return card;
    }

    private JButton createActionCard(
            String number,
            String title,
            String description,
            Runnable action) {

        JButton button = new JButton();

        button.setLayout(new BorderLayout());
        button.setBackground(surface());
        button.setFocusPainted(false);
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor()),
                new EmptyBorder(14, 15, 14, 15)));

        JPanel content = new JPanel();

        content.setOpaque(false);
        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel operation = new JLabel(
                "OPERATION " + number);

        operation.setForeground(accent);
        operation.setFont(
                new Font("Segoe UI", Font.BOLD, 9));

        JLabel name = new JLabel(title);
        name.setForeground(textColor());
        name.setFont(
                new Font("Segoe UI", Font.BOLD, 12));

        JLabel details = new JLabel(description);
        details.setForeground(muted());
        details.setFont(
                new Font("Segoe UI", Font.PLAIN, 9));

        content.add(operation);
        content.add(Box.createVerticalStrut(9));
        content.add(name);
        content.add(Box.createVerticalStrut(5));
        content.add(details);

        button.add(content, BorderLayout.CENTER);
        button.addActionListener(e -> action.run());

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(surfaceAlt());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(surface());
            }
        });

        return button;
    }

    // ACCOUNTS PAGE

    private JPanel createAccountsPage() {
        JPanel page = createPageContainer();

        JPanel body = new JPanel(
                new BorderLayout(0, 16));

        body.setOpaque(false);

        JPanel toolbar = new JPanel(
                new BorderLayout(12, 0));

        toolbar.setOpaque(false);

        accountSearchField = new JTextField();

        accountSearchField.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        accountSearchField.setPreferredSize(
                new Dimension(310, 42));

        accountSearchField.setBackground(surface());
        accountSearchField.setForeground(textColor());
        accountSearchField.setCaretColor(textColor());

        accountSearchField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(borderColor()),
                        new EmptyBorder(8, 13, 8, 13)));

        accountSearchField.setToolTipText(
                "Search by account number, customer name or email");

        accountSearchField.getDocument().addDocumentListener(
                new DocumentListener() {

                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        filterAccounts();
                    }

                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        filterAccounts();
                    }

                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        filterAccounts();
                    }
                });

        toolbar.add(accountSearchField, BorderLayout.WEST);

        JPanel toolbarButtons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0));

        toolbarButtons.setOpaque(false);

        JButton search = createSecondaryButton("Search");
        search.addActionListener(e -> searchAccount());

        JButton open = createPrimaryButton("+ New account");
        open.addActionListener(e -> openAccount());

        toolbarButtons.add(search);
        toolbarButtons.add(open);

        toolbar.add(toolbarButtons, BorderLayout.EAST);

        accountModel = createTableModel(new String[]{
                "ACCOUNT NUMBER",
                "CUSTOMER ID",
                "CUSTOMER NAME",
                "EMAIL ADDRESS",
                "ACCOUNT TYPE",
                "BALANCE (BDT)"
        });

        accountTable = createTable(accountModel);

        JPanel tableCard = createCard(16);

        tableCard.setLayout(
                new BorderLayout(0, 14));

        tableCard.setBorder(
                new EmptyBorder(18, 18, 18, 18));

        tableCard.add(createSectionHeading(
                "Registered accounts",
                "Search, review and manage customer accounts."),
                BorderLayout.NORTH);

        tableCard.add(
                createTableScroll(accountTable),
                BorderLayout.CENTER);

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0));

        actions.setOpaque(false);

        JButton deposit = createSecondaryButton("Deposit");
        JButton withdraw = createSecondaryButton("Withdraw");
        JButton transfer = createSecondaryButton("Transfer");
        JButton close = createDangerButton("Close account");

        deposit.addActionListener(e -> depositMoney());
        withdraw.addActionListener(e -> withdrawMoney());
        transfer.addActionListener(e -> transferMoney());
        close.addActionListener(e -> closeAccount());

        actions.add(deposit);
        actions.add(withdraw);
        actions.add(transfer);
        actions.add(close);

        body.add(toolbar, BorderLayout.NORTH);
        body.add(tableCard, BorderLayout.CENTER);
        body.add(actions, BorderLayout.SOUTH);

        page.add(body, BorderLayout.CENTER);

        return page;
    }

    private void filterAccounts() {
        if (accountTable == null || accountSearchField == null) {
            return;
        }

        if (!(accountTable.getRowSorter()
                instanceof TableRowSorter)) {
            return;
        }

        @SuppressWarnings("unchecked")
        TableRowSorter<DefaultTableModel> sorter =
                (TableRowSorter<DefaultTableModel>)
                        accountTable.getRowSorter();

        String search = accountSearchField.getText().trim();

        if (search.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)" + Pattern.quote(search)));
        }
    }

    // CUSTOMERS PAGE

    private JPanel createCustomersPage() {
        JPanel page = createPageContainer();

        customerModel = createTableModel(new String[]{
                "CUSTOMER ID",
                "CUSTOMER NAME",
                "EMAIL ADDRESS",
                "KYC STATUS",
                "ACCOUNT NUMBER",
                "ACCOUNT TYPE"
        });

        JTable table = createTable(customerModel);

        JPanel card = createCard(16);

        card.setLayout(
                new BorderLayout(0, 15));

        card.setBorder(
                new EmptyBorder(20, 20, 20, 20));

        card.add(createSectionHeading(
                "Customer directory",
                "Customer profiles and verification information."),
                BorderLayout.NORTH);

        card.add(
                createTableScroll(table),
                BorderLayout.CENTER);

        page.add(card, BorderLayout.CENTER);

        return page;
    }

    // TRANSACTIONS PAGE

    private JPanel createTransactionsPage() {
        JPanel page = createPageContainer();

        transactionModel = createTableModel(new String[]{
                "ACCOUNT NUMBER",
                "CUSTOMER NAME",
                "TRANSACTION DETAILS"
        });

        JTable table = createTable(transactionModel);

        JPanel card = createCard(16);

        card.setLayout(
                new BorderLayout(0, 15));

        card.setBorder(
                new EmptyBorder(20, 20, 20, 20));

        card.add(createSectionHeading(
                "Transaction ledger",
                "Recorded deposits, withdrawals and account activity."),
                BorderLayout.NORTH);

        card.add(
                createTableScroll(table),
                BorderLayout.CENTER);

        page.add(card, BorderLayout.CENTER);

        return page;
    }

    // REUSABLE COMPONENTS

    private JPanel createPageContainer() {
        JPanel page = new JPanel(new BorderLayout());

        page.setBackground(background());

        page.setBorder(
                new EmptyBorder(25, 28, 25, 28));

        return page;
    }

    private JPanel createCard(int radius) {
        RoundedPanel panel = new RoundedPanel(
                surface(), radius);

        panel.setBorder(
                BorderFactory.createLineBorder(borderColor()));

        return panel;
    }

    private JPanel createSectionHeading(
            String title,
            String subtitle) {

        JPanel panel = new JPanel();

        panel.setOpaque(false);

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel(title);

        heading.setForeground(textColor());
        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 15));

        JLabel description = new JLabel(subtitle);

        description.setForeground(muted());
        description.setFont(
                new Font("Segoe UI", Font.PLAIN, 10));

        panel.add(heading);
        panel.add(Box.createVerticalStrut(4));
        panel.add(description);

        return panel;
    }

    private JScrollPane createTableScroll(JTable table) {
        JScrollPane scroll = new JScrollPane(table);

        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setBackground(surface());

        scroll.getViewport().setBackground(surface());

        return scroll;
    }

    private DefaultTableModel createTableModel(
            String[] columns) {

        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(
                    int row,
                    int column) {

                return false;
            }
        };
    }

    private JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);

        table.setRowHeight(42);
        table.setFont(
                new Font("Segoe UI", Font.PLAIN, 11));

        table.setForeground(textColor());
        table.setBackground(surface());

        table.setSelectionBackground(
                darkMode
                        ? new Color(39, 75, 68)
                        : new Color(226, 245, 238));

        table.setSelectionForeground(textColor());
        table.setGridColor(borderColor());

        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);

        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFillsViewportHeight(true);

        table.setAutoCreateRowSorter(true);

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        table.getTableHeader().setPreferredSize(
                new Dimension(0, 42));

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 9));

        table.getTableHeader().setBackground(surfaceAlt());
        table.getTableHeader().setForeground(muted());

        table.getTableHeader().setReorderingAllowed(false);

        return table;
    }

    private JButton createPrimaryButton(String title) {
        JButton button = new JButton(title);

        button.setBackground(accent);
        button.setForeground(Color.WHITE);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 11));

        button.setFocusPainted(false);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.setBorder(
                new EmptyBorder(11, 16, 11, 16));

        return button;
    }

    private JButton createSecondaryButton(String title) {
        JButton button = new JButton(title);

        button.setBackground(surface());
        button.setForeground(textColor());

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 10));

        button.setFocusPainted(false);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(borderColor()),
                        new EmptyBorder(10, 13, 10, 13)));

        return button;
    }

    private JButton createDangerButton(String title) {
        JButton button = new JButton(title);

        button.setBackground(
                darkMode
                        ? new Color(75, 42, 43)
                        : new Color(255, 240, 238));

        button.setForeground(red());

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 10));

        button.setFocusPainted(false);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                darkMode
                                        ? new Color(103, 62, 62)
                                        : new Color(245, 220, 216)),
                        new EmptyBorder(10, 13, 10, 13)));

        return button;
    }

    private JButton createTextButton(String title) {
        JButton button = new JButton(title);

        button.setBackground(surface());
        button.setForeground(accent);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 10));

        button.setFocusPainted(false);

        button.setBorder(
                new EmptyBorder(7, 9, 7, 9));

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return button;
    }

    // REFRESH DATA

    private void refreshAllData() {
        Collection<Account> accounts =
                Main.bankService.getAllAccounts();

        double totalBalance = 0;

        savingsBalance = 0;
        currentBalance = 0;

        savingsCount = 0;
        currentCount = 0;

        int recentCount = 0;

        if (accountModel != null) {
            accountModel.setRowCount(0);
        }

        if (customerModel != null) {
            customerModel.setRowCount(0);
        }

        if (transactionModel != null) {
            transactionModel.setRowCount(0);
        }

        if (recentModel != null) {
            recentModel.setRowCount(0);
        }

        List<String> balanceNames = new ArrayList<>();
        List<Double> balanceValues = new ArrayList<>();

        for (Account account : accounts) {
            Customer customer = account.getCustomer();

            String type =
                    account instanceof SavingsAccount
                            ? "Savings"
                            : "Current";

            double balance = account.getBalance();

            totalBalance += balance;

            if (account instanceof SavingsAccount) {
                savingsCount++;
                savingsBalance += balance;

            } else if (account instanceof CurrentAccount) {
                currentCount++;
                currentBalance += balance;
            }

            if (accountModel != null) {
                accountModel.addRow(new Object[]{
                        account.getAccountNumber(),
                        customer.getCustomerId(),
                        customer.getName(),
                        customer.getEmail(),
                        type,
                        formatMoney(balance)
                });
            }

            if (customerModel != null) {
                customerModel.addRow(new Object[]{
                        customer.getCustomerId(),
                        customer.getName(),
                        customer.getEmail(),
                        customer.isKycVerified()
                                ? "Verified"
                                : "Not verified",
                        account.getAccountNumber(),
                        type
                });
            }

            balanceNames.add(account.getAccountNumber());
            balanceValues.add(balance);

            Object[] transactions =
                    account.getTransactions().toArray();

            for (int i = transactions.length - 1; i >= 0; i--) {
                Transaction transaction =
                        (Transaction) transactions[i];

                Object[] row = {
                        account.getAccountNumber(),
                        customer.getName(),
                        transaction.toString()
                };

                if (transactionModel != null) {
                    transactionModel.addRow(row);
                }

                if (recentModel != null && recentCount < 5) {
                    recentModel.addRow(row);
                    recentCount++;
                }
            }
        }

        if (totalAccountsLabel != null) {
            totalAccountsLabel.setText(
                    String.valueOf(accounts.size()));
        }

        if (totalBalanceLabel != null) {
            totalBalanceLabel.setText(
                    "BDT " + formatMoney(totalBalance));
        }

        if (savingsLabel != null) {
            savingsLabel.setText(
                    String.valueOf(savingsCount));
        }

        if (currentLabel != null) {
            currentLabel.setText(
                    String.valueOf(currentCount));
        }

        if (portfolioChart != null) {
            portfolioChart.setPortfolioData(
                    savingsCount, currentCount);
        }

        if (balanceChart != null) {
            balanceChart.setBalanceData(
                    balanceNames, balanceValues);
        }

        if (accountSearchField != null) {
            filterAccounts();
        }

        repaint();
    }

    // OPEN ACCOUNT

    private void openAccount() {
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField balanceField = new JTextField("1000");

        JComboBox<String> typeBox =
                new JComboBox<>(new String[]{
                        "Savings", "Current"
                });

        JCheckBox kycBox =
                new JCheckBox("KYC Verified", true);

        JPanel panel = new JPanel(
                new GridLayout(0, 2, 12, 12));

        panel.add(new JLabel("Customer name"));
        panel.add(nameField);

        panel.add(new JLabel("Email address"));
        panel.add(emailField);

        panel.add(new JLabel("Account type"));
        panel.add(typeBox);

        panel.add(new JLabel("Initial balance (BDT)"));
        panel.add(balanceField);

        panel.add(new JLabel("KYC verification"));
        panel.add(kycBox);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Create new account",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();

            if (name.isEmpty() || email.isEmpty()) {
                throw new IllegalArgumentException(
                        "Name and email are required.");
            }

            if (!email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

                throw new IllegalArgumentException(
                        "Please enter a valid email address.");
            }

            double balance =
                    parseAmount(balanceField.getText());

            if (!kycBox.isSelected()) {
                throw new IllegalArgumentException(
                        "KYC verification is required.");
            }

            int customerId = 1;

            for (Account account :
                    Main.bankService.getAllAccounts()) {

                customerId = Math.max(
                        customerId,
                        account.getCustomer().getCustomerId() + 1);
            }

            Customer customer =
                    new Customer(customerId, name, email, true);

            Main.bankService.openAccount(
                    customer,
                    typeBox.getSelectedItem().toString(),
                    balance);

            refreshAllData();

            JOptionPane.showMessageDialog(
                    this,
                    "The account has been created successfully.",
                    "Account created",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    // ACCOUNT SEARCH

    private Account findAccount(String number) {
        return Main.bankService.getAccount(number);
    }

    private String askAccountNumber(String title) {
        String number = JOptionPane.showInputDialog(
                this,
                "Enter the account number:",
                title,
                JOptionPane.QUESTION_MESSAGE);

        if (number == null) {
            return null;
        }

        number = number.trim();

        if (number.isEmpty()) {
            showError("Account number is required.");
            return null;
        }

        return number;
    }

    private void searchAccount() {
        String number = askAccountNumber("Find account");

        if (number == null) {
            return;
        }

        Account account = findAccount(number);

        if (account == null) {
            showError("Account not found.");
            return;
        }

        Customer customer = account.getCustomer();

        String type =
                account instanceof SavingsAccount
                        ? "Savings"
                        : "Current";

        JOptionPane.showMessageDialog(
                this,
                "ACCOUNT INFORMATION\n\n"
                        + "Account number: "
                        + account.getAccountNumber()
                        + "\nAccount type: " + type
                        + "\nBalance: BDT "
                        + formatMoney(account.getBalance())
                        + "\n\nCUSTOMER INFORMATION\n\n"
                        + "Customer ID: "
                        + customer.getCustomerId()
                        + "\nName: " + customer.getName()
                        + "\nEmail: " + customer.getEmail()
                        + "\nKYC verified: "
                        + customer.isKycVerified(),
                "Account details",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // DEPOSIT

    private void depositMoney() {
        String number = askAccountNumber("Deposit funds");

        if (number == null) {
            return;
        }

        Account account = findAccount(number);

        if (account == null) {
            showError("Account not found.");
            return;
        }

        JTextField amountField = new JTextField();

        JPanel panel = new JPanel(
                new GridLayout(0, 1, 6, 6));

        panel.add(new JLabel("Deposit amount (BDT)"));
        panel.add(amountField);
        panel.add(new JLabel("Example: 60000 or 60,000"));

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Deposit funds",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            double amount =
                    parseAmount(amountField.getText());

            String[] modes = {
                    "Cash", "Online", "Cheque"
            };

            String mode = (String) JOptionPane.showInputDialog(
                    this,
                    "Choose deposit method:",
                    "Deposit method",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    modes,
                    modes[0]);

            if (mode == null) {
                return;
            }

            account.deposit(amount, mode);

            refreshAllData();

            JOptionPane.showMessageDialog(
                    this,
                    "Deposit completed successfully.\n\n"
                            + "Account: " + number
                            + "\nDeposited: BDT "
                            + formatMoney(amount)
                            + "\nNew balance: BDT "
                            + formatMoney(account.getBalance()),
                    "Deposit successful",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    // WITHDRAW

    private void withdrawMoney() {
        String number = askAccountNumber("Withdraw funds");

        if (number == null) {
            return;
        }

        Account account = findAccount(number);

        if (account == null) {
            showError("Account not found.");
            return;
        }

        JTextField amountField = new JTextField();

        JPanel panel = new JPanel(
                new GridLayout(0, 1, 6, 6));

        panel.add(new JLabel("Withdrawal amount (BDT)"));
        panel.add(amountField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Withdraw funds",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            double amount =
                    parseAmount(amountField.getText());

            double balance = account.getBalance();

            if (account instanceof SavingsAccount
                    && balance - amount < 1000.0) {

                showError(
                        "Withdrawal denied!\n\n"
                                + "Savings accounts must maintain a minimum balance of BDT 1,000.\n\n"
                                + "Current balance: BDT "
                                + formatMoney(balance)
                                + "\nRequested withdrawal: BDT "
                                + formatMoney(amount)
                                + "\nMaximum withdrawable: BDT "
                                + formatMoney(
                                Math.max(0, balance - 1000.0)));

                return;
            }

            if (account instanceof CurrentAccount
                    && balance - amount < -5000.0) {

                showError(
                        "Withdrawal denied!\n\n"
                                + "Current account overdraft limit is BDT 5,000.");

                return;
            }

            account.withdraw(amount);

            refreshAllData();

            JOptionPane.showMessageDialog(
                    this,
                    "Withdrawal completed successfully.\n\n"
                            + "Withdrawn: BDT "
                            + formatMoney(amount)
                            + "\nRemaining balance: BDT "
                            + formatMoney(account.getBalance()),
                    "Withdrawal successful",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    // TRANSFER

    private void transferMoney() {
        JTextField senderField = new JTextField();
        JTextField receiverField = new JTextField();
        JTextField amountField = new JTextField();

        JPanel panel = new JPanel(
                new GridLayout(0, 2, 12, 12));

        panel.add(new JLabel("Sender account"));
        panel.add(senderField);

        panel.add(new JLabel("Receiver account"));
        panel.add(receiverField);

        panel.add(new JLabel("Amount (BDT)"));
        panel.add(amountField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Transfer funds",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String senderNumber =
                    senderField.getText().trim();

            String receiverNumber =
                    receiverField.getText().trim();

            if (senderNumber.isEmpty()
                    || receiverNumber.isEmpty()) {

                throw new IllegalArgumentException(
                        "Both account numbers are required.");
            }

            if (senderNumber.equalsIgnoreCase(receiverNumber)) {
                throw new IllegalArgumentException(
                        "Sender and receiver must be different accounts.");
            }

            Account sender = findAccount(senderNumber);
            Account receiver = findAccount(receiverNumber);

            if (sender == null || receiver == null) {
                throw new IllegalArgumentException(
                        "Sender or receiver account not found.");
            }

            double amount =
                    parseAmount(amountField.getText());

            double senderBalance = sender.getBalance();

            if (sender instanceof SavingsAccount
                    && senderBalance - amount < 1000.0) {

                throw new IllegalArgumentException(
                        "Transfer denied. Savings accounts must maintain a minimum balance of BDT 1,000.\n"
                                + "Maximum transferable: BDT "
                                + formatMoney(
                                Math.max(0, senderBalance - 1000.0)));
            }

            if (sender instanceof CurrentAccount
                    && senderBalance - amount < -5000.0) {

                throw new IllegalArgumentException(
                        "Transfer denied. Current account overdraft limit is BDT 5,000.");
            }

            int confirmation = JOptionPane.showConfirmDialog(
                    this,
                    "Confirm this transfer?\n\n"
                            + "From: " + senderNumber
                            + "\nTo: " + receiverNumber
                            + "\nAmount: BDT "
                            + formatMoney(amount),
                    "Confirm transfer",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (confirmation != JOptionPane.YES_OPTION) {
                return;
            }

            sender.withdraw(amount);

            try {
                receiver.deposit(
                        amount,
                        "Transfer from " + senderNumber);

            } catch (RuntimeException e) {

                try {
                    sender.deposit(
                            amount,
                            "Transfer reversal");

                } catch (RuntimeException reversalError) {
                    e.addSuppressed(reversalError);
                }

                throw new IllegalStateException(
                        "Receiver deposit failed. Please check both account balances.",
                        e);
            }

            refreshAllData();

            JOptionPane.showMessageDialog(
                    this,
                    "Transfer completed successfully.\n\n"
                            + "Sender: " + senderNumber
                            + "\nReceiver: " + receiverNumber
                            + "\nAmount: BDT "
                            + formatMoney(amount)
                            + "\nSender balance: BDT "
                            + formatMoney(sender.getBalance())
                            + "\nReceiver balance: BDT "
                            + formatMoney(receiver.getBalance()),
                    "Transfer successful",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    // CLOSE ACCOUNT

    private void closeAccount() {
        String number = askAccountNumber("Close account");

        if (number == null) {
            return;
        }

        Account account = findAccount(number);

        if (account == null) {
            showError("Account not found.");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to close this account?\n\n"
                        + "Account: " + account.getAccountNumber()
                        + "\nCustomer: "
                        + account.getCustomer().getName()
                        + "\nBalance: BDT "
                        + formatMoney(account.getBalance()),
                "Confirm account closure",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            Main.bankService.closeAccount(number);

            refreshAllData();

            JOptionPane.showMessageDialog(
                    this,
                    "Account closed successfully.",
                    "Account closed",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message == null || message.trim().isEmpty()
                        ? "An unexpected error occurred."
                        : message,
                "SmartBank notification",
                JOptionPane.ERROR_MESSAGE);
    }

    // CHARTS

    private class ChartPanel extends JPanel {

        private final boolean donut;

        private int savingsValue;
        private int currentValue;

        private List<String> accountNames =
                new ArrayList<>();

        private List<Double> accountBalances =
                new ArrayList<>();

        ChartPanel(boolean donut) {
            this.donut = donut;

            setOpaque(false);

            setPreferredSize(
                    new Dimension(400, 220));
        }

        void setPortfolioData(int savings, int current) {
            savingsValue = savings;
            currentValue = current;
            repaint();
        }

        void setBalanceData(
                List<String> names,
                List<Double> balances) {

            accountNames = new ArrayList<>(names);
            accountBalances = new ArrayList<>(balances);

            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);

            Graphics2D g =
                    (Graphics2D) graphics.create();

            g.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            if (donut) {
                drawDonutChart(g);
            } else {
                drawBalanceChart(g);
            }

            g.dispose();
        }

        private void drawDonutChart(Graphics2D g) {
            int total = savingsValue + currentValue;

            int diameter = Math.min(
                    150, getHeight() - 28);

            int x = 25;

            int y = Math.max(
                    8, (getHeight() - diameter) / 2);

            if (total == 0) {
                g.setColor(borderColor());
                g.setStroke(new BasicStroke(17));

                g.drawOval(x, y, diameter, diameter);

                g.setStroke(new BasicStroke(1));

                g.setColor(muted());
                g.setFont(
                        new Font("Segoe UI", Font.BOLD, 11));

                drawCentered(
                        g,
                        "No accounts",
                        x + diameter / 2,
                        y + diameter / 2 + 4);

            } else {
                int savingsAngle = (int) Math.round(
                        360.0 * savingsValue / total);

                int currentAngle = 360 - savingsAngle;

                g.setColor(blue);

                g.fill(new Arc2D.Double(
                        x, y, diameter, diameter,
                        90, savingsAngle, Arc2D.PIE));

                g.setColor(accent);

                g.fill(new Arc2D.Double(
                        x, y, diameter, diameter,
                        90 + savingsAngle,
                        currentAngle,
                        Arc2D.PIE));

                int inner = (int) (diameter * 0.60);

                g.setColor(surface());

                g.fillOval(
                        x + (diameter - inner) / 2,
                        y + (diameter - inner) / 2,
                        inner,
                        inner);

                g.setColor(textColor());

                g.setFont(
                        new Font("Segoe UI", Font.BOLD, 19));

                drawCentered(
                        g,
                        String.valueOf(total),
                        x + diameter / 2,
                        y + diameter / 2 + 2);

                g.setColor(muted());

                g.setFont(
                        new Font("Segoe UI", Font.PLAIN, 9));

                drawCentered(
                        g,
                        "ACCOUNTS",
                        x + diameter / 2,
                        y + diameter / 2 + 17);
            }

            int legendX = x + diameter + 30;
            int legendY = y + 35;

            drawLegend(
                    g, legendX, legendY,
                    blue, "Savings", savingsValue);

            drawLegend(
                    g, legendX, legendY + 48,
                    accent, "Current", currentValue);
        }

        private void drawLegend(
                Graphics2D g,
                int x,
                int y,
                Color color,
                String label,
                int value) {

            g.setColor(color);

            g.fillRoundRect(
                    x, y, 11, 11, 4, 4);

            g.setColor(textColor());

            g.setFont(
                    new Font("Segoe UI", Font.BOLD, 11));

            g.drawString(label, x + 19, y + 10);

            g.setColor(muted());

            g.setFont(
                    new Font("Segoe UI", Font.PLAIN, 10));

            g.drawString(
                    value + " account(s)",
                    x + 19,
                    y + 27);
        }

        private void drawBalanceChart(Graphics2D g) {
            int count = Math.min(
                    accountNames.size(), 5);

            if (count == 0) {
                g.setColor(muted());

                g.setFont(
                        new Font("Segoe UI", Font.PLAIN, 12));

                drawCentered(
                        g,
                        "No account data available",
                        getWidth() / 2,
                        getHeight() / 2);

                return;
            }

            double max = 0;

            for (int i = 0; i < count; i++) {
                max = Math.max(
                        max,
                        Math.abs(accountBalances.get(i)));
            }

            if (max == 0) {
                max = 1;
            }

            int left = 105;
            int right = 85;
            int top = 13;

            int rowHeight = Math.max(
                    31,
                    (getHeight() - top - 10) / count);

            int barWidth = Math.max(
                    40,
                    getWidth() - left - right);

            for (int i = 0; i < count; i++) {
                int y = top + i * rowHeight;

                double balance = accountBalances.get(i);

                String name = accountNames.get(i);

                if (name.length() > 13) {
                    name = name.substring(0, 12) + "…";
                }

                g.setColor(muted());

                g.setFont(
                        new Font("Segoe UI", Font.PLAIN, 9));

                g.drawString(name, 0, y + 15);

                int width = (int) (
                        Math.abs(balance) / max * barWidth);

                g.setColor(surfaceAlt());

                g.fillRoundRect(
                        left, y + 2,
                        barWidth, 13,
                        7, 7);

                g.setColor(
                        balance < 0 ? red() : accent);

                g.fillRoundRect(
                        left, y + 2,
                        Math.max(3, width),
                        13,
                        7, 7);

                g.setColor(textColor());

                g.setFont(
                        new Font("Segoe UI", Font.BOLD, 9));

                String value = formatMoney(balance);

                FontMetrics fm = g.getFontMetrics();

                int valueX = Math.min(
                        left + barWidth + 7,
                        getWidth() - fm.stringWidth(value));

                g.drawString(value, valueX, y + 14);
            }
        }

        private void drawCentered(
                Graphics2D g,
                String text,
                int centerX,
                int baselineY) {

            FontMetrics metrics = g.getFontMetrics();

            g.drawString(
                    text,
                    centerX - metrics.stringWidth(text) / 2,
                    baselineY);
        }
    }

    // FADE ANIMATION PANEL

    private static class FadePanel extends JPanel {

        private float alpha = 1f;

        private Timer fadeTimer;

        FadePanel() {
            super(new CardLayout());

            setOpaque(true);
        }

        void animateFade() {
            if (fadeTimer != null
                    && fadeTimer.isRunning()) {

                fadeTimer.stop();
            }

            alpha = 0f;

            fadeTimer = new Timer(15, e -> {
                alpha += 0.10f;

                if (alpha >= 1f) {
                    alpha = 1f;
                    fadeTimer.stop();
                }

                repaint();
            });

            fadeTimer.start();
        }

        @Override
        protected void paintChildren(Graphics graphics) {
            Graphics2D g =
                    (Graphics2D) graphics.create();

            g.setComposite(
                    AlphaComposite.getInstance(
                            AlphaComposite.SRC_OVER,
                            Math.max(
                                    0f,
                                    Math.min(1f, alpha))));

            super.paintChildren(g);

            g.dispose();
        }
    }

    // ROUNDED PANEL

    private static class RoundedPanel extends JPanel {

        private final Color panelColor;
        private final int radius;

        RoundedPanel(Color panelColor, int radius) {
            this.panelColor = panelColor;
            this.radius = radius;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g =
                    (Graphics2D) graphics.create();

            g.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g.setColor(panelColor);

            g.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    radius,
                    radius);

            g.dispose();

            super.paintComponent(graphics);
        }
    }
}
