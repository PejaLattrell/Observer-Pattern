public interface NewsSubject {

    public void addSubscriber(SubsciberObserver observer);
    public void removeSubscriber(SubsciberObserver observer);
    public void notifySubscribers();

}
