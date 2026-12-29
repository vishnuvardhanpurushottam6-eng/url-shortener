public class UrlMapping {
    String shortCode;
    String longUrl;

    void show() {
        System.out.println("http://localhost:8080/" + shortCode + " -> " + longUrl);
    }
}