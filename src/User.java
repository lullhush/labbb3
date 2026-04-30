public class User {

    private String name;
    private Subscription subscription;

    public User() {
    }

    public User(String name, Subscription subscription) {
        this.name = name;
        this.subscription = subscription;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Subscription getSubscription() {
        return subscription;
    }

    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }

    public void watchMovie(Movie movie) {
        System.out.println(name + " дивиться " + movie.getTitle());
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', subscription=" + subscription + "}";
    }
}