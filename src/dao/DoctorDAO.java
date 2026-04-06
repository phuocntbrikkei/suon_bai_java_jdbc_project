package dao;

import models.Doctor;
import utils.MysqlPool;

import java.lang.reflect.Type;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {
    public List<Doctor> findDoctorBySpecialty(String specialtyInput){

        String sql = "SELECT * FROM Doctors WHERE specialty = ?";

        List<Doctor> resultList = new ArrayList<>();

        try (Connection conn = MysqlPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {





            ps.setString(1, specialtyInput);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                resultList.add(new Doctor(
                        rs.getInt("doctor_id"),
                        rs.getString("full_name"),
                        rs.getString("specialty"),
                        rs.getInt("experience_years"),
                        rs.getDouble("base_salary"),
                        rs.getString("password")
                ));
            }


        } catch (Exception e) {
            System.out.println("lỗi nè " + e);
            return resultList;
        }


        return resultList;
    }

    public boolean updatePassword(int id, String newPass) {
        String sql = "UPDATE Doctors SET password = ? WHERE doctor_id = ?";
        Savepoint sp = null;
        try(Connection conn = MysqlPool.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);
            conn.setTransactionIsolation(Connection.TRANSACTION_READ_UNCOMMITTED);


            ps.setString(1, newPass);
            ps.setInt(2, id);

            sp = conn.setSavepoint();

            int rows = ps.executeUpdate();




            if(rows > 0) {
                conn.rollback(sp);
                conn.commit();
                return true;
            }



        }catch (Exception e) {
            return false;
        }

        return false;
    }

    public double getDutyFee(int id) throws SQLException {
        String sql = "{call calculate_duty_fee(?, ?)}";
        try(Connection conn = MysqlPool.getConnection();
            CallableStatement cs = conn.prepareCall(sql)) {
            cs.setInt(1, id);
            cs.registerOutParameter(2, Types.INTEGER);
            cs.execute();
            return cs.getInt(2);
        }catch (Exception e) {
            throw e;
        }
    }
}
