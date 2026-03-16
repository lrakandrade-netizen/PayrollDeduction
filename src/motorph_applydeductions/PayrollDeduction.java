package motorph_applydeductions;

public class PayrollDeduction {

    public static void main(String[] args) {

        String cutOff = "June 16-30";

        int[] employeeID = {
            10001,10002,10003,10004,10005,10006,
            10007,10008,10009,10010,10011,10012,
            10013,10014,10015,10016,10017,10018,
            10019,10020,10021,10022,10023,10024,
            10025,10026,10027,10028,10029,10030,
            10031,10032,10033,10034
        };

        String[] employeeName = {
            "Garcia, Manuel","Lim, Antonio","Aquino, Bianca","Reyes, Isabella",
            "Hernandez, Eduard","Villanueva, Andrea","San Jose, Brad","Romualdez, Alice","Atienza, Rosie",
            "Alvaro, Roderick","Salcedo, Anthony","Lopez, Josie","Farala, Martha","Martinez, Leila",
            "Romualdez, Fredrick","Mata, Christian","De Leon, Selena","San Jose, Allison","Rosario, Cydney",
            "Bautista, Mark","Lazaro, Darlene","Delos Santos, Kolby","Santos, Vella","Del Rosario, Tomas",
            "Tolentino, Jacklyn","Gutierrez, Percival","Manalaysay, Garfield","Villegas, Lizeth","Ramos, Carol",
            "Maceda, Emelia","Aguilar, Delia","Castro, John Rafael","Martinez, Carlos Ian","Santos, Beatriz"
        };

        String[] birthdays = {
            "10-11-1983","06-19-1988","08-04-1989","06-16-1994","09-23-1989","02-14-1988",
            "03-15-1996","05-14-1992","09-24-1948","03-28-1948","03-30-1988","09-14-1993",
            "01-14-1993","01-14-1987","01-14-1987","01-14-1987","01-14-1942","07-11-1970",
            "03-10-1985","10-21-1987","02-20-1975","06-24-1986","10-16-1996","02-12-1991",
            "11-25-1985","02-26-1980","12-31-1983","12-18-1978","05-19-1984","12-18-1970",
            "08-28-1986","12-12-1981","08-20-1978","04-14-1973"
        };

        double[] grossSalary = {
            42800,24990,28560,28170,21910,17850,10640,9310,25040,24160,
            18320,9940,25440,20400,19920,9310,9310,9310,11040,11040,
            10640,10640,11360,12495,11025,11360,9975,10640,11305,23457,
            25040,25040,23475,21910
        };

        printHeader(cutOff);

        for(int i = 0; i < employeeID.length; i++){

            double sss = computeSSS(grossSalary[i]);
            double philhealth = computePhilHealth(grossSalary[i]);
            double pagibig = computePagIbig(grossSalary[i]);
            double tax = computeIncomeTax(grossSalary[i]);

            double totalDeductions = sss + philhealth + pagibig + tax;
            double netPay = grossSalary[i] - totalDeductions;

            printEmployeeDetails(
                    employeeID[i],
                    employeeName[i],
                    birthdays[i],
                    cutOff,
                    grossSalary[i],
                    sss,
                    philhealth,
                    pagibig,
                    tax,
                    totalDeductions,
                    netPay
            );
        }
    }

    // HEADER
    public static void printHeader(String cutOff){
        System.out.println("===============================================");
        System.out.println("        EMPLOYEE PAYROLL SYSTEM");
        System.out.println("        Payroll Cut-Off: " + cutOff);
        System.out.println("===============================================");
    }

    // PRINT EMPLOYEE DETAILS
    public static void printEmployeeDetails(
            int id,
            String name,
            String birthday,
            String cutOff,
            double salary,
            double sss,
            double philhealth,
            double pagibig,
            double tax,
            double total,
            double net){

        String birthMonthDay = birthday.substring(0,5);

        System.out.println("\nEmployee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Birthday: " + birthday);
        System.out.println("Payroll Cut-Off: " + cutOff);

        if(birthMonthDay.compareTo("06-16") >= 0 && birthMonthDay.compareTo("06-30") <= 0){
            System.out.println("🎉 Happy Birthday This Cut-Off!");
        }

        System.out.println("--------------------------------");
        System.out.printf("Gross Salary: PHP %.2f\n", salary);
        System.out.printf("SSS: PHP %.2f\n", sss);
        System.out.printf("PhilHealth: PHP %.2f\n", philhealth);
        System.out.printf("Pag-IBIG: PHP %.2f\n", pagibig);
        System.out.printf("Income Tax: PHP %.2f\n", tax);
        System.out.printf("Total Deductions: PHP %.2f\n", total);
        System.out.printf("Net Pay: PHP %.2f\n", net);
        System.out.println("==============================================");
    }

    // DEDUCTIONS
    public static double computeSSS(double salary){
        return salary * 0.045;
    }

    public static double computePhilHealth(double salary){
        return salary * 0.03;
    }

    public static double computePagIbig(double salary){
        return salary * 0.02;
    }

    public static double computeIncomeTax(double salary){
        return salary * 0.10;
    }

}