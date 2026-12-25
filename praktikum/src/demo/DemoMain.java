package demo;

import com.fasterxml.jackson.databind.JsonNode;
import demo.data.GetData;
import demo.data.GetData4;
import demo.module4.BinarySearch;
import demo.module5.GreedyCoinChange;
import demo.module6.BST;
import demo.module6.Huffman;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DemoMain {
    static int[] data;
    static String[] name;
    static int[] products;
    static String[] users;

    static boolean homeMenu(Scanner in, GetData test, GetData4 data4) {
        JsonNode datas = test.getData();
        int size = datas.size();
        if (datas != null && !datas.isEmpty()) {
            data = new int[size];
            name = new String[size];
            for (int i = 0; i < size; i++) {
                data[i] = datas.get(i).get("followers").asInt();
                name[i] = datas.get(i).get("name").asText();
            }
        }

        System.out.println("=== HOME MENU ===");
        System.out.println("1. Show like with ascending.\n2. Show like with descending.\n3. Search data.\n" +
                "4. Product Sales\n5. History Searching\n6. Chat Message Compression\n0. Exit");
        System.out.print("Select option (1-5): ");
        int option = in.nextInt();
        in.nextLine();

        String sort;
        if (option == 1) {
            sort = "Ascending";
            OptionController.OptionSort(in, sort, data, name);
            return true;
        } else if (option == 2) {
            sort = "Descending";
            OptionController.OptionSort(in, sort, data, name);
            return true;
        } else if (option == 3) {
            JsonNode datass = data4.getData();
            JsonNode userNode = datass.get("users");
            JsonNode productNode = datass.get("products");

            users = new String[userNode.size()];
            products = new int[productNode.size()];
            for (int i = 0; i < userNode.size(); i++) {
                users[i] = userNode.get(i).asText();
            }
            for (int i = 0; i < productNode.size(); i++) {
                products[i] = productNode.get(i).get("price").asInt();
            }

            OptionController.OptionSearch(in, datass, users, products);
            return true;
        } else if (option == 4) {
            JsonNode datass = data4.getData();
            JsonNode productNode = datass.get("products");
            products = new int[productNode.size()];
            String[] name = new String[productNode.size()];
            for (int i = 0; i < productNode.size(); i++) {
                products[i] = productNode.get(i).get("price").asInt();
                name[i] = productNode.get(i).get("name").asText();
            }
            Arrays.sort(name);

            OptionController.printData("Name product", name);

            System.out.print("Enter name product to search: ");
            String target = in.nextLine();

            int index = BinarySearch.searchString(name, target);

            System.out.printf("\nName: %s | Price: %d\n", name[index], products[index]);
            System.out.print("Enter total product: ");
            int totalP = in.nextInt();

            int total = products[index] * totalP;

            System.out.print("Total price: " + total + "\nEnter cash in: ");
            int cashIn = in.nextInt();
            in.nextLine();

            GreedyCoinChange.coin(total, cashIn);

            return true;
        } else if (option == 5) {
            System.out.println("\n--- Search History ---");
            System.out.println("1. Add query");
            System.out.println("2. Search query");
            System.out.println("3. Show history (sorted)");
            System.out.println("4. Show tree structure");
            System.out.println("5. Back");
            System.out.print("Choose: ");
            int sub = in.nextInt();
            in.nextLine();

            switch (sub) {
                case 1:
                    System.out.print("Enter query: ");
                    BST.insert(in.nextLine());
                    break;
                case 2:
                    System.out.print("Enter query to search: ");
                    BST.search(in.nextLine());
                    break;
                case 3:
                    BST.inOrder();
                    break;
                case 4:
                    BST.printStructure();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
            return true;
        } else if (option == 6) {
            System.out.print("Enter chat message: ");
            String message = in.nextLine();
            new Huffman().compress(message);
            return true;
        } else if (option == 0) {
            System.out.println("Exit the program");
            return false;
        } else {
            throw new IllegalArgumentException("Choose 1-3");
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean running = true;
        GetData test = new GetData();
        GetData4 data4 = new GetData4();
        while (running) {
            try {
                running = homeMenu(in, test, data4);
            } catch (InputMismatchException im) {
                System.out.println("\nERROR! Invalid option\n");
                in.nextLine();
            } catch (IllegalArgumentException il) {
                System.out.println("\nERROR! option" + il.getMessage() + "\n");
            }
        }
        in.close();
    }
}