package employeeApp;
    public  class Example {
     public static void main(String[] args) {
    	
    		        // Define basic time units
    		        long millisecondsSinceEpoch = System.currentTimeMillis(); // Get current time in milliseconds
    		        long totalSeconds = millisecondsSinceEpoch / 1000; // Convert to seconds
    		        long totalDays = totalSeconds / (24 * 60 * 60); // Convert to days

    		        // Unix epoch (January 1, 1970) was a Thursday
    		        int epochYear = 1970;
    		        int epochMonth = 1;
    		        int epochDay = 1;

    		        // Number of days in each month (non-leap year)
    		        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    		        // Calculate current year
    		        int currentYear = epochYear;
    		        while (totalDays >= (isLeapYear(currentYear) ? 366 : 365)) {
    		            totalDays -= (isLeapYear(currentYear) ? 366 : 365);
    		            currentYear++;
    		        }

    		        // Check for leap year and adjust February days
    		        if (isLeapYear(currentYear)) {
    		            daysInMonth[1] = 29;
    		        }

    		        // Calculate current month
    		        int currentMonth = 0;
    		        while (totalDays >= daysInMonth[currentMonth]) {
    		            totalDays -= daysInMonth[currentMonth];
    		            currentMonth++;
    		        }

    		        // Calculate current day
    		        int currentDay = (int) totalDays + 1;

    		        // Convert month index to actual month number (1-based)
    		        System.out.println("Current Date: " + currentYear + "-" + (currentMonth + 1) + "-" + currentDay);
    		    }

    		    // Function to check if a year is a leap year
    		    public static boolean isLeapYear(int year) {
    		        if (year % 4 == 0) {
    		            if (year % 100 == 0) {
    		                return year % 400 == 0;
    		            }
    		            return true;
    		        }
    		        return false;
    		    }
    		

    	 
    	 
       }
	