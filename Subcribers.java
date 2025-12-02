public class Subcribers implements SubsciberObserver {
    private String name;

    public Subcribers(String name) {
        this.name = name;
    }

    @Override
    public void update(String news) {
        System.out.println(name + " received news: " + news);
    }
}
