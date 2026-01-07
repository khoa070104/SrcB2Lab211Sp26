/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.MainController;
import java.util.ArrayList;
import java.util.Scanner;
import model.Student;

/**
 *
 * package view: Hiển thị cái UI cho user có thể tương tác
 */
public class StudentView {
    
    public static void menu() {
        System.out.println("=== APP STUDENT MANAGER ===");
        System.out.println("1. Add Student");
        System.out.println("2. Update Student by MSSV");
        System.out.println("3. View All Student");
        System.out.println("8. Exit:");
    }
    
    public static void main(String[] args) {
        MainController manager = new MainController();
        Scanner sc = new Scanner(System.in);
        
        int choice;
        do {
            menu();
            System.out.print("Enter your choice:");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1: {
                    System.out.print("Enter mssv:");
                    String mssv = sc.nextLine();
                    // Cần phải kiểm tra xem mssv đó đã tồn tại chưa
                    Student std = manager.getStudentByMssv(mssv);
                    if (std == null) {
                        // Nếu std đang null => Hiện tại chưa có svien nào
                        // tồn tại theo mssv đã nhập
                        System.out.print("Enter name:");
                        String name = sc.nextLine();
                        System.out.print("Enter age:");
                        int age = Integer.parseInt(sc.nextLine());
                        // Lỗi trôi lệnh trong Java
                        System.out.print("Enter major:");
                        String major = sc.nextLine();
                        System.out.print("Enter gender:");
                        String gender = sc.nextLine();
                        
                        Student newStd = new Student(mssv, name, age, major, gender);
                        manager.createNewStudent(newStd);
                    } else {
                        System.out.println("MSSV existed!");
                    }                    
                }
                break;
                case 2: {
                    System.out.println("Enter MSSV:");
                    String mssv = sc.nextLine();
                    Student std = manager.getStudentByMssv(mssv);
                    if (std != null) {

                        // Tức là đag tôn tại mssv này
                        // tiến hành cập nhật
                        // Có ng họ chỉ mún cập nhật mỗi tuổi
                        // Có ng họ chỉ mún cập nhật mỗi tên...
                        // Trc khi cập nhật 1 cái giá trị gì
                        // thì phải hỏi là : Anh có muốn cập nhật
                        // không?
                        System.out.println("Do you want update name? (y/n)");
                        String name, gender, major;
                        int age;
                        String selected = sc.nextLine();
                        if (selected.equalsIgnoreCase("y")) {
                            System.out.println("Enter new name:");
                            name = sc.nextLine();
                        } else {
                            name = std.getName();
                        }
                        
                        System.out.println("Do you want update age? (y/n)");
                        selected = sc.nextLine();
                        if (selected.equalsIgnoreCase("y")) {
                            System.out.println("Enter new age:");
                            age = Integer.parseInt(sc.nextLine());
                        } else {
                            age = std.getAge();
                        }
                        
                        System.out.println("Do you want update major? (y/n)");
                        selected = sc.nextLine();
                        if (selected.equalsIgnoreCase("y")) {
                            System.out.println("Enter new major:");
                            major = sc.nextLine();
                        } else {
                            major = std.getMajor();
                        }
                        
                        System.out.println("Do you want update gender? (y/n)");
                        selected = sc.nextLine();
                        if (selected.equalsIgnoreCase("y")) {
                            System.out.println("Enter new gender:");
                            gender = sc.nextLine();
                        } else {
                            gender = std.getGender();
                        }
                        Student newInfo = new Student(mssv, name, age, major, gender);
                        manager.updateNewStudent(newInfo);
                    }
                }
                break;
                case 3:
                    manager.printListStudent();
                default:
                    System.out.println("Goodbye!");
            }
        } while (choice != 8);
    }

//    public static void updateStudent(MainController manager, Scanner sc){
//                  
//                            
//                            
//                            
//        }   
//        
//    }
}
