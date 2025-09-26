package car_management_system;

import java.util.Scanner;

public class Showroom implements utility {
    String showroom_name;
    String showroom_address;
    int number_of_cars_instock;
    String manager_name;
    int total_no_of_employees;

    @Override
    public void getdetails(){
        System.out.println("Showroom name: " + showroom_name);
        System.out.println("Showroom address: " + showroom_address);
        System.out.println("Cars in stock: " + number_of_cars_instock);
        System.out.println("Manager name: " + manager_name);
        System.out.println("Total employees: " + total_no_of_employees);
    }

    @Override
    public void setdetails(){
        Scanner sc = new Scanner(System.in);
        System.out.println("-----Enter showroom details:-----");
        System.out.println("SHOWROOM NAME:");
        showroom_name = sc.nextLine();

        System.out.println("SHOWROOM ADDRESS:");
        showroom_address = sc.nextLine();

        System.out.println("NO OF CARS IN STOCK:");
        number_of_cars_instock = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.println("MANAGER NAME:");
        manager_name = sc.nextLine();

        System.out.println("TOTAL NO OF EMPLOYEES:");
        total_no_of_employees = sc.nextInt();
    }

    public static void main(String[] args) {
        Showroom showroom = new Showroom();
        showroom.setdetails();
        showroom.getdetails();
    }
}
