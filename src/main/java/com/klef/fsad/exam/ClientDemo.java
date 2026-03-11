package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {
        // Create session factory
        SessionFactory factory = new Configuration()
                                .configure("hibernate.cfg.xml")
                                .addAnnotatedClass(Inventory.class)
                                .buildSessionFactory();

        // Create session
        Session session = factory.getCurrentSession();

        try {
            // 1. Insert a record
            System.out.println("Creating new Inventory object...");
            Inventory tempInventory1 = new Inventory("Desktop", "Dell Optiplex", "Available");
            Inventory tempInventory2 = new Inventory("Monitor", "Samsung 27 inch", "Available");

            // Start a transaction
            session.beginTransaction();

            // Save the objects
            System.out.println("Saving the inventory objects...");
            session.save(tempInventory1);
            session.save(tempInventory2);

            // Commit transaction
            session.getTransaction().commit();
            System.out.println("Inserted objects successfully!");

            // 2. Delete a record based on ID
            // We'll delete the first inserted object (tempInventory1)
            int idToDelete = tempInventory1.getId();
            
            // Get a new session and start transaction
            session = factory.getCurrentSession();
            session.beginTransaction();

            // Retrieve the object by id
            System.out.println("\nRetrieving inventory with id: " + idToDelete);
            Inventory inventoryToDelete = session.get(Inventory.class, idToDelete);

            // Delete the object
            if (inventoryToDelete != null) {
                System.out.println("Deleting inventory: " + inventoryToDelete);
                session.delete(inventoryToDelete);
            } else {
                System.out.println("Inventory with ID " + idToDelete + " not found!");
            }

            // Commit transaction
            session.getTransaction().commit();
            System.out.println("Deletion complete!");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            factory.close();
        }
    }
}
