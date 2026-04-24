import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class WellnessAnalyzer {
    
   public static void main(String[] args) throws FileNotFoundException {

       ArrayList<Person> people = new ArrayList<>();
       //TODO - fill in the following, to read data from a file, use the data to construct
       // specific Person objects (Student, Teacher, and Staff), and store in a List of Person (polymorphism)
       Scanner file = new Scanner("wellness_data.csv");  //construct Scanner object using appropriate filename (such as wellness_data.csv)
       file.nextLine(); // skip header line.

       while (file.hasNextLine()) { //add appropriate while condition here.
           String line = file.nextLine();
           String[] parts = line.split(",");

           String role = parts[0];
           String name = parts[1];
           int steps =  Integer.parseInt(parts[2]);
           double sleep = Double.parseDouble(parts[3]);
           double water = Double.parseDouble(parts[4]);

           if (role.equals("student")) {
                Student p = new Student(name, steps, sleep, water);
                people.add(p);

           } else if (role.equals("teacher")) {
                Teacher p = new Teacher(name, steps, sleep, water);
                people.add(p);

           } else if (role.equals("staff")) {
                Staff p = new Staff(name, steps, sleep, water);
                people.add(p);
           }
           if (people != null) {
                double total_student = 0;
                double total_teacher = 0;
                double total_staff = 0;
                double total_student_score = 0;
                double total_teacher_score = 0;
                double total_staff_score = 0;

                ArrayList<Person> list = people;

            for (int i = 1; i < list.size(); i++) {
    
                Person keyPerson = list.get(i); 
                double keyScore = keyPerson.calculateWellnessScore();
                int j = i - 1;

    
                while (j >= 0 && list.get(j).calculateWellnessScore() > keyScore) {
                    list.set(j + 1, list.get(j));
                    j--;
                }
    
    
                list.set(j + 1, keyPerson); 
            }
            System.out.println("Minimum score: " + list.get(0).calculateWellnessScore());
            System.out.println("Maximum score: " + list.get(list.size() - 1).calculateWellnessScore());
            System.out.println("Median score: " + list.get(list.size()/2).calculateWellnessScore());
            for (int i = 0; i < people.size(); i++){
                total_student = 0;
                

                if (people.get(i).getRole() == "Student"){
                    total_student++;
                    total_student_score = total_student_score + people.get(i).calculateWellnessScore();
                }
                
            }
            System.out.println("Average student wellness score: " + total_student_score/total_student);

            for (int i = 0; i < people.size(); i++){
                total_teacher = 0;
                

                if (people.get(i).getRole() == "Teacher"){
                    total_teacher++;
                    total_teacher_score = total_teacher_score + people.get(i).calculateWellnessScore();
                }
                
            }
            System.out.println("Average teacher wellness score: " + total_teacher_score/total_teacher);

            for (int i = 0; i < people.size(); i++){
                total_staff = 0;
                

                if (people.get(i).getRole() == "Staff"){
                    total_staff++;
                    total_staff_score = total_staff_score + people.get(i).calculateWellnessScore();
                }
                
            }
            System.out.println("Average teacher wellness score: " + total_staff_score/total_staff);
            }


           }
       }
       
        
       
   }


