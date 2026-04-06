package models;

public class Doctor {
    int doctor_id;
    String full_name;
    String specialty;
    int experience_years;
    double base_salary;
    String password;

    public Doctor(int doctor_id, String full_name, String specialty, int experience_years, double base_salary, String password) {
        this.doctor_id = doctor_id;
        this.full_name = full_name;
        this.specialty = specialty;
        this.experience_years = experience_years;
        this.base_salary = base_salary;
        this.password = password;
    }

    public int getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(int doctor_id) {
        this.doctor_id = doctor_id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public int getExperience_years() {
        return experience_years;
    }

    public void setExperience_years(int experience_years) {
        this.experience_years = experience_years;
    }

    public double getBase_salary() {
        return base_salary;
    }

    public void setBase_salary(double base_salary) {
        this.base_salary = base_salary;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Bác sĩ: " + this.full_name;
    }
}
