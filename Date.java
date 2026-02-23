public class Date {

    private int month;
    private int day;
    private int year;

  
    private static final int[] DAYS_IN_MONTH = {
        31, // Jan
        28, // Feb
        31, // Mar
        30, // Apr
        31, // May
        30, // Jun
        31, // Jul
        31, // Aug
        30, // Sep
        31, // Oct
        30, // Nov
        31  // Dec
    };


    public Date(int month, int day, int year) {
        if (!isValidDate(month, day, year)) {
            throw new IllegalArgumentException("Data inválida");
        }
        this.month = month;
        this.day = day;
        this.year = year;
    }

 
    public int month() {
        return month;
    }

    public int day() {
        return day;
    }

    public int year() {
        return year;
    }

   
    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", month, day, year);
    }

   
    public boolean before(Date other) {
        if (this.year != other.year) {
            return this.year < other.year;
        }
        if (this.month != other.month) {
            return this.month < other.month;
        }
        return this.day < other.day;
    }


    public int daysSinceBeginYear() {
        int total = 0;

        for (int i = 1; i < month; i++) {
            total += getDaysInMonth(i, year);
        }

        total += day;

        return total;
    }


    public int daysUntilEndYear() {
        int totalDaysYear = isLeapYear(year) ? 366 : 365;
        return totalDaysYear - daysSinceBeginYear();
    }

  
    public int daysBetween(Date other) {
        return Math.abs(this.toAbsoluteDays() - other.toAbsoluteDays());
    }


    private boolean isValidDate(int month, int day, int year) {
        if (year < 1 || month < 1 || month > 12) {
            return false;
        }

        int maxDays = getDaysInMonth(month, year);
        return day >= 1 && day <= maxDays;
    }

    private int getDaysInMonth(int month, int year) {
        if (month == 2 && isLeapYear(year)) {
            return 29;
        }
        return DAYS_IN_MONTH[month - 1];
    }

    private boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

  
    private int toAbsoluteDays() {
        int total = 0;

     
        for (int y = 1; y < year; y++) {
            total += isLeapYear(y) ? 366 : 365;
        }

    
        total += daysSinceBeginYear();

        return total;
    }
}