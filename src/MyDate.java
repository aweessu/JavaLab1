public class MyDate {
    private int year;
    private int month;
    private int day;

    public static final String[] MONTHS = {
            "Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    public static final String[] DAYS = {
            "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"
    };

    public static final int[] DAY_IN_MONTHS = {
           31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
    };

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static boolean isValidDate(int year, int month, int day) {
        if (month < 1 || month > 12) return true;
        if (day < 1 || day > 31) return true;

        int dayMax = DAY_IN_MONTHS[month - 1];
        if (month == 2 && isLeapYear(year)) {
            dayMax = 29;
        }

        if (day < 1 || day > dayMax) return true;

        return false;
    }

    public void  setYear(int year, int month, int day) {
        if (isValidDate(year, month, day)) {
            throw new IllegalArgumentException("Invalid date");
        }
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public MyDate(int year, int month, int day) {
        setYear(year, month, day);
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public void setYear(int year) {
        if (year < 1 || year > 9999) {
            throw new IllegalArgumentException("Invalid year");
        }
        this.year = year;

        if (isValidDate(this.year, this.month, this.day)) {
            this.day = isLeapYear(this.year) && this.month == 2 ? 29 : DAY_IN_MONTHS[this.month - 1];
        }
    }
    public void setMonth(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month");
        }
        this.month = month;

        if (isValidDate(this.year, this.month, this.day)) {
            this.day = DAY_IN_MONTHS[month - 1];
            if (this.month == 2 && isLeapYear(this.year)) {
                this.month = 29;
            }
        }
    }

    public void setDay(int day) {
        int dayMax = DAY_IN_MONTHS[this.month - 1];
        if (this.month == 2 && isLeapYear(this.year)) {
            dayMax = 29;
        }
        if (day < 1 || day > dayMax) {
            throw new IllegalArgumentException("Invalid day");
        }
        this.day = day;
    }

    public static int getDayOfWeek(int year, int month, int day) {
        int y = year;
        int m = month;
        if (m < 3) {
            m += 12;
            y--;
        }
        int K = y % 100;
        int J = y / 100;
        int h = (day + 13*(m+1)/5 + K + K/4 + J/4 + 5*J) % 7;

        int dayOfWeek = (h + 6) % 7;
        return dayOfWeek;
    }

    public MyDate nextDay() {
        int dayMax = DAY_IN_MONTHS[month - 1];
        if (month == 2 && isLeapYear(year)) {
            dayMax = 29;
        }

        day++;
        if (day > dayMax) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
                if (year > 9999) {
                    throw new IllegalStateException("Year out of range!");
                }
            }
        }
        return this;
    }

    public MyDate previousDay() {
        day--;
        if (day < 1) {
            month--;
            if (month < 1) {
                month = 12;
                year--;
                if (year < 1) {
                    throw new IllegalStateException("Year out of range!");
                }
            }
            int dayMax = DAY_IN_MONTHS[month - 1];
            if (month == 2 && isLeapYear(year)) {
                dayMax = 29;
            }
            day = dayMax;
        }
        return this;
    }

    public MyDate nextMonth() {
        month++;
        if (month > 12) {
            month = 1;
            year++;
            if (year > 9999) {
                throw new IllegalStateException("Year out of range!");
            }
        }
        int dayMax = DAY_IN_MONTHS[month - 1];
        if (month == 2 && isLeapYear(year)) {
            dayMax = 29;
        }
        if (day > dayMax) {
            day = dayMax;
        }
        return this;
    }

    public MyDate previousMonth() {
        month--;
        if (month < 1) {
            month = 12;
            year--;
            if (year < 1) {
                throw new IllegalStateException("Year out of range!");
            }
        }
        int dayMax = DAY_IN_MONTHS[month - 1];
        if (month == 2 && isLeapYear(year)) {
            dayMax = 29;
        }
        if (day > dayMax) {
            day = dayMax;
        }
        return this;
    }

    public MyDate nextYear() {
        year++;
        if (year > 9999) {
            throw new IllegalStateException("Year out of range!");
        }

        if (month == 2 && day == 29 && !isLeapYear(year)) {
            day = 28;
        }

        return this;
    }

    public MyDate previousYear() {
        year--;
        if (year < 1) {
            throw new IllegalStateException("Year out of range!");
        }

        if (month == 2 && day == 29 && !isLeapYear(year)) {
            day = 28;
        }

        return this;
    }



    @Override
    public String toString() {
        int dayOfWeek = getDayOfWeek(year, month, day);
        return DAYS[dayOfWeek] + " " + day + " " + MONTHS[month - 1] + " " + year;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MyDate other = (MyDate) obj;
        return this.year == other.year && this.month == other.month && this.day == other.day;
    }


}
