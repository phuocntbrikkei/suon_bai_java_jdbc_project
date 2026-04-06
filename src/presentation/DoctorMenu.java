package presentation;

import models.Doctor;
import services.DoctorService;

import java.util.List;
import java.util.Scanner;

public class DoctorMenu {
    DoctorService doctorService = new DoctorService();
    public void load() {
        int choice;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("1/ Tìm theo chuyên khoa");
            System.out.println("2/ Đổi mật khẩu");
            System.out.println("3/ Tính tiền trực (OUT)");
            System.out.println("0/ Quay lại!");
            System.out.println("Lựa chọn của bạn: ");

            choice = Integer.parseInt(sc.nextLine());


            switch (choice) {
                case 1:
                    System.out.println("Nhập chuyên khoa cần tìm");
                    String specialty = sc.nextLine();
                    List<Doctor> resultList =  doctorService.findDoctorBySpecialty(specialty);
                    System.out.println(resultList.toString());
                    break;
                case 2:
                    System.out.println("Nhập id bác sĩ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhập mat khau moi");
                    String newPass = sc.nextLine();
                    if(doctorService.updatePassword(id, newPass)) {
                        System.out.println("cap nhat thanh cong");
                    }else {
                        System.out.println("Cap nhat thất bại");
                    }
                    break;
                case 3:
                    System.out.println("Nhập id bac si muon tinh tien");
                    int idT = Integer.parseInt(sc.nextLine());
                    System.out.println("Tien luong 1 ngay la " + doctorService.tinhLuong1Ngay(idT));
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }


        }while (choice != 0);
    }
}
