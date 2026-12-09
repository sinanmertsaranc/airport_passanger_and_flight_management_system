/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 03.12.2026
 */

public class BoardingStack {

    private class RecordStack {
        BoardingRecord recordData;
        RecordStack link;

        RecordStack(BoardingRecord recordData) {
            this.recordData = recordData;
            this.link = null;
        }
    }

    private RecordStack lastRecord;
    public BoardingStack(){this.lastRecord = null;}

    public boolean topChecker(){return (this.lastRecord == null);}

    // For add a drop record
    public void push(BoardingRecord record) {
        RecordStack newStack = new RecordStack(record);
        if (newStack == null){
            System.out.println("Heap is full.");
            return;
        }
        newStack.recordData = record;
        newStack.link= this.lastRecord;
        this.lastRecord = newStack;
    }

    // For delete and return deleted record
    public BoardingRecord pop() {
        if (topChecker()) {
            System.out.println("Stack is empty.");
            return null;
        }
        BoardingRecord deletedRecord =this.lastRecord.recordData;
        this.lastRecord = this.lastRecord.link;
        return deletedRecord;
    }

    // To show last record
    public BoardingRecord peek() {
        if (topChecker()) {
            return null;
        }
        return this.lastRecord.recordData;
    }

    // Print all drop records
    public void printStack() {
        if (topChecker()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Current Boarding Stack:");
        RecordStack current = this.lastRecord;
        while (current!=null) {
            System.out.println(current.recordData);
            current = current.link;
        }
        System.out.print("\n");
    }
}