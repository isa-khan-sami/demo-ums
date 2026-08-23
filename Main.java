void main() {

    Scanner sc = new Scanner(System.in);
    FileManager fm = new FileManager();

    //LOGIN
    Login l = new Login();
    System.out.println("Enter username :");
    String username = sc.nextLine();
    System.out.println("Enter password :");
    String pass = sc.nextLine();
    boolean loginSuccess = l.authenticate(username, pass);

    if(loginSuccess) {

        int option = 0;

        while(option != 5) {


            System.out.println("======MENU======" + "\n");
            System.out.println("1.ADD STUDENT" + "\n" + "2.SEARCH STUDENT" + "\n" + "3.ASSIGN COURSE" + "\n" + "4.SEARCH COURSE" + "\n" + "5.EXIT");
            option = sc.nextInt();


            //student
            if (option == 1) {
                System.out.println("Enter student ID :");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter student name :");
                String name = sc.nextLine();
                System.out.println("Enter program :");
                String program = sc.nextLine();
                System.out.println("Enter batch :");
                String batch = sc.nextLine();
                System.out.println("Enter password :");
                String password = sc.nextLine();
                System.out.println("Enter cgpa :");
                double cgpa = sc.nextDouble();

                Student s = new Student(id, name, program, batch, password, cgpa);
                fm.writeStudent(s);

            }
            if (option == 2) {
                System.out.println("Enter student ID :");
                int id = sc.nextInt();
                fm.searchStudent(id);

            }

            //course
            if (option == 3) {
                System.out.println("Enter student Id :");
                int studentId = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter course Id :");
                String courseId = sc.nextLine();

                Course c = new Course(studentId, courseId);
                fm.writeCourse(c);

            }
            if (option == 4) {
                System.out.println("Enter student iD :");
                int id = sc.nextInt();
                fm.searchCourses(id);

            }
        }

    }

    else{
        System.out.println("Access denied!Wrong username and pass");
    }
}
