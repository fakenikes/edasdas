public class Main {
    public static void main(String[] args) {

        Date d1 = new Date(3, 10, 2024);
        Date d2 = new Date(12, 25, 2024);

        System.out.println(d1); // 03/10/2024
        System.out.println(d1.before(d2)); // true
        System.out.println(d1.daysSinceBeginYear());
        System.out.println(d1.daysUntilEndYear());
        System.out.println(d1.daysBetween(d2));
    }
}