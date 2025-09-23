package controller;

import model.BaseConverter;
import view.ConverterView;

public class ConverterController {
    private final BaseConverter model;
    private final ConverterView view;

    public ConverterController(BaseConverter model, ConverterView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        boolean running = true;
        while (running) {
            view.showMenu();
            int baseFromChoice = view.getChoice("Please choose input base: ");
            int baseToChoice = view.getChoice("Please choose output base: ");

            int baseFrom = getBase(baseFromChoice);
            int baseTo = getBase(baseToChoice);

            String number = view.getNumber("Enter number: ");
            String result = model.convert(number, baseFrom, baseTo);

            view.showResult(result);
            running = view.askContinue();
        }
    }

    private int getBase(int choice) {
        return switch (choice) {
            case 1 -> 2;
            case 2 -> 10;
            case 3 -> 16;
            default -> 10;
        };
    }
}
