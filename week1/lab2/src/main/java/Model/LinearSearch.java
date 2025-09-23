package model;

import java.util.Random;

public class LinearSearch {
    private int[] array;

    // Sinh mảng ngẫu nhiên
    public void generateArray(int size, int maxValue) {
        Random rand = new Random();
        array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = rand.nextInt(maxValue + 1);
        }
    }

    // Lấy mảng
    public int[] getArray() {
        return array;
    }

    // Linear search: trả về mảng index tìm thấy
    public int[] search(int target) {
        int count = 0;
        for (int num : array) {
            if (num == target) count++;
        }
        if (count == 0) return new int[0];

        int[] positions = new int[count];
        int idx = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                positions[idx++] = i;
            }
        }
        return positions;
    }
}
