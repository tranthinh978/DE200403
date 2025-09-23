
package com.mycompany.lab3;

import controller.ConverterController;
import model.BaseConverter;
import view.ConverterView;

public class Main {
    public static void main(String[] args) {
        BaseConverter model = new BaseConverter();
        ConverterView view = new ConverterView();
        ConverterController controller = new ConverterController(model, view);

        controller.start();
    }
}
