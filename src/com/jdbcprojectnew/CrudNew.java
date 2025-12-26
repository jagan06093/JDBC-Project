package com.jdbcprojectnew;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class CrudNew {

	public  static void insertInfo(Connection con, Scanner scr) {
		String query = "insert into studentinfo values(?,?,?,?)";
		System.out.println("How many students to insert :");
		int rows = scr.nextInt();
		scr.nextLine();

		try {
			PreparedStatement pst = con.prepareStatement(query);
			for (int i = 1; i <= rows; i++) {
				System.out.println("Student " + i + ":");
				System.out.println("Enter a ID : ");
				int id = scr.nextInt();
				scr.nextLine();
				
				System.out.println("Enter a name : ");
				String name = scr.nextLine();
				
				System.out.println("Enter a email : ");
				String email = scr.nextLine();
				
				System.out.println("Enter a course : ");
				String course = scr.nextLine();
				
				pst.setInt(1, id);

				pst.setString(2, name);
				pst.setString(3, email);
				pst.setString(4, course);

				pst.executeUpdate();

				System.out.println("Inserted " + name);

			}

		} catch (Exception e) {
			System.out.println("Inserted error : " + e.getMessage());
		}
	}

	public static void readAllStudents(Connection conn) {
		String sql = "SELECT * FROM studentinfo";
		try (PreparedStatement pst = conn.prepareStatement(sql);
				ResultSet rs = pst.executeQuery()) {
			while (rs.next()) {
				System.out.println("ID: " + rs.getInt("id") 
				+ ", Name: " + rs.getString("name") 
				+ ", Email: "+ rs.getString("email") 
				+ ", Course: " + rs.getString("course"));
			}
		} catch (Exception e) {
			System.out.println("Select error: " + e.getMessage());
		}
	}

	public static void updateStudentname(Connection con, Scanner scr) {
		String query = "update studentinfo  set Name=? where ID=?";

		System.out.print("Enter new name: ");
		String newName = scr.nextLine();

		System.out.print("Enter ID to update : ");
		int id = scr.nextInt();

		try (PreparedStatement pst = con.prepareStatement(query)) {

			pst.setString(1, newName);
			pst.setInt(2, id);

			int rows = pst.executeUpdate();
			System.out.println(rows > 0 ? "Student updated." : "Student not found.");

		} catch (Exception e) {
			System.out.println("Update error: " + e.getMessage());
		}
	}

	public static void deleteStudentname(Connection con, Scanner scr) {
		String query = "delete from  studentinfo where ID=? ";

		System.out.print("Enter student ID to delete: ");
		int id = scr.nextInt();
		scr.nextLine();

		try (PreparedStatement pst = con.prepareStatement(query)) {
			pst.setInt(1, id);
			int rows = pst.executeUpdate();
			System.out.println(rows > 0 ? "Student deleted." : "Student not found.");

		} catch (Exception e) {
			System.out.println("Delete error: " + e.getMessage());
		}

	}

	public static void main(String[] args) {
		Connection con = DBConnection.getConnection();
		if (con == null) {
			System.out.println("Could not connect database");
			return;
		}

		Scanner scr = new Scanner(System.in);
		
		
		while(true) {
			    System.out.println("---- Student Management ----");
	            System.out.println("1. Insert Students");
	            System.out.println("2. View All Students");
	            System.out.println("3. Update Student Name");
	            System.out.println("4. Delete Student");
	            System.out.println("5. Exit");
	            System.out.print("Enter your choice: ");
	            int choice = scr.nextInt();
	            scr.nextLine();
	            
	            switch(choice) {
	            case 1:
	            	insertInfo(con,scr);
	            	break;
	            case 2:
	            	readAllStudents(con);
	            	break;
	            case 3:
	            	updateStudentname(con,scr);
	            	break;
	            case 4:
	            	deleteStudentname(con,scr);
	            	break;
	            case 5:
	            	System.out.println("Closing program");
	            	try{con.close();
	            	} catch
	            		(Exception e) {
	            		
	            	}
	            	return;
	            default:
                    System.out.println("Invalid choice.");
	            	
	            		
	            	
	            }
	            
		}

	}

}
