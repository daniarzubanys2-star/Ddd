package dao;

import db.DatabaseConnection;
import exception.InvalidDataException;
import model.Doctor;
import model.Patient;
import model.Person;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonDAO {


    public int insertDoctor(Doctor doctor) throws SQLException, InvalidDataException {
        String sql = "INSERT INTO person(name, age, phone, role, specialization, experience) " +
                "VALUES (?, ?, ?, 'Doctor', ?, ?) RETURNING id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctor.getName());
            ps.setInt(2, doctor.getAge());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getSpecialization());
            ps.setInt(5, doctor.getExperience());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                doctor.setId(id);
                return id;
            }
            throw new SQLException("Failed to get generated ID");
        }
    }


    public int insertPatient(Patient patient) throws SQLException, InvalidDataException {
        String sql = "INSERT INTO person(name, age, phone, role, problem) " +
                "VALUES (?, ?, ?, 'Patient', ?) RETURNING id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getPhone());
            ps.setString(4, patient.getProblem());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                patient.setId(id);
                return id;
            }
            throw new SQLException("Failed to get generated ID");
        }
    }


    public List<Person> getAll() throws SQLException, InvalidDataException {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM person ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                persons.add(mapResultSetToPerson(rs));
            }
        }
        return persons;
    }


    public Person getById(int id) throws SQLException, InvalidDataException {
        String sql = "SELECT * FROM person WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPerson(rs);
                }
            }
        }
        return null;
    }


    public boolean updateDoctor(Doctor doctor) throws SQLException {
        String sql = "UPDATE person SET name = ?, age = ?, phone = ?, " +
                "specialization = ?, experience = ? " +
                "WHERE id = ? AND role = 'Doctor'";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctor.getName());
            ps.setInt(2, doctor.getAge());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getSpecialization());
            ps.setInt(5, doctor.getExperience());
            ps.setInt(6, doctor.getId());

            return ps.executeUpdate() > 0;
        }
    }


    public boolean updatePatient(Patient patient) throws SQLException {
        String sql = "UPDATE person SET name = ?, age = ?, phone = ?, " +
                "problem = ? WHERE id = ? AND role = 'Patient'";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getPhone());
            ps.setString(4, patient.getProblem());
            ps.setInt(5, patient.getId());

            return ps.executeUpdate() > 0;
        }
    }


    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM person WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }


    public List<Person> searchByName(String name) throws SQLException, InvalidDataException {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM person WHERE name ILIKE ? ORDER BY name";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    persons.add(mapResultSetToPerson(rs));
                }
            }
        }
        return persons;
    }


    public List<Person> searchByAgeRange(int minAge, int maxAge) throws SQLException, InvalidDataException {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM person WHERE age BETWEEN ? AND ? ORDER BY age";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, minAge);
            ps.setInt(2, maxAge);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    persons.add(mapResultSetToPerson(rs));
                }
            }
        }
        return persons;
    }


    private Person mapResultSetToPerson(ResultSet rs) throws SQLException, InvalidDataException {
        String role = rs.getString("role");

        if ("Doctor".equals(role)) {
            Doctor doctor = new Doctor();
            doctor.setId(rs.getInt("id"));
            doctor.setName(rs.getString("name"));
            doctor.setAge(rs.getInt("age"));
            doctor.setPhone(rs.getString("phone"));
            doctor.setSpecialization(rs.getString("specialization"));
            doctor.setExperience(rs.getInt("experience"));
            return doctor;
        } else {
            Patient patient = new Patient();
            patient.setId(rs.getInt("id"));
            patient.setName(rs.getString("name"));
            patient.setAge(rs.getInt("age"));
            patient.setPhone(rs.getString("phone"));
            patient.setProblem(rs.getString("problem"));
            return patient;
        }
    }
}