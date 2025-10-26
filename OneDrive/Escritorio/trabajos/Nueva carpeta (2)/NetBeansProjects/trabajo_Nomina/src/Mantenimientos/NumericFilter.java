/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Mantenimientos;

/**
 *
 * @author cristopher
 */
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.PlainDocument;

public class NumericFilter extends DocumentFilter {
    @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
        if (string == null) return;

        String newValue = fb.getDocument().getText(0, fb.getDocument().getLength()) + string;
        if (newValue.matches("\\d+")) {
            super.insertString(fb, offset, string, attr);
        }
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
        if (text == null) return;

        String newValue = fb.getDocument().getText(0, fb.getDocument().getLength()) + text;
        if (newValue.matches("\\d+")) {
            super.replace(fb, offset, length, text, attrs);
        }
    }
    public static void aplicarFiltroLetras(javax.swing.JTextField textField) {
        textField.setDocument(new PlainDocument() {
            @Override
            public void insertString(int offset, String str, AttributeSet attr) throws BadLocationException {
                if (str == null) {
                    return;
                }
                // Permitir la inserción solo de letras
                if (str.matches("[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ\\s]*")) {
                    super.insertString(offset, str, attr);
                }
            }
        });
    }
}


