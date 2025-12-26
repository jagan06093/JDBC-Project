package com.jdbcproject1;

import java.sql.*;
import java.util.Scanner;

public class CurdProject {

    public static void createStudent(Connection conn, String name, String email, String course) {
        String sql = "INSERT INTO students (name, email, course) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, course);
            ps.executeUpdate();
            System.out.println("Student added successfully.");
        } catch (Exception e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }

    public static void readAllStudents(Connection conn) {
        String sql = "SELECT * FROM students";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id")
                        + ", Name: " + rs.getString("name")
                        + ", Email: " + rs.getString("email")
                        + ", Course: " + rs.getString("course"));
            }
        } catch (Exception e) {
            System.out.println("Select error: " + e.getMessage());
        }
    }

    public static void updateStudentName(Connection conn, int id, String newName) {
        String sql = "UPDATE students SET name = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newName);
            ps.setInt(2, id);
            int rowsUpdated = ps.executeUpdate();
            System.out.println(rowsUpdated > 0 ? "Student updated." : "Student not found.");
        } catch (Exception e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    public static void deleteStudent(Connection conn, int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            System.out.println(rowsDeleted > 0 ? "Student deleted." : "Student not found.");
        } catch (Exception e) {
            System.out.println("Delete error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) 
        	return;

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("--- Student Management ---");
            System.out.println("1. Create Student");
            System.out.println("2. Read All Students");
            System.out.println("3. Update Student Name");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();  

            switch (choice) {
                case 1:
                	System.out.println("Enter no of rows to insert :");
            		int rows = sc.nextInt();
            		sc.nextLine();
            		for(int i = 1; i<=rows;i++) {
            			System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter course: ");
                        String course = sc.nextLine();
                        createStudent(conn, name, email, course);
            		 }
                        break;
                   

                case 2:
                    readAllStudents(conn);
                    break;

                case 3:
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();
                    updateStudentName(conn, id, newName);
                    break;

                case 4:
                    System.out.print("Enter student ID to delete: ");
                    int delId = sc.nextInt();
                    deleteStudent(conn, delId);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    try {
                        conn.close();
                    } catch (Exception ignored) {}
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
