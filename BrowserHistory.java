
import java.util.LinkedList;

class BrowserHistory {

    static LinkedList<String> history = new LinkedList<>();

    static void visitWebsite(String url) {
        history.add(url);
        System.out.println("Visited: " + url);
    }

    static void displayHistory() {
        System.out.println("\nBrowsing History:");

        if (history.isEmpty()) {
            System.out.println("No browsing history");
        } else {
            for (String url : history) {
                System.out.println(url);
            }
        }
    }

    static void removeWebsite(String url) {
        if (history.remove(url)) {
            System.out.println(url + " removed from history");
        } else {
            System.out.println("URL not found");
        }
    }

    static void recentWebsite() {
        if (history.isEmpty()) {
            System.out.println("No recently visited website");
        } else {
            System.out.println("Recently Visited: " + history.getLast());
        }
    }

    static void clearHistory() {
        history.clear();
        System.out.println("Complete browsing history cleared");
    }

    public static void main(String[] args) {

        visitWebsite("www.google.com");
        visitWebsite("www.youtube.com");
        visitWebsite("www.github.com");
        visitWebsite("www.wikipedia.org");

        displayHistory();

        recentWebsite();

        removeWebsite("www.youtube.com");

        displayHistory();

        clearHistory();

        displayHistory();
    }
}
