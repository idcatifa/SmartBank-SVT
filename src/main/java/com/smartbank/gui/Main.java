
package com.smartbank.gui;

import com.formdev.flatlaf.FlatLightLaf;
import com.smartbank.service.SmartBankService;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static final Color DARK_GREEN =
            new Color(20, 55, 43);

    public static final Color GOLD =
            new Color(190, 157, 99);

    public static final Color BACKGROUND =
            new Color(246, 247, 243);

    public static final Color WHITE = Color.WHITE;

    public static final Color TEXT =
            new Color(43, 55, 49);

    public static SmartBankService bankService =
            new SmartBankService();

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            System.err.println(
                    "Could not initialize FlatLaf."
            );
        }

        SwingUtilities.invokeLater(() -> {
            MainDashboard dashboard =
                    new MainDashboard();

            dashboard.setVisible(true);
        });
    }
}
