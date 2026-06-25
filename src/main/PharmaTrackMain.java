package main;

import java.util.Scanner;

import co1_trees.AVLMedicine;
import co1_trees.BSTMedicine;
import co3_graph.Graph;
import co4_shortestpath.Dijkstra;
import co4_shortestpath.BellmanFord;
import co4_shortestpath.FloydWarshall;
import co5_sorting.MergeSort;
import co5_sorting.QuickSort;
import co5_sorting.HeapSort;
import co5_sorting.CountingSort;
import co5_sorting.RadixSort;
import co6_dp_greedy.LCS;
import co6_dp_greedy.LIS;
import co6_dp_greedy.MatrixChain;
import co6_dp_greedy.ZeroOneKnapsack;
import co6_dp_greedy.ActivitySelection;
import co6_dp_greedy.FractionalKnapsack;
import co6_dp_greedy.HuffmanCoding;
import service.AnalyticsService;

import model.Medicine;

import service.InventoryService;

public class PharmaTrackMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryService inventory =
                new InventoryService();

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("          PHARMATRACK SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Inventory Management");
            System.out.println("2. Binary Search Tree");
            System.out.println("3. AVL Tree");
            System.out.println("4. Multiway Tree");
            System.out.println("5. Graph Algorithms");
            System.out.println("6. Shortest Path Algorithms");
            System.out.println("7. Sorting Algorithms");
            System.out.println("8. Dynamic Programming");
            System.out.println("9. Greedy Algorithms");
            System.out.println("10. Analytics");
            System.out.println("11. Exit");

            System.out.print("\nEnter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    inventoryMenu(sc, inventory);
                    break;

                case 2:
                    bstMenu(sc, inventory);
                    break;

                case 3:
                    avlMenu(sc, inventory);
                    break;

                case 4:
                    System.out.println("\nB-Tree Module");
                    break;

                case 5:

                    Graph graph = Graph.sampleGraph();

                    int graphChoice;

                    do {

                        System.out.println("\n========== GRAPH ==========");
                        System.out.println("1. BFS");
                        System.out.println("2. DFS");
                        System.out.println("3. Back");

                        System.out.print("Enter Choice : ");

                        graphChoice = sc.nextInt();

                        switch (graphChoice) {

                            case 1:
                                graph.bfs(0);
                                break;

                            case 2:
                                graph.dfs(0);
                                break;

                            case 3:
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }

                    } while (graphChoice != 3);

                    break;

                case 6:

                    Dijkstra dijkstra =
                            new Dijkstra();

                    int[][] graph1 =
                            Dijkstra.sampleGraph();

                    int shortestChoice;

                    do {

                        System.out.println("\n========== SHORTEST PATH ==========");

                        System.out.println("1. Dijkstra");

                        System.out.println("2. Bellman Ford");

                        System.out.println("3. Floyd Warshall");

                        System.out.println("4. Back");

                        System.out.print("Choice : ");

                        shortestChoice =
                                sc.nextInt();

                        switch (shortestChoice) {

                            case 1:

                                dijkstra.shortestPath(
                                        graph1,
                                        0);

                                break;

                            case 2:

                            	BellmanFord bf =
                            	        new BellmanFord();

                            	bf.shortestPath(0);

                            	break;

                            case 3:

                            	FloydWarshall fw =
                            	        new FloydWarshall();

                            	fw.shortestPath(
                            	        FloydWarshall.sampleGraph());

                            	break;
                        }

                    } while (shortestChoice != 4);

                    break;

                case 7:

                    int sortChoice;

                    do {

                        System.out.println("\n========== SORTING ==========");
                        System.out.println("1. Merge Sort");
                        System.out.println("2. Quick Sort");
                        System.out.println("3. Heap Sort");
                        System.out.println("4. Counting Sort");
                        System.out.println("5. Radix Sort");
                        System.out.println("6. Back");

                        System.out.print("Choice : ");

                        sortChoice = sc.nextInt();

                        switch (sortChoice) {

                            case 1:

                                MergeSort merge =
                                        new MergeSort();

                                merge.sort(
                                        inventory.getMedicines());

                                merge.display(
                                        inventory.getMedicines());

                                break;

                            case 2:

                                QuickSort quick =
                                        new QuickSort();

                                quick.sort(
                                        inventory.getMedicines());

                                quick.display(
                                        inventory.getMedicines());

                                break;

                            case 3:

                                HeapSort heap =
                                        new HeapSort();

                                heap.sort(
                                        inventory.getMedicines());

                                heap.display(
                                        inventory.getMedicines());

                                break;

                            case 4:

                                CountingSort counting =
                                        new CountingSort();

                                counting.sort(
                                        inventory.getMedicines());

                                counting.display(
                                        inventory.getMedicines());

                                break;

                            case 5:

                                RadixSort radix =
                                        new RadixSort();

                                radix.sort(
                                        inventory.getMedicines());

                                radix.display(
                                        inventory.getMedicines());

                                break;
                        }

                    } while (sortChoice != 6);

                    break;

                case 8:

                    int dpChoice;

                    do {

                        System.out.println("\n========== DYNAMIC PROGRAMMING ==========");

                        System.out.println("1. Longest Common Subsequence");

                        System.out.println("2. Longest Increasing Subsequence");

                        System.out.println("3. Matrix Chain Multiplication");

                        System.out.println("4. 0/1 Knapsack");

                        System.out.println("5. Back");

                        System.out.print("Choice : ");

                        dpChoice = sc.nextInt();

                        switch (dpChoice) {

                            case 1:

                                LCS lcs = new LCS();

                                lcs.findLCS(
                                        "PARACETAMOL",
                                        "PARAMEDICAL");

                                break;

                            case 2:

                                LIS lis = new LIS();

                                int arr[] = {
                                        1005,
                                        1001,
                                        1007,
                                        1003,
                                        1008,
                                        1010
                                };

                                lis.findLIS(arr);

                                break;

                            case 3:

                                MatrixChain matrix =
                                        new MatrixChain();

                                int[] dimensions = {
                                        10,
                                        20,
                                        30,
                                        40,
                                        30
                                };

                                matrix.findMinimumCost(dimensions);

                                break;

                            case 4:

                                ZeroOneKnapsack knapsack =
                                        new ZeroOneKnapsack();

                                int[] weights = {
                                        2,
                                        3,
                                        4,
                                        5
                                };

                                int[] profits = {
                                        3,
                                        4,
                                        5,
                                        6
                                };

                                knapsack.solve(
                                        5,
                                        weights,
                                        profits);

                                break;

                            case 5:

                                break;

                            default:

                                System.out.println(
                                        "Invalid Choice");
                        }

                    } while (dpChoice != 5);

                    break;

                case 9:

                    int greedyChoice;

                    do{

                        System.out.println("\n========== GREEDY ==========");

                        System.out.println("1. Activity Selection");

                        System.out.println("2. Fractional Knapsack");

                        System.out.println("3. Huffman Coding");

                        System.out.println("4. Back");

                        System.out.print("Choice : ");

                        greedyChoice=sc.nextInt();

                        switch(greedyChoice){

                            case 1:

                                ActivitySelection activity=
                                        new ActivitySelection();

                                activity.solve();

                                break;

                            case 2:

                                FractionalKnapsack fractional=
                                        new FractionalKnapsack();

                                fractional.solve();

                                break;

                            case 3:

                                HuffmanCoding huffman=
                                        new HuffmanCoding();

                                huffman.buildTree();

                                break;

                            case 4:

                                break;

                            default:

                                System.out.println(
                                        "Invalid Choice");
                        }

                    }while(greedyChoice!=4);

                    break;

                case 10:

                    AnalyticsService analytics =
                            new AnalyticsService(
                                    inventory.getMedicines());

                    analytics.generateReport();

                    break;

                case 11:
                    System.out.println("\nThank You for using PharmaTrack.");
                    break;

                default:
                    System.out.println("\nInvalid Choice.");
            }

        } while (choice != 11);

        sc.close();
    }

    // ---------------- Inventory ----------------

    static void inventoryMenu(Scanner sc,
                              InventoryService inventory) {

        int choice;

        do {

            System.out.println("\n========== INVENTORY ==========");
            System.out.println("1. Add Medicine");
            System.out.println("2. View Medicines");
            System.out.println("3. Search Medicine");
            System.out.println("4. Update Medicine");
            System.out.println("5. Delete Medicine");
            System.out.println("6. Back");

            System.out.print("Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    inventory.addMedicine(sc);
                    break;

                case 2:
                    inventory.displayMedicines();
                    break;

                case 3:

                    System.out.print("Medicine ID : ");

                    int id = sc.nextInt();

                    Medicine m =
                            inventory.searchMedicine(id);

                    if (m != null)
                        m.displayMedicine();
                    else
                        System.out.println("Medicine Not Found");

                    break;

                case 4:
                    inventory.updateMedicine(sc);
                    break;

                case 5:
                    inventory.deleteMedicine(sc);
                    break;
            }

        } while (choice != 6);
    }

    // ---------------- BST ----------------

    static void bstMenu(Scanner sc,
                        InventoryService inventory) {

        BSTMedicine bst = new BSTMedicine();

        for (Medicine m :
                inventory.getMedicines()) {

            bst.insert(m);
        }

        System.out.println("\n===== BST =====");
        bst.displayMedicines();

        System.out.print("\nEnter Medicine ID : ");

        int id = sc.nextInt();

        bst.searchMedicine(id);
    }

    // ---------------- AVL ----------------

    static void avlMenu(Scanner sc,
                        InventoryService inventory) {

        AVLMedicine avl =
                new AVLMedicine();

        for (Medicine m :
                inventory.getMedicines()) {

            avl.insert(m);
        }

        System.out.println("\n===== AVL =====");

        avl.displayMedicines();

        System.out.print("\nEnter Medicine ID : ");

        int id = sc.nextInt();

        avl.searchMedicine(id);
    }

}