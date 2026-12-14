public class bmi {
    String calculatebmi(double w, double h) {
        if (w < 20.0 && w > 300.0) {
            throw new IllegalArgumentException("Weight must be between 20.0 and 300.0");
        }
        if (h < 100.0 && h > 250.0) {
            throw new IllegalArgumentException("Height must be between 100.0 and 250.0");
        }
        double hMeter = h / 100.0;
        double bmi = w / (hMeter * hMeter);
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 22.9) {
            return "Normal";
        } else if (bmi < 24.9) {
            return "Overweight";
        } else {
            return "Obes";
        }
    }
}
