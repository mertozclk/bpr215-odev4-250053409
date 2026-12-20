import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TreeMap;

public class Main {

    private static final String SARAY = "Saray";
    private static final String KADIPASA = "Kadıpaşa";
    private static final String OBA = "Oba";
    private static final String CIKCILLI = "Cikcikli";
    private static final String TOSMUR = "Tosmur";
    private static final String KESTEL = "Kestel";
    private static final String MAHMUTLAR = "Mahmutlar";
    private static final String KONAKLI = "Konaklı";
    private static final String TURKLER = "Türkler";
    private static final String AVSALLAR = "Avsallar";

    public static void main(String[] args) {
        String ogrIsim = "Mert Özçelik";
        long ogrNo = 250053409L;

        System.out.println("BPR215 Ödev 4 | " + ogrIsim + " | " + ogrNo);
        System.out.println();

        List<FaultTicket> tickets = new ArrayList<>();
        tickets.add(new FaultTicket(KESTEL, "Trafo arızası", 1));
        tickets.add(new FaultTicket(OBA, "Sokak lambası yanmıyor", 3));
        tickets.add(new FaultTicket(AVSALLAR, "Su borusu patladı", 1));
        tickets.add(new FaultTicket(TOSMUR, "Elektrik kesintisi", 2));
        tickets.add(new FaultTicket(KONAKLI, "Sinyal direği eğildi", 2));
        tickets.add(new FaultTicket(MAHMUTLAR, "Kablo koptu", 1));
        tickets.add(new FaultTicket(CIKCILLI, "Sayaç arızası", 3));
        tickets.add(new FaultTicket(TURKLER, "Pano yangını riski", 1));

        MinHeap<FaultTicket> customHeap = new MinHeap<>();
        Queue<FaultTicket> javaPriorityQueue = new PriorityQueue<>();

        for (FaultTicket ticket : tickets) {
            customHeap.insert(ticket);
            javaPriorityQueue.add(ticket);
        }

        List<FaultTicket> customOrder = new ArrayList<>();
        List<FaultTicket> priorityQueueOrder = new ArrayList<>();

        while (!customHeap.isEmpty()) {
            customOrder.add(customHeap.removeMin());
        }
        while (!javaPriorityQueue.isEmpty()) {
            priorityQueueOrder.add(javaPriorityQueue.poll());
        }

        System.out.println("=== Heap vs PriorityQueue Karşılaştırması ===");
        for (int i = 0; i < tickets.size(); i++) {
            System.out.printf("%-42s | %-42s%n", customOrder.get(i), priorityQueueOrder.get(i));
        }
        System.out.println("Sıralama aynı omı? " + customOrder.equals(priorityQueueOrder));
        System.out.println();

        // 8 taneyi tekrar ekleyelim bakalıms
        for (FaultTicket ticket : tickets) {
            customHeap.insert(ticket);
        }

        // Graf kurulumu
        NeighborhoodGraph graph = buildNeighborhoodGraph();

        System.out.println("=== Graf Gezinme ve En Kısa Yollar ===");
        System.out.println("BFS (Saray): " + graph.bfsOrder(SARAY));
        System.out.println("DFS (Saray): " + graph.dfsOrder(SARAY));
        System.out.println("En kısa yol Saray -> Mahmutlar: " + graph.shortestPath(SARAY, MAHMUTLAR));
        System.out.println("En kısa yol Saray -> Avsallar: " + graph.shortestPath(SARAY, AVSALLAR));
        System.out.println();

        //Simulasyon ve yol kapanması
        String currentLocation = SARAY;
        int totalRoadsTraveled = 0;
        int completedTickets = 0;
        List<FaultTicket> postponedTickets = new ArrayList<>();
        boolean closuresApplied = false;

        System.out.println("=== Simulasyon Başladı (Başlangıç: " + currentLocation + ") ===");
        while (!customHeap.isEmpty()) {
            FaultTicket ticket = customHeap.removeMin();
            List<String> path = graph.shortestPath(currentLocation, ticket.getNeighborhood());

            if (path.isEmpty()) {
                System.out.println("Talep " + ticket + " -> ulaşılamıyor, ertelendi");
                postponedTickets.add(ticket);
            } else {
                int roadsUsed = path.size() - 1;
                totalRoadsTraveled += roadsUsed;
                currentLocation = ticket.getNeighborhood();
                completedTickets++;
                System.out.println(
                        "Talep " + ticket + " | Rota: " + path + " | Geçilen yol: " + roadsUsed
                );
            }

            if (!closuresApplied && completedTickets == 1) {
                graph.removeRoad(TURKLER, AVSALLAR);
                graph.removeRoad(CIKCILLI, KESTEL);
                closuresApplied = true;
                System.out.println("DUYURU: Yollar kapatıldı -> Türkler - Avsallar ve Cikcikli - Kestel");
                System.out.println(
                        "Kapanma sonrası Saray -> Mahmutlar en kısa yol: "
                                + graph.shortestPath(SARAY, MAHMUTLAR)
                );
            }
        }
        System.out.println();

        //Gün sonu özeti
        Map<Integer, Integer> priorityCounts = new TreeMap<>();
        for (FaultTicket ticket : tickets) {
            priorityCounts.merge(ticket.getPriority(), 1, Integer::sum);
        }

        System.out.println("=== Gün Sonu Özeti ===");
        System.out.println("Toplam geçilen yol sayısı: " + totalRoadsTraveled);
        System.out.println("Ertelenen talepler (" + postponedTickets.size() + "):");
        for (FaultTicket postponed : postponedTickets) {
            System.out.println("  - " + postponed);
        }
        System.out.println("Önceliklere göre talep sayısı: " + priorityCounts);
    }

    private static NeighborhoodGraph buildNeighborhoodGraph() {
        NeighborhoodGraph graph = new NeighborhoodGraph();

        graph.addNeighborhood(SARAY);
        graph.addNeighborhood(KADIPASA);
        graph.addNeighborhood(OBA);
        graph.addNeighborhood(CIKCILLI);
        graph.addNeighborhood(TOSMUR);
        graph.addNeighborhood(KESTEL);
        graph.addNeighborhood(MAHMUTLAR);
        graph.addNeighborhood(KONAKLI);
        graph.addNeighborhood(TURKLER);
        graph.addNeighborhood(AVSALLAR);

        graph.addRoad(SARAY, KADIPASA);
        graph.addRoad(SARAY, OBA);
        graph.addRoad(SARAY, CIKCILLI);
        graph.addRoad(KADIPASA, KONAKLI);
        graph.addRoad(KONAKLI, TURKLER);
        graph.addRoad(TURKLER, AVSALLAR);
        graph.addRoad(OBA, CIKCILLI);
        graph.addRoad(OBA, TOSMUR);
        graph.addRoad(TOSMUR, KESTEL);
        graph.addRoad(KESTEL, MAHMUTLAR);
        graph.addRoad(CIKCILLI, KESTEL);

        return graph;
    }
}