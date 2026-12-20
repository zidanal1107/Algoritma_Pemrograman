package demo;

import com.fasterxml.jackson.databind.JsonNode;
import demo.module1.BubbleSort;
import demo.module1.SelectionSort;
import demo.module2.InsertionSort;
import demo.module2.ShellSort;
import demo.module3.MergeSort;
import demo.module3.QuickSort;
import demo.module4.BinarySearch;
import demo.module4.InterpolationSearch;
import demo.module5.FibonacciSearch;
import demo.module6.BST;

import java.util.Arrays;
import java.util.Scanner;

public class OptionController {

    public static void OptionSort(Scanner in, String sortOrder, int[] data, String[] name) {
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

    public static void OptionSearch(Scanner in, JsonNode datas, String[] users, int[] products) {
        System.out.println("\n--- Menu Search ---");
        System.out.println("1. Binary search\n2. Interpolation search\n3. Fibonacci search\n4. Search History");
        System.out.print("Enter choice: ");
        int choiceSrc = in.nextInt();
        in.nextLine();

        int choiceN = 0;
        if (choiceSrc != 3) {
            System.out.println("\n--- Menu Search ---");
            System.out.println("1. Users\n2. Products");
            System.out.print("Enter choice: ");
            choiceN = in.nextInt();
            in.nextLine();
        }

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
        } else if (choiceSrc == 3) {
            printData("users",users);
            System.out.print("Enter username to search: ");
            String target = in.nextLine();
            target = target.toLowerCase();
            int index = FibonacciSearch.fibonacciSearch(users, target, users.length);
            if (index < 0) {
                System.out.println("\nUser not found\n");
            } else {
                System.out.println(" | "+datas.get("users").get(index) + " at index " + index+"\n");
            }
        } else if (choiceSrc == 4) {
            boolean inSearchMenu = true;
            while (inSearchMenu) {
                System.out.println("\n--- Search History ---");
                System.out.println("1. Add query");
                System.out.println("2. Search query");
                System.out.println("3. Show history (sorted)");
                System.out.println("4. Show tree structure");
                System.out.println("5. Back");
                System.out.print("Choose: ");
                String sub = in.nextLine().trim();

                switch (sub) {
                    case "1":
                        System.out.print("Enter query: ");
                        BST.insert(in.nextLine());
                        break;
                    case "2":
                        System.out.print("Enter query to search: ");
                        BST.search(in.nextLine());
                        break;
                    case "3":
                        BST.inOrder();
                        break;
                    case "4":
                        BST.printStructure();
                        break;
                    case "5":
                        inSearchMenu = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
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
}
