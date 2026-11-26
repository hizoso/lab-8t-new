package ua.opnu;

public class Printer {

    // Узагальнений метод: друкує елементи масиву будь-якого посилального типу
    public <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
