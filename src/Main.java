public class Main {

    public static void main(String[] args) {

        Subscription sub = new Subscription("Premium", 199);

        User user = new User("Sophie", sub);

        Movie movie = new Movie("Interstellar", 169);

        user.watchMovie(movie);

        System.out.println(user);
        System.out.println(movie);
    }
}