


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HumanIMB human = new HumanIMB(80, 1.52);
        System.out.println(human.getResult());
    }
}

class HumanIMB {

    private double weight;   // Weight in kg
    private double height;   // Height in meters

    public HumanIMB(double weight, double height) {
        this.weight = weight;
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double calculateBMI() {
        return weight / (height * height);
    }

    public String getResult() {
        double bmi = calculateBMI();

        if (bmi < 18.5) return "Deficit";
        if (bmi < 25) return "Norm";
        if (bmi < 30) return "Warning!";
        return "Fat";
    }
}