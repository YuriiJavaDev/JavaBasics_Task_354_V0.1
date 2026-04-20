package com.yurii.pavlenko.remote.modules;

import com.yurii.pavlenko.remote.contracts.InterfaceA;
import com.yurii.pavlenko.remote.contracts.InterfaceB;

/**
 * A class that fulfills two different contracts with a single implementation.
 */
public class MultiAction implements InterfaceA, InterfaceB {

    /**
     * This single implementation satisfies both InterfaceA and InterfaceB.
     */
    @Override
    public void doAction() {
        System.out.println("Action performed for both interfaces.");
    }
}