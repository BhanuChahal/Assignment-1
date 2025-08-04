public class Main {

    public static void main(String[] args) {
        final String COMPANY_NAME = "HDFC Life";
        String name = "Bhanu Chahal";
        int age = 21;
        String city = "Bengaluru";
        float joiningPercentage = 88.9f;
        char performanceGrade;
        if (joiningPercentage > 90) {

            performanceGrade = 'A';

        } else if (joiningPercentage >= 75) {

            performanceGrade = 'B';

        } else if (joiningPercentage >= 60) {

            performanceGrade = 'C';

        } else {

            performanceGrade = 'D';

        }

        System.out.println("Welcome to " + COMPANY_NAME + "!");
        System.out.println("Employee: " + name + " | Age: " + age + " | City: " + city);
        System.out.println("Joining Percentage: " + joiningPercentage);
        System.out.println("Performance Grade: " + performanceGrade);

        String hrFeedback;
        switch (performanceGrade) {
            case 'A':
                hrFeedback = "Star Performer";
                break;

            case 'B':
                hrFeedback = "Strong Start";
                break;

            case 'C':
                hrFeedback = "Satisfactory";
                break;

            case 'D':
                hrFeedback = "Needs Mentorship";
                break;

            default:
                hrFeedback = "No Feedback";
        }

        System.out.println("HR Feedback: " + hrFeedback);

// 2.
        System.out.println("\n--- Prime Employee Codes ---");

        for (int num = 2; num <= 50; num++) {
            boolean isPrime = true;
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (!isPrime) {
                continue;
            }
            System.out.print(num + " ");
        }
        System.out.println();

        // 3. ID Card Badge Pattern

        System.out.println("\n--- Badge Pattern ---");

        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print("*");

            }

            System.out.println();

        }

        // 4. Compensation Calculator

        float monthlyCTC = 71000.50f;
        int monthlyCTCInt = (int) monthlyCTC;
        float annualCTC = monthlyCTC * 12;
        annualCTC += 15000; // Adding bonus
        System.out.println("\nMonthly CTC (float): " + monthlyCTC);
        System.out.println("Monthly CTC (int): " + monthlyCTCInt);
        System.out.println("Annual CTC (after bonus): " + (int)annualCTC);

    }

}
 