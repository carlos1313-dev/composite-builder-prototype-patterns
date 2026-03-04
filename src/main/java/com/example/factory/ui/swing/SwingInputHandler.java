/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.factory.ui.swing;


import com.example.factory.adapter.input.InputAdapter;
import com.example.factory.adapter.input.StringToDoubleAdapter;
import com.example.factory.adapter.input.IntegerToDoubleAdapter;
import com.example.factory.ui.Input;
import javax.swing.JOptionPane;

/**
 * @author dev.nicolasrin & sangr
 * Swing input handler.
 * Uses the SAME shared adapters as ConsoleInputHandler —
 * the adapters are environment agnostic (they only convert data types).
 */
public class SwingInputHandler implements Input {

    // Shared adapters — same ones used by ConsoleInputHandler
//    private final InputAdapter<String> stringAdapter = new StringToDoubleAdapter();
//    private final InputAdapter<int[]>  intAdapter    = new IntegerToDoubleAdapter();

    @Override
    public String getInput(String description) {

            // IntegerToDoubleAdapter
            String input = JOptionPane.showInputDialog(description);
            return input;
    }

//    @Override
//    public String getOperationType() {
//        String[] ops = {"add", "subtract", "multiplication", "division"};
//        String op = (String) JOptionPane.showInputDialog(
//            null,
//            "Selecciona la operación:",
//            "Operación",
//            JOptionPane.QUESTION_MESSAGE,
//            null, ops, ops[0]
//        );
//        if (op == null)
//            throw new IllegalStateException("Operación cancelada por el usuario.");
//        return op;
//    }//hola
}