package main;

import view.RadioInfo;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RadioInfo frame = new RadioInfo();
            frame.setVisible(true);
        });
    }
}
