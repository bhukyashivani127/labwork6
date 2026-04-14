// An old-style movie theater has a simple profit program. Each customer pays $5 per ticket. Every
// performance costs the theater $20, plus $.50 per attendee.Develop the program calculate TotalProfit that
// consumes the number of attendees (of a show) and calculates how much income the show earns.
import java.util.Scanner;

class MovieTheater {
    private int attendees;
    private final double TICKET_PRICE = 5.0;
    private final double FIXED_COST = 20.0;
    private final double COST_PER_ATTENDEE = 0.5;
    
    public MovieTheater(int attendees) {
        this.attendees = attendees;
    }
    public double calculateTotalProfit() {
        double income = attendees * TICKET_PRICE;
        double cost = FIXED_COST + (attendees * COST_PER_ATTENDEE);
        return income - cost;
    }
}

public class p2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of attendees: ");
        int attendees = sc.nextInt();

        MovieTheater show = new MovieTheater(attendees);

        double profit = show.calculateTotalProfit();

        System.out.println("Total Profit for the show is: $" + profit);

        sc.close();
    }
}