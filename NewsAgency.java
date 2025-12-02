import java.util.ArrayList;
import java.util.List;

public class NewsAgency implements NewsSubject {

    private List<SubsciberObserver> subscribers;
    private String news;

    public NewsAgency(List<SubsciberObserver> subscribers) {
        this.subscribers = new ArrayList<>(subscribers);

    }

    public void addSubscriber(SubsciberObserver observer) {
        this.subscribers.add(observer);
    }

    public void removeSubscriber(SubsciberObserver observer) {
        this.subscribers.remove(observer);
    }

    public void notifySubscribers() {
        for (SubsciberObserver observer : subscribers) {
            observer.update(news);
        }
    }

    public void setNews(String news) {
        this.news = news;
        notifySubscribers();
    }
}