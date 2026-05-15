package com.example.pub;

import com.example.pub.workflow.PubWorkflowExecutor;

public class Main {

    public static void main(String[] args) {
        PubWorkflowExecutor executor = new PubWorkflowExecutor();

        try {
            executor.run();
        } catch (RuntimeException e) {
            System.err.println("Error executing workflow: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
