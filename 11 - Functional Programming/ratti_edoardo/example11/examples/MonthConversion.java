package example11.examples;

interface NumToMonth {
    String convertToMonth(int n);
}

public class MonthConversion {
    record NumToMonthImpl(String[] months // captured value
    ) implements NumToMonth {
        @Override
        public String convertToMonth(int n) {
            return months[n - 1];
        }
    }

    static NumToMonth getConverter() {
        String[] months = {
                "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        return new NumToMonthImpl(months);
    }

    public static void main(String[] args) {
        System.out.println(getConverter().convertToMonth(1)); // Jan
    }
}