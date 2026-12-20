import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;

public class FaultTicket implements Comparable<FaultTicket>{
    private static int nextTicketNumbero=1;

    private int ticketNo;
    private String neighborhood;
    private String description;
    private int priority;
    //ticket no otomatik verilecek ve priority 1 ile 3 arası olabilicek
    public FaultTicket( String neighborhood, String description, int priority) {
        if (priority < 1 || priority > 3 ) {
            throw new IllegalArgumentException("lütfen Geçerli Bir Öncelik seçin " +
                    "1.acil" +
                    "2.yüksek" +
                    "3.normal");
        }
        this.ticketNo = nextTicketNumbero++;
        this.neighborhood = neighborhood;
        this.description = description;
        this.priority = priority;
    }
    //getterlarımız
    public int getTicketNo() {
        return ticketNo;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }
    //prioritylere isim verelim
    private String priorityLabel(){
        return switch (priority){
            case 1 -> "[ACIL]";
            case 2 -> "[YUKSEK]";
            case 3 -> "[NORMAL]";
            default -> "olmaması gereken bir durum";

        };
    }

    //compareto ile önceliği daha küçük olan daha önce gelsin
    @Override
    public int compareTo(FaultTicket o) {
        //önce öncelik küçük olan öncelikler eşitse ticket nosu küçük olan
        if (this.priority != o.priority) {
            return Integer.compare(this.priority, o.priority);
        }
        return Integer.compare(this.ticketNo, o.ticketNo);
    }

    @Override
    public String toString() {
        return "#" + ticketNo + " " + priorityLabel() + " " + neighborhood + " - " + description;
    }

}