package com.mycompany.lab2.Main;

import controller.LinearSearchController;
import model.LinearSearch;
import view.LinearSearchView;

public class Main {
    public static void main(String[] args) {
        LinearSearch model = new LinearSearch();
        LinearSearchView view = new LinearSearchView();
        LinearSearchController controller = new LinearSearchController(model, view);

        controller.start();
    }
}