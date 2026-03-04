package com.example.factory.ui.web;

import com.example.factory.adapter.input.InputAdapter;
import com.example.factory.adapter.input.IntegerToDoubleAdapter;
import com.example.factory.adapter.input.StringToDoubleAdapter;
import com.example.factory.ui.Input;

/**
 * @author dev.nicolasrin & sangr
 * Web input handler.
 * The HTTP request arrives as a raw String (e.g. "3.5,2").
 * Adapters convert it to double[] — same shared adapters used by Console and Swing.
 *
 * inputMode "string"  → StringToDoubleAdapter  (e.g. "3.5,2")
 * inputMode "integer" → IntegerToDoubleAdapter  (e.g. "4,7" parsed as ints first)
 */
public class WebInputHandler implements Input {

    private final String input;
    private final String inputMode;   // "string" | "integer"
    private final String operationType;

    // Shared adapters — same ones used by Console and Swing
//    private final InputAdapter<String> stringAdapter = new StringToDoubleAdapter();
//    private final InputAdapter<int[]>  intAdapter    = new IntegerToDoubleAdapter();

    public WebInputHandler(String input, String inputMode, String operationType) {
        this.input      = input;
        this.inputMode     = inputMode;
        this.operationType = operationType;
    }

    @Override
    public String getInput(String description) {
    	return input;
        // Default: StringToDoubleAdapter
//        return stringAdapter.adapt(rawInput);
    }

//    @Override
//    public String getOperationType() {
//        return operationType;
//    }
}
