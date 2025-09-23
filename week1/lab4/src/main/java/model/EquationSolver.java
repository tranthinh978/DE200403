package model;

import java.util.ArrayList;
import java.util.List;

public class EquationSolver {

    // Giải phương trình bậc nhất ax + b = 0
    public List<Float> calculateEquation(float a, float b) {
        List<Float> result = new ArrayList<>();
        if (a == 0) {
            if (b == 0) return result;   // vô số nghiệm → empty list
            else return null;            // vô nghiệm → null
        }
        result.add(-b / a);
        return result;
    }

    // Giải phương trình bậc hai ax^2 + bx + c = 0
    public List<Float> calculateQuadraticEquation(float a, float b, float c) {
        List<Float> result = new ArrayList<>();
        if (a == 0) return calculateEquation(b, c); // giảm bậc về bậc nhất

        float delta = b * b - 4 * a * c;
        if (delta < 0) return null; // vô nghiệm
        if (delta == 0) {
            result.add(-b / (2 * a));
        } else {
            float x1 = (float) ((-b + Math.sqrt(delta)) / (2 * a));
            float x2 = (float) ((-b - Math.sqrt(delta)) / (2 * a));
            result.add(x1);
            result.add(x2);
        }
        return result;
    }

    // Kiểm tra chẵn
    public boolean isEven(float n) {
        return n % 2 == 0;
    }

    // Kiểm tra lẻ
    public boolean isOdd(float n) {
        return n % 2 != 0;
    }

    // Kiểm tra chính phương
    public boolean isPerfectSquare(float n) {
        if (n < 0) return false;
        int sqrt = (int) Math.sqrt(n);
        return sqrt * sqrt == n;
    }
}
