/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.Scanner;
import model.Student;

/**
 *
 * package controller : là nơi chứa các file Java dùng để điều khiển
 * ứng dụng
 * 
 * 
 * Ví dụ: Hệ thống quản lí Sinh viên (MSSV, Name, Age, Major, Gender)
 * Yêu cầu hệ thống này phải có các tính năng cơ bản như là
 * Tạo mới 1 sinh viên vào hệ thống
 * Cập nhật 1 sinh viên 
 * Xóa 1 sinh viên
 * Xem thông tin của 1 sinh viên cụ thể dựa theo MSSV
 * Xem thông tin của toàn bộ sinh viên
 * 
 * 
 * Cần tạo ra nhiều thằng Sinh viên
 * Tính đóng gói: Bởi vì mình cần đóng gói chúng nó lại thành nhiều
 * cái object
 * 
 * class Student -> 
 * model
 * 
 */
public class MainController {
    // Biến Toàn Cục và Biến cục bộ
    
    
    // THÙNG CHỨA DẦU CỦA VENEZULA
    
    // Tạo ra 1 cái thùng chứa các sinh viên
    // Cứ mỗi lần có 1 sinh viên mới được tạo ra
    // Anh sẽ thêm nó vào trong cái thùng này
    ArrayList<Student> arrStd; // Nơi đây chính là nơi sẽ lưu thông tin
    // toàn bộ sinh viên
    
    // QE190000
    
    public MainController() {
        this.arrStd = new ArrayList<>();
        
    }
    
    
    
    //=================
        // MVC : Model - View - Controller 
        // Architecture Pattern 
        // Cách tổ chức code
        // 1 Dự án Java thì được xem là 1 cái Xưởng
        // MVC -> Nó giống như sơ đồ các phòng ban trong
        // cái xưởng
///========================================
        // CRUD - TƯ DUY 
        // Create - Read - Update - Delete
        // 4 cái tính năng cơ bản nhất mà bất kì 
        // app nào cũng nên có
        
        // Tinder -> Xem bạn nữ nào xinh
        //        -> Thêm thông cá nhân, Cập nhật tt
        //        -> Xóa tài khoản
 //=========================================
    // 1. TẠO 1 STUDENT
    // Ví dụ: Game Liên quân 
    // Anh có 1 tài khoản có username là khoa07
    // Username -> Username đã tồn tại 
    
    
    // Trước khi tạo ra 1 sinh viên
    // Chúng ta phải kiểm tra xem => cái mssv mà người dùng vừa nhập
    // Nó đã tồn tại hay chưa ?
    // Nếu chưa => Cho tạo
    // Nếu tồn tại rồi => CẤM TẠO

    // Kiểm tra xem thử hiện tại có sinh viên nào chứa mssv này chưa
    
    
    // getStudentByMssv("QE190000");
    public Student getStudentByMssv(String mssv){
        for (Student student : arrStd) {
            if(student.getMssv().equals(mssv)){
                return student;
            }
        }
        return null;
    }
    // Khi mà hàm này trả về 1 thằng student =>
    // Dựa vào đó đã đủ thông tin => Để mình có thể quyết là
    // Thằng này có được phép thêm vào hệ thống hay không
    public void createNewStudent(Student newStd){
        arrStd.add(newStd);
        System.out.println("Add Success!");
    }
    
    
    // 2. Update 1 Sinh Viên theo mssv
    //  MSSV nó phải tồn tại trước
    public void updateNewStudent(Student newInfo){
        // CCCD -> Số ID trên CCCD 
        
        // Svien với info cũ:
        // Svien với info mới:
        // Giống mssv
        // Dựa vào newInfo -> lấy ra mssv của newInfo
        String currentMssv = newInfo.getMssv();
        // Đi vào cái danh sách của hệ thống
        // Mình lấy ra cái thông tin cũ của mssv đó
        Student student = getStudentByMssv(currentMssv);
        // Lấy ra xong tiến hành cập nhật
        student.setAge(newInfo.getAge());
        student.setName(newInfo.getName());
        student.setGender(newInfo.getGender());
        student.setMajor(newInfo.getMajor());
        System.out.println("Update success!");
    }
    
    // 3. Read
    // In ra thông tin toàn bộ sinh viên
    public void printListStudent(){
        for (Student student : arrStd) {
            System.out.println(student.toString());
        }
    }
    
    
}
