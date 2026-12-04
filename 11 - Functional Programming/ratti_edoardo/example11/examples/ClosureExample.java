package example11.examples;


public class ClosureExample {
    @FunctionalInterface
    interface NumToMonth {
        String convertToMonth(int x);
    }

    static NumToMonth getConverter() {
        String[] months = {
                "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        return n -> months[n - 1];
    }

    public static void main(String[] args) {
        NumToMonth converter = getConverter();
        String month = converter.convertToMonth(8);
        System.out.println(month);   // Aug
    }
}
