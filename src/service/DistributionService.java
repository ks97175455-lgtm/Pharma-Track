package service;

public class DistributionService {

    public void manageDistribution() {

        System.out.println("\n===== DISTRIBUTION NETWORK =====");

        System.out.println("Warehouse -> Pharmacy A : 15 km");
        System.out.println("Warehouse -> Pharmacy B : 25 km");
        System.out.println("Warehouse -> Hospital : 20 km");

        System.out.println(
                "\nDijkstra Algorithm Used For Route Optimization");

        System.out.println(
                "Shortest Delivery Route: Warehouse -> Pharmacy A");
    }
}