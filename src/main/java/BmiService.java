public class BmiService {

    public int calculate(double weightKg, double heightMetr) {

        double indexBmi;

        double scrHeightMetr = heightMetr * heightMetr;

        indexBmi = (int) (weightKg / scrHeightMetr);

        return (int) indexBmi;
    }
}
