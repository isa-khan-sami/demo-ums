import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class FileManager {
    public void writeStudent(Student s) {
        String line = s.getId() + "," + s.getName() + "," + s.getProgram() + "," + s.getBatch() + "," + s.getPassword() + "," + s.getCgpa() + "\n";

        try {
            RandomAccessFile file = new RandomAccessFile("student.txt", "rw");
            file.seek(file.length());
            file.writeBytes(line);
            file.close();
        }
        catch (FileNotFoundException ex) {
            System.out.println("File not found!");

        }
        catch (IOException ex) {
            System.out.println("IO error!");
        }

    }

    public void searchStudent(int id) {
        try {
            RandomAccessFile raf = new RandomAccessFile("student.txt", "r");
            String line;
            boolean found = false;
            while ((line = raf.readLine()) != null) {
                String[] data = line.split(",");
                int studentId = Integer.parseInt(data[0]);
                String name = data[1];
                String program = data[2];
                String batch = data[3];
                double cgpa = Double.parseDouble(data[5]);

                if (id == studentId) {
                    System.out.println("Student id :" + id + "\n" + "Name :" + name + "\n" + "Program :" + program + "\n" + "Batch :" + batch + "\n" + "CGPA :" + cgpa);
                    found = true;

                }

            }

            if (found == false) {
                System.out.println("No student exits with that iD!");
            }

        } catch (FileNotFoundException ex) {
            System.out.println("File not found!");

        } catch (IOException ex) {
            System.out.println("IO error!");
        }
    }

    public void writeCourse(Course c) {
        String line = c.getStudentId() + "," + c.getCourseId() + "\n";

        try {
            RandomAccessFile file = new RandomAccessFile("course.txt", "rw");
            file.seek(file.length());
            file.writeBytes(line);
            file.close();
        } catch (FileNotFoundException ex) {
            System.out.println("File not found!");

        } catch (IOException ex) {
            System.out.println("IO error!");
        }


    }

    public void searchCourses(int studentId) {
        try {
            RandomAccessFile raf = new RandomAccessFile("course.txt", "r");
            String line;
            boolean found = false;
            while ((line = raf.readLine()) != null) {
                String[] data = line.split(",");
                int sId = Integer.parseInt(data[0]);
                String courseId = data[1];

                if (sId == studentId) {
                    if (found == false) {
                        System.out.println("Student Id: " + studentId + "\n");
                        System.out.println("Advised coureses:");
                    }
                    System.out.println(courseId);
                    found = true;
                }
            }
            if (found == false) {
                System.out.println("Courses not assinged yet.");
            }
        }
        catch(FileNotFoundException ex){
                System.out.println("File not found!");

            }
        catch(IOException ex){
                System.out.println("IO error!");
            }

    }

}
