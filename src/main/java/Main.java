public class Main {
    public static void main(String[] args) {

        BmiService service = new BmiService();

        int index;
        double weightKgDate;
        double heightMetrData;

        weightKgDate = 98;
        heightMetrData = 1.87;
        index = service.calculate(weightKgDate, heightMetrData);
        System.out.println("Индекс массы тела - " + index);

        weightKgDate = 100;
        heightMetrData = 1.75;
        index = service.calculate(weightKgDate, heightMetrData);
        System.out.println("Индекс массы тела - " + index);

        weightKgDate = 75;
        heightMetrData = 1.65;
        index = service.calculate(weightKgDate, heightMetrData);
        System.out.println("Индекс массы тела - " + index);
    }


}
