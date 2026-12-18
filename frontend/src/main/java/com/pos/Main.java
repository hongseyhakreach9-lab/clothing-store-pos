
package com.pos;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import com.formdev.flatlaf.FlatLightLaf;
import com.pos.view.product.ProductManagementPanel;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            FlatLightLaf.setup();

            JFrame frame = new JFrame("Clothing Store POS");

            frame.setSize(1000, 650);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            JTabbedPane tabs = new JTabbedPane();

            JPanel homePanel = new JPanel(new BorderLayout(10, 10));

            homePanel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
            );

            JLabel title = new JLabel(
                "Clothing Store POS System",
                SwingConstants.CENTER
            );

            title.setFont(new Font("SansSerif", Font.BOLD, 28));

            JLabel subtitle = new JLabel(
                "Welcome to our Point of Sale System",
                SwingConstants.CENTER
            );

            subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 16)
            );

            homePanel.add(title, BorderLayout.CENTER);
            homePanel.add(subtitle, BorderLayout.SOUTH);

            tabs.addTab("Home", homePanel);

            tabs.addTab(
                "Product Management",
                new ProductManagementPanel()
            );

            frame.add(tabs);
            frame.setVisible(true);
        });
    }
}


