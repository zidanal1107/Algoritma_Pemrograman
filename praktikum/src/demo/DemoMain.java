package demo;

import com.fasterxml.jackson.databind.JsonNode;
import demo.data.GetData;
import demo.data.GetData4;
import demo.module1.BubbleSort;
import demo.module1.SelectionSort;
import demo.module2.InsertionSort;
import demo.module2.ShellSort;
import demo.module3.MergeSort;
import demo.module3.QuickSort;
import demo.module4.BinarySearch;
import demo.module4.InterpolationSearch;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DemoMain {
    static int[] data;
    static String[] name;
    static int[] products;
    static String[] users;

    static void OptionSort(Scanner in, String sortOrder) {
        BubbleSort bs = new BubbleSort();
        SelectionSort ss = new SelectionSort();
        InsertionSort is = new InsertionSort();
        ShellSort shs = new ShellSort();
        MergeSort ms = new MergeSort();
        QuickSort qs = new QuickSort();

        System.out.printf("--- %s Menu ---\n", sortOrder);
        System.out.println("1. Bubble sort.\n2. Selection sort.\n3. Insertion sort.\n4. Shell sort.\n5. Merge sort.\n6. Quick sort.");
        System.out.print("Enter choice: ");
        int optionAs = in.nextInt();
        in.nextLine();

        if (sortOrder.equals("Ascending")) {
            switch (optionAs) {
                case 1 -> bs.Ascending(data, name);
                case 2 -> ss.Ascending(data, name);
                case 3 -> is.Ascending(data, name);
                case 4 -> shs.Ascending(data, name);
                case 5 -> ms.Ascending(data, name);
                case 6 -> qs.Ascending(data, name);
                default -> System.out.println("Invalid choice");
            }
        } else {
            switch (optionAs) {
                case 1 -> bs.Descending(data, name);
                case 2 -> ss.Descending(data, name);
                case 3 -> is.Descending(data, name);
                case 4 -> shs.Descending(data, name);
                case 5 -> ms.Descending(data, name);
                case 6 -> qs.Descending(data, name);
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void OptionSearch(Scanner in, JsonNode datas) {
        System.out.println("\n--- Menu Search ---");
        System.out.println("1. Binary search\n2. Interpolation search");
        System.out.print("Enter choice: ");
        int choiceSrc = in.nextInt();
        in.nextLine();

        System.out.println("\n--- Menu Search ---");
        System.out.println("1. Users\n2. Products");
        System.out.print("Enter choice: ");
        int choiceN = in.nextInt();
        in.nextLine();

        if (choiceSrc == 1) {
            if (choiceN == 1) {
                printData("users",users);
                System.out.print("Enter username to search: ");
                String target = in.nextLine();
                target = target.toLowerCase();
                int index = BinarySearch.searchString(users, target);
                if (index < 0) {
                    System.out.println("\nUser not found\n");
                } else {
                    System.out.println(" | "+datas.get("users").get(index) + " at index " + index+"\n");
                }
            } else if (choiceN == 2) {
                printData("products", Arrays.stream(products).boxed().toArray(Integer[]::new));
                System.out.print("Enter product price to search: ");
                int target = in.nextInt();
                in.nextLine();
                int index = BinarySearch.searchInt(products, target);
                if (index < 0) {
                    System.out.println("\nProduct not found"+index+"\n");
                } else {
                    System.out.println(
                            "\nId     : " + datas.get("products").get(index).get("id") +
                                    "\nName   : " + datas.get("products").get(index).get("name") +
                                    "\nPrice  : " + datas.get("products").get(index).get("price") +
                                    "\nAt index " + index+"\n"
                    );
                }
            }
        } else if (choiceSrc == 2) {
            if (choiceN == 1) {
                printData("users", users);
                System.out.print("Enter username to search: ");
                String target = in.nextLine();
                target = target.toLowerCase();
                int index = InterpolationSearch.searchString(users, target);
                if (index < 0) {
                    System.out.println("\nUser not found\n");
                } else {
                    System.out.println(datas.get("users").get(index) + " at index " + index+"\n");
                }
            } else if (choiceN == 2) {
                printData("products", Arrays.stream(products).boxed().toArray(Integer[]::new));
                System.out.print("Enter product price to search: ");
                int target = in.nextInt();
                in.nextLine();
                int index = InterpolationSearch.searchInt(products, target);
                if (index < 0) {
                    System.out.println("\nProduct not found\n");
                } else {
                    System.out.println(
                            "Id     : " + datas.get("products").get(index).get("id") +
                                    "\nName   : " + datas.get("products").get(index).get("name") +
                                    "\nPrice  : " + datas.get("products").get(index).get("price") +
                                    "\nAt index " + index+"\n"
                    );
                }
            }
        }
    }

    static <T> void printData(String title, T[] data) {
        int i = 0;
        System.out.printf("Data %s:\n",title);
        for (T n : data) {
            i++;
            System.out.printf("%2d. %-14s", i, "[" + n + "]");
            if (i % 5 == 0) System.out.println();
        }
        System.out.println();
    }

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
        System.out.println("1. Show like with ascending.\n2. Show like with descending.\n3. Search data.\n4. Exit");
        System.out.print("Select option (1-4): ");
        int option = in.nextInt();
        in.nextLine();

        String sort;
        if (option == 1) {
            sort = "Ascending";
            OptionSort(in, sort);
            return true;
        } else if (option == 2) {
            sort = "Descending";
            OptionSort(in, sort);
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

            OptionSearch(in, datass);
            return true;
        } else if (option == 4) {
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