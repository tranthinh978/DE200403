package controller;

import model.EquationSolver;
import view.EquationView;

import java.util.ArrayList;
import java.util.List;

public class EquationController {
    private final EquationSolver solver;
    private final EquationView view;

    public EquationController(EquationSolver solver, EquationView view) {
        this.solver = solver;
        this.view = view;
    }

    public void start() {
        while (true) {
            view.showMenu();
            int choice = view.getChoice();

            switch (choice) {
                case 1:
                    handleLinear();
                    break;
                case 2:
                    handleQuadratic();
                    break;
                case 3:
                    return; // Exit
            }
        }
    }

    private void handleLinear() {
        System.out.println("----- Calculate Equation -----");
        float a = view.getFloat("Enter A: ");
        float b = view.getFloat("Enter B: ");

        List<Float> result = solver.calculateEquation(a, b);
        view.showResultEquation(result);

        List<Float> odd = new ArrayList<>();
        List<Float> even = new ArrayList<>();
        List<Float> square = new ArrayList<>();

        float[] arr = {a, b};
        for (float n : arr) {
            if (solver.isEven(n)) even.add(n);
            if (solver.isOdd(n)) odd.add(n);
            if (solver.isPerfectSquare(n)) square.add(n);
        }

        view.showNumbers(odd, "Odd Number(s)");
        view.showNumbers(even, "Even Number(s)");
        view.showNumbers(square, "Perfect Square(s)");
    }

    private void handleQuadratic() {
        System.out.println("----- Calculate Quadratic Equation -----");
        float a = view.getFloat("Enter A: ");
        float b = view.getFloat("Enter B: ");
        float c = view.getFloat("Enter C: ");

        List<Float> result = solver.calculateQuadraticEquation(a, b, c);
        view.showResultEquation(result);

        List<Float> odd = new ArrayList<>();
        List<Float> even = new ArrayList<>();
        List<Float> square = new ArrayList<>();

        float[] arr = {a, b, c};
        for (float n : arr) {
            if (solver.isEven(n)) even.add(n);
            if (solver.isOdd(n)) odd.add(n);
            if (solver.isPerfectSquare(n)) square.add(n);
        }

        view.showNumbers(odd, "Odd Number(s)");
        view.showNumbers(even, "Even Number(s)");
        view.showNumbers(square, "Perfect Square(s)");
    }
}
