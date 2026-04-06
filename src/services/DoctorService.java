package services;

import dao.DoctorDAO;
import models.Doctor;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;
import java.util.List;

public class DoctorService {
    DoctorDAO doctorDAO = new DoctorDAO();

    public List<Doctor> findDoctorBySpecialty(String specialtyInput) {
        return doctorDAO.findDoctorBySpecialty(specialtyInput);
    }

    public  boolean updatePassword(int id, String newPass) {

//        String hassPassword = BCrypt.hashpw(newPass, BCrypt.gensalt());


        return doctorDAO.updatePassword(id, newPass);
    }

    public double tinhLuong1Ngay(int id) {
        try {
            return doctorDAO.getDutyFee(id);
        }catch (SQLException e) {
            return 0;
        }
    }
}
