package Torres;

import java.util.*;

public class WarehouseLoadingSystem {
    private static ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
    private static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n   Warehouse Loading System   ");
            System.out.println("[1] Store item (push)");
            System.out.println("[2] View warehouse stack");
            System.out.println("[3] Register arriving truck (enqueue)");
            System.out.println("[4] View waiting trucks");
            System.out.println("[5] Load next truck (pop + poll)");
            System.out.println("[0] Exit");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> storeItem();
                case 2 -> viewWarehouse();
                case 3 -> registerTruck();
                case 4 -> viewTrucks();
                case 5 -> loadNextTruck();
                case 0 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

 
    private static void storeItem() {
        System.out.print("Enter item code: ");
        String code = sc.nextLine();
        System.out.print("Enter item name: ");
        String name = sc.nextLine();
        System.out.print("Enter quantity: ");
        int qty = Integer.parseInt(sc.nextLine());

        Item item = new Item(code, name, qty);
        warehouseStack.push(item); 
        System.out.println("Stored: " + item);
    }


    private static void viewWarehouse() {
        if (warehouseStack.isEmpty()) {
            System.out.println("Warehouse is empty.");
            return;
        }
        System.out.println("TOP →");
        for (Item item : warehouseStack) {
            System.out.println(item);
        }
        System.out.println("← BOTTOM");
    }

 
    private static void registerTruck() {
        System.out.print("Enter truck plate: ");
        String plate = sc.nextLine();
        System.out.print("Enter driver name: ");
        String driver = sc.nextLine();

        Truck truck = new Truck(plate, driver);
        truckQueue.offer(truck); 
        System.out.println("Registered: " + truck);
    }

 
    private static void viewTrucks() {
        if (truckQueue.isEmpty()) {
            System.out.println("No trucks waiting.");
            return;
        }
        System.out.println("FRONT →");
        for (Truck truck : truckQueue) {
            System.out.println(truck);
        }
        System.out.println("← REAR");
    }


    private static void loadNextTruck() {
        if (warehouseStack.isEmpty()) {
            System.out.println("No items available in warehouse.");
            return;
        }
        if (truckQueue.isEmpty()) {
            System.out.println("No trucks waiting.");
            return;
        }

        Item item = warehouseStack.pop(); 
        Truck truck = truckQueue.poll(); 

        System.out.println("Loaded: " + item + " → " + truck);
        System.out.println("Remaining items in warehouse: " + warehouseStack.size());
        System.out.println("Remaining trucks waiting: " + truckQueue.size());
    }
}