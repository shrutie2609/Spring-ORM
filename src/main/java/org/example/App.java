package org.example;

import dataAccessObject.StudentDao;
import entities.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("config2.xml");

        StudentDao studentDao =
                context.getBean("studentDao", StudentDao.class);

//        Student student =
//                new Student(12, "Shruti", "Surat");
//
//        int result = studentDao.insert(student);
//
//        System.out.println("Inserted Id : " + result);

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        boolean go = true;
        while (go) {
            System.out.println("press 1 for add new student");
            System.out.println("press 2 for display all students");
            System.out.println("press 3 for get details of single students");
            System.out.println("press 4 for delete students");
            System.out.println("press 5 for update students");
            System.out.println("press 6 for exit");

            try {
                int input = Integer.parseInt(br.readLine());

                switch (input) {
                    case 1:

                        System.out.println("Enter user id :");
                        int uId = Integer.parseInt(br.readLine());

                        System.out.println("Enter user Name : ");
                        String uName = br.readLine();
                        System.out.println("Enter user city : ");
                        String uCity = br.readLine();

                        Student s = new Student();
                        s.setStudentId(uId);
                        s.setStudentName(uName);
                        s.setStudentCity(uCity);

                        int r = studentDao.insert(s);
                        System.out.println(r + " student added");

                        System.out.println("_______________");
                        System.out.println();
                        break;

                    case 2:
                        List<Student> allStudents = studentDao.getAllStudents();
                        for (Student st : allStudents) {
                            System.out.println("name : " + st.getStudentName());
                            System.out.println("id : " + st.getStudentId());
                            System.out.println("city : " + st.getStudentCity());
                            System.out.println();
                        }
                        break;

                    case 3:
                        System.out.println("Enter user id :");
                        int userId = Integer.parseInt(br.readLine());

                        Student student = studentDao.getStudent(userId);
                        System.out.println("name : " + student.getStudentName());
                        System.out.println("id : " + student.getStudentId());
                        System.out.println("city : " + student.getStudentCity());
                        break;

                    case 4:
                        System.out.println("Enter user id :");
                        int userId1 = Integer.parseInt(br.readLine());
                        studentDao.delete(userId1);
                        System.out.println("deleted...");
                        break;

                    case 5:
                        System.out.println("Enter user id you have to update  :");
                        int updateId1 = Integer.parseInt(br.readLine());

                        Student st = studentDao.getStudent(updateId1);

                        System.out.println("Enter new name :");
                        st.setStudentName(br.readLine());

                        System.out.println("Enter city name : ");
                        st.setStudentCity(br.readLine());

                        studentDao.update(st);
                        System.out.println("data is updated...");
                        break;

                    case 6:
                        go = false;
                        break;
                }
            } catch (Exception e) {
                System.out.println("Invalid enters try another one..");
                System.out.println(e.getMessage());
            }
        }
    }


}