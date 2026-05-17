package Session08.b3;

public class CurrencyConverter {
    private static double rate;     //khogn truy cap truc tiep bien thuoc tinh nay dc
    //
    public static void setRate(double rate) {
        if (rate <= 0) System.err.println("Tỉ lệ quy đổi phải dung");
        CurrencyConverter.rate = rate;
    }
    //
    public static double getRate() {
        return rate;
    }
    //
    public static double toUSD(int vnd) {
        return (double) vnd / rate;
    }
    public static String formatUSD(double usd) {
        return String.format("$%.2f", usd);
    }
    public static void main(String[] args) {
        CurrencyConverter.setRate(25450.0);

        int myVnd = 500000;
        double result = CurrencyConverter.toUSD(myVnd);

        System.out.println("Số tiền VND: " + myVnd);
        System.out.println("Quy đổi sang USD: " + CurrencyConverter.formatUSD(result));
    }
}
