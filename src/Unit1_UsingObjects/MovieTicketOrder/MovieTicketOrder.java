package Unit1_UsingObjects.MovieTicketOrder;

/**
 * @author marilounanderson on 04/11/2026
 */
public class MovieTicketOrder {
    private String movieTitle;
    private double ticketPrice;
    private int quantity;

    private static int totalTickets = 0;
    private static double discount = 0.0;

    public MovieTicketOrder(String t, double p, int q){
        movieTitle = t;
        ticketPrice = p;
        quantity = q;

        totalTickets += quantity;
    }

    public double getOrderPrice(){
        double amount = quantity * ticketPrice;
        return amount * (1 - discount);
    }

    public static void setDiscount(double d){
        discount = d;
    }

    public static int getTotalTickets(){
        return totalTickets;
    }

    public String getTicketID(){
        String firstTwo = movieTitle.substring(0, 2);
        String lastTwo = movieTitle.substring(movieTitle.length() - 2);
        String id = firstTwo + lastTwo + quantity;
        return id.toUpperCase();
    }

    public String generateTicketCode(){
        int num = (int)(Math.random() * 999 - 100 + 1) + 100;
        return getTicketID() + num;
    }







}
