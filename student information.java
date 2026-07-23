import java.util.Scanner;
public class StudentManagementSystem {

    static int rollNo;
    static String name;
    static int age;
    static String gender;
    static String fatherName;
    static String department;
    static int hostelFee;
    static int collegeFee;
    static float cgpa;
    static String job;
    static boolean placed = false;
    static boolean data = false;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("\n================================");
            System.out.println(" STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search Student");
            System.out.println("4. View Gender");
            System.out.println("5. View Father Name");
            System.out.println("6. View Fees");
            System.out.println("7. Check CGPA");
            System.out.println("8. Placement");
            System.out.println("9. Exit");
            System.out.print("Enter Choice: ");
            int choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
            case 1:
                System.out.print("Roll Number: ");
                rollNo=sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                name=sc.nextLine();
                System.out.print("Age: ");
                age=sc.nextInt();
                sc.nextLine();
                System.out.print("Gender: ");
                gender=sc.nextLine();
                System.out.print("Father Name: ");
                fatherName=sc.nextLine();
                System.out.print("Department: ");
                department=sc.nextLine();
                System.out.print("College Fee: ");
                collegeFee=sc.nextInt();
                System.out.print("Hostel Fee: ");
                hostelFee=sc.nextInt();
                System.out.print("CGPA: ");
                cgpa=sc.nextFloat();
                data=true;
                System.out.println("Student Added Successfully");
                break;
            case 2:
                if(data){
                System.out.println("\n------ STUDENT DETAILS ------");
                System.out.println("Roll No : "+rollNo);
                System.out.println("Name : "+name);
                System.out.println("Age : "+age);
                System.out.println("Gender : "+gender);
                System.out.println("Father Name : "+fatherName);
                System.out.println("Department : "+department);
                System.out.println("College Fee : "+collegeFee);
                System.out.println("Hostel Fee : "+hostelFee);
                System.out.println("CGPA : "+cgpa);
                if(placed)
                    System.out.println("Job : "+job);
                else
                    System.out.println("Job : Not Selected");
                }
                else
                    System.out.println("No Data Found");
                break;
            case 3:
                System.out.print("Enter Roll Number: ");
                int search=sc.nextInt();
                if(search==rollNo && data)
                    System.out.println("Student Found : "+name);
                else
                    System.out.println("Student Not Found");
                break;
            case 4:
                if(data)
                    System.out.println("Gender : "+gender);
                else
                    System.out.println("No Data");
                break;
            case 5:
                if(data)
                    System.out.println("Father Name : "+fatherName);
                else
                    System.out.println("No Data");
                break;
            case 6:
                if(data){
                    System.out.println("College Fee : "+collegeFee);
                    System.out.println("Hostel Fee : "+hostelFee);
                }
                else
                    System.out.println("No Data");
                break;
            case 7:
                if(data){
                    if(cgpa>=9.0)
                        System.out.println("Highest CGPA Student");
                    else
                        System.out.println("CGPA : "+cgpa);
                }
                else
                    System.out.println("No Data");
                break;
            case 8:
                if(data){
                    if(cgpa>=7.5){
                        System.out.println("Placement Eligible");
                        System.out.println("1. Software Developer");
                        System.out.println("2. Data Analyst");
                        System.out.println("3. Tester");
                        System.out.print("Select Job: ");
                        int jobChoice=sc.nextInt();
                        switch(jobChoice){
                        case 1:
                            job="Software Developer";
                            break;
                        case 2:
                            job="Data Analyst";
                            break;
                        case 3:
                            job="Tester";
                            break;
                        default:
                            job="Not Selected";
                        }
                        placed=true;
                        System.out.println("Selected Job : "+job);
                    }

                    else{
                        System.out.println("Not Eligible");
                    }
                }
                else
                    System.out.println("Add Student First");
                break;
            case 9:
                System.out.println("Thank You");
                System.exit(0);
            default:
                System.out.println("Invalid Choice");
            }

        }

    }
}