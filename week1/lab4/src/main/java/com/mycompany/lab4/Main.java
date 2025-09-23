package com.mycompany.lab4;

import controller.EquationController;
import model.EquationSolver;
import view.EquationView;

public class Main {
    public static void main(String[] args) {
        EquationSolver solver = new EquationSolver();
        EquationView view = new EquationView();
        EquationController controller = new EquationController(solver, view);

        controller.start();
    }
}
