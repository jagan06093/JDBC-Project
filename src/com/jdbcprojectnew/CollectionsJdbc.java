package com.jdbcprojectnew;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Product {
	int id;
	String name;
	int quantity;
	double price;

	public Product(int id, String name, int quantity, double price) {
		this.id = id;
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}

}

public class CollectionsJdbc {

	public static boolean productExists(Connection con, int id) {
		String query = "select 1 from products where id = ?";
		try (PreparedStatement pst = con.prepareStatement(query)) {
			pst.setInt(1, id);
			ResultSet rs = pst.executeQuery();
			return rs.next();

		} catch (Exception e) {
			System.out.println("Validation error :" + e.getMessage());
			return false;
		}

	}

	public static void addProduct(Connection con, Scanner scr) {
	    String query = "insert into products values (?, ?, ?, ?)";
	    List<Product> products = new ArrayList<>();

	    System.out.println("Enter how many products to insert:");
	    int rows = scr.nextInt();
	    scr.nextLine(); 

	    
	    for (int i = 1; i <= rows; i++) {
	        System.out.println("Product " + i + " details:");

	        System.out.print("Enter ID: ");
	        int id = scr.nextInt();
	        scr.nextLine();

	        System.out.print("Enter Product Name: ");
	        String name = scr.nextLine();

	        System.out.print("Enter Quantity: ");
	        int quantity = scr.nextInt();

	        System.out.print("Enter Price: ");
	        double price = scr.nextDouble();
	        scr.nextLine();

	        products.add(new Product(id, name, quantity, price));
	    }

	    
	    try (PreparedStatement pst = con.prepareStatement(query)) {
	        for (Product p : products) {
	            pst.setInt(1, p.id);
	            pst.setString(2, p.name);
	            pst.setInt(3, p.quantity);
	            pst.setDouble(4, p.price);
	            pst.executeUpdate();

	            System.out.println("Product " + p.id + " inserted.");
	        }
	    } catch (Exception e) {
	        System.out.println("Insert error: " + e.getMessage());
	    }
	}


	public static void selectProduct(Connection con) {
		String query = "select * from products ";

		try (PreparedStatement pst = con.prepareStatement(query)) {
			ResultSet rs = pst.executeQuery();

			while (rs.next()) {
				System.out.println("ID : " + rs.getInt("id") + ",ProductName : " + rs.getString("name") + ",Quantity : "
						+ rs.getInt("quantity") + ",Price : " + rs.getDouble("price"));
			}

		} catch (Exception e) {
			System.out.println("Select error ;" + e.getMessage());
		}

	}

	public static void updatePriceById(Connection con, Scanner scr) {
		System.out.println("Enter a Id to update:");
		int id = scr.nextInt();

		if (!productExists(con, id)) {
			System.out.println("Product not found");
			return;

		}

		System.out.println("Enter a new Price :");
		double newPrice = scr.nextDouble();
		scr.nextLine();

		String query = "update products set price =? where id =?";
		try (PreparedStatement pst = con.prepareStatement(query)) {
			pst.setDouble(1, newPrice);
			pst.setInt(2, id);
			pst.executeUpdate();
			System.out.println("New price is Updated ");
		} catch (Exception e) {
			System.out.println("Update error :" + e.getMessage());
		}

	}

	public static void deleteProductById(Connection con, Scanner scr) {
		System.out.println("Enter a Id to delete :");
		int id = scr.nextInt();
		scr.nextLine();

		if (!productExists(con, id)) {
			System.out.println("Product not Found");
			return;
		}

		String query = "delete from products where ID =?";
		try (PreparedStatement pst = con.prepareStatement(query)) {
			pst.setInt(1, id);
			pst.executeUpdate();
			System.out.println("Product " + id + " deleted");
		} catch (Exception e) {
			System.out.println("Delete error : " + e.getMessage());
		}

	}

	public static void main(String[] args) {

		Connection con = DBConnection.getConnection();
		if (con == null) {
			System.out.println("Could not connect Database");
			return;
		}

		Scanner scr = new Scanner(System.in);

		while (true) {
			System.out.println("----- Product Inventory Menu -----");
			System.out.println("1. Add Product");
			System.out.println("2. View Products");
			System.out.println("3. Update Product Price");
			System.out.println("4. Delete Product");
			System.out.println("5. Exit");
			System.out.print("Choose an option: ");
			int choice = scr.nextInt();
			scr.nextLine();

			switch (choice) {

			case 1:
				addProduct(con, scr);
				break;
			case 2:
				selectProduct(con);
				break;
			case 3:
				updatePriceById(con, scr);
				break;
			case 4:
				deleteProductById(con, scr);
				break;
			case 5:
				System.out.println("----Existing----");
				try {
					con.close();
				} catch (Exception e) {
				
				}
				scr.close();
				return;

			default:
				System.out.println("Invalid option.");

			}
		}

	}

}
