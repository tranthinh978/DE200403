package controller;

import model.LinearSearch;
import view.LinearSearchView;

public class LinearSearchController {
    private final LinearSearch model;
    private final LinearSearchView view;

    public LinearSearchController(LinearSearch model, LinearSearchView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        int size = view.getInt("Enter number of array: ");
        int maxValue = view.getInt("Enter max value of element: ");
        int target = view.getInt("Enter search number: ");

        model.generateArray(size, maxValue);
        int[] arr = model.getArray();

        view.displayArray(arr);
        int[] positions = model.search(target);
        view.displayResult(target, positions);
    }
}
