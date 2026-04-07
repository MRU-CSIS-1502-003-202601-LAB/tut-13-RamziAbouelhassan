package main;

import java.util.ArrayList;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;
import java.io.PrintWriter;


/**
 * Manages the inventory of RPG Loot.
 */
public class LootManager {
    private ArrayList<Loot> inventory;

    private LootManager() {
        this.inventory = new ArrayList<>();
    }
 
    public static LootManager load(String filePath) throws FileNotFoundException {

        LootManager loots = new LootManager();

        Scanner fileScanner = new Scanner(new File(filePath));

        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {
            String[] itemParts = fileScanner.nextLine().split(",");

            Loot items = LootFactory.create(itemParts);
            loots.add(items);
        }
        fileScanner.close();

        return loots;
    }
    /**
     * Polymorphically displays all items in the inventory.
     */
    public void displayInventory() {
        System.out.println();
        System.out.println("--- Current Inventory ---");
        for (Loot item : inventory) {
            System.out.println(item.getName() + " [" + item.getRarity() + "] - " +
            item.getEffectDescription());
        }
        System.out.println("-------------------------");
        System.out.println();
    }

    public void save(String filePath) throws FileNotFoundException {
        PrintWriter fileWriter = new PrintWriter(new File(filePath));
        fileWriter.println("TYPE,NAME,RARITY,SPECIAL_1");
        for (Loot item : inventory) {
            fileWriter.println(item.asCsvRow());
        }
        fileWriter.close();
    }

    public void add(Loot loot) {
        if (loot != null) {
        inventory.add(loot);
        }
    }
}