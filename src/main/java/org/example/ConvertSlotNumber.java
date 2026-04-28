package org.example;

public class ConvertSlotNumber {
}
static int getRowFromSlot(int slot) {
    return (slot - 1) / 3;
}

static int getColFromSlot(int slot) {
    return (slot - 1) % 3;
}

