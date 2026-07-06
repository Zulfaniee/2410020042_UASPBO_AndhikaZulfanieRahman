package com.mycompany.toko;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JPasswordField;

public class TemaGelap {

    public static void aktifkan(Container c) {

        c.setBackground(new Color(35, 35, 35));

        for (Component comp : c.getComponents()) {

            if (comp instanceof JPanel panel) {

                panel.setBackground(new Color(35,35,35));
                aktifkan(panel);

            }

            if (comp instanceof JLabel label) {

                label.setForeground(Color.WHITE);

            }

            if (comp instanceof JButton button) {

                button.setBackground(new Color(60,60,60));
                button.setForeground(Color.WHITE);

            }

            if (comp instanceof JTextField text) {

                text.setBackground(new Color(50,50,50));
                text.setForeground(Color.WHITE);
                text.setCaretColor(Color.WHITE);

            }

            if (comp instanceof JPasswordField pass) {

                pass.setBackground(new Color(50,50,50));
                pass.setForeground(Color.WHITE);
                pass.setCaretColor(Color.WHITE);

            }

            if (comp instanceof JScrollPane scroll) {

                scroll.getViewport().setBackground(new Color(35,35,35));

            }

            if (comp instanceof JTable table) {

                table.setBackground(new Color(45,45,45));
                table.setForeground(Color.WHITE);

                table.setSelectionBackground(new Color(0,120,215));
                table.setSelectionForeground(Color.WHITE);

                table.getTableHeader().setBackground(new Color(60,60,60));
                table.getTableHeader().setForeground(Color.WHITE);

            }

        }

    }

}