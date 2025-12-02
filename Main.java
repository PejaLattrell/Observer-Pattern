import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create subscribers
        Subcribers subscriber1 = new Subcribers("Peja");
        Subcribers subscriber2 = new Subcribers("Lattrell");
        Subcribers subscriber3 = new Subcribers("Peja Lattrell");

        // Create a list of subscribers
        List<SubsciberObserver> subscriberList = new ArrayList<>();
        subscriberList.add(subscriber1);
        subscriberList.add(subscriber2);

        // Create news agency with initial subscribers
        NewsAgency newsAgency = new NewsAgency(subscriberList);

        // Add another subscriber
        newsAgency.addSubscriber(subscriber3);

        // Publish news - all subscribers will be notified
        System.out.println("Publishing first news:");
        newsAgency.setNews("Breaking: Observer Pattern implemented successfully!");

        System.out.println("\nRemoving Bob from subscribers...");
        newsAgency.removeSubscriber(subscriber2);

        // Publish another news
        System.out.println("\nPublishing second news:");
        newsAgency.setNews("Update: Bob is no longer subscribed!");
    }
}
