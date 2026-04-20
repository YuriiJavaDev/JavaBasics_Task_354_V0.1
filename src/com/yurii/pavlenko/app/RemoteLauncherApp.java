package com.yurii.pavlenko.app;

import com.yurii.pavlenko.remote.modules.MultiAction;

/**
 * Demonstrates the unified action execution.
 */
public class RemoteLauncherApp {

    public static void main(String[] args) {
        // Direct instantiation of the multi-interface object
        MultiAction action = new MultiAction();

        // Calling the method that covers both contracts
        action.doAction();
    }
}