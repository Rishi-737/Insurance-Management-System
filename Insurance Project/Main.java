import java.util.Scanner;
public class Main {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter Customer ID: ");
int cid = sc.nextInt();
sc.nextLine(); 
System.out.print("Enter Customer Name: ");
String name = sc.nextLine();
Customer c1 = new Customer(cid, name);

System.out.println("\nSelect Policy Type:");
System.out.println("1. Life Insurance");
System.out.println("2. Health Insurance");
System.out.println("3. House Insurance");
System.out.println("4. Vehicle Insurance");

int choice = sc.nextInt();
 Policy policy = null;

switch (choice) {

 case 1:
System.out.print("Enter Age: ");
int age1 = sc.nextInt();

 System.out.print("Enter Sum Assured: ");
 double sum = sc.nextDouble();
policy = new LifePolicy(101, name, age1, sum);
    break;

case 2:
System.out.print("Enter Age: ");
int age2 = sc.nextInt();
System.out.print("Any Disease? (true/false): ");
boolean disease = sc.nextBoolean();
policy = new HealthPolicy(102, name, age2, disease);
break;

 case 3:
System.out.print("Enter Property Value: ");
double value = sc.nextDouble();
policy = new HousePolicy(103, name, value);
    break;

case 4:
sc.nextLine(); // clear buffer
System.out.print("Enter Vehicle Type (car/bike): ");
String type = sc.nextLine();

System.out.print("Enter Vehicle Age: ");
int vAge = sc.nextInt();
policy = new VehiclePolicy(104, name, type, vAge);
    break;

default:
    System.out.println("Invalid Choice!");
    return;
    }
System.out.println("\nCustomer: " + c1.getName());
System.out.println("Premium: " + policy.calculatePremium());
System.out.print("Enter Discount: ");
double discount = sc.nextDouble();
System.out.println("Premium after Discount: " + policy.calculatePremium(discount));

    }
}