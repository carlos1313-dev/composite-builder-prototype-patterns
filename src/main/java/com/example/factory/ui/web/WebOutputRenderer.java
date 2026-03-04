/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.factory.ui.web;

import com.example.factory.ui.Output;

/**
 * @author dev.nicolasruin & sangr
 * Web output renderer.
 * Uses the SAME shared output adapters as Console and Swing.
 *
 * render() stores the result internally; the controller then calls
 * getFormattedString() or getTruncatedInt() to build the HTTP response.
 */
public class WebOutputRenderer implements Output {

    // Shared adapters — same ones used by Console and Swing
//    private final OutputAdapter<String>  stringAdapter = new ResultToStringAdapter();
//    private final OutputAdapter<Integer> intAdapter    = new ResultToIntAdapter();

    private String lastResult;

    @Override
    public void render(String result,String description) {
        this.lastResult = result;
    }
    
    public String getLastResult() {
        return lastResult;
    }

}
