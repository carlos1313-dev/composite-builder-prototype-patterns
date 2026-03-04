/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.factory.ui.console;

import com.example.factory.adapter.input.InputAdapter;
import com.example.factory.adapter.input.StringToDoubleAdapter;
import com.example.factory.adapter.input.IntegerToDoubleAdapter;
import com.example.factory.ui.Input;
import java.util.Scanner;

/**
 * @author dev.nicolasrin & sangr
 * Console input handler.
 * Uses adapters to convert user input (String) into double[],
 * and also demonstrates integer input via IntegerToDoubleAdapter.
 */
public class ConsoleInputHandler implements Input {

    private final Scanner scanner = new Scanner(System.in);

    // Adapter: String "a,b" → double[]
    //private final InputAdapter<String> stringAdapter = new StringToDoubleAdapter();

    // Adapter: int[] → double[] (demo: could come from another system)
    //private final InputAdapter<int[]> intAdapter = new IntegerToDoubleAdapter();

    @Override
    public String getInput(String description) {
    	//description says what do you want to read
        System.out.println(description);
        String option = scanner.nextLine().trim();
        return option;
    }


//    @Override
//    public String getOperationType() {
//        System.out.print("Operación (add / subtract / multiplication / division): ");
//        return scanner.nextLine().trim();
//    }
}