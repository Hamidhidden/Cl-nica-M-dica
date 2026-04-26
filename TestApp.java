import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.CookieManager;
import java.net.CookieHandler;

public class TestApp {
    public static void main(String[] args) throws Exception {
        CookieManager cookieManager = new CookieManager();
        CookieHandler.setDefault(cookieManager);
        
        HttpClient client = HttpClient.newBuilder()
                .cookieHandler(cookieManager)
                .build();
                
        // 1. Get CSRF token from /login (if needed) or just POST login
        System.out.println("Fetching login...");
        HttpRequest loginReq = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8082/login"))
                .GET()
                .build();
        HttpResponse<String> loginRes = client.send(loginReq, HttpResponse.BodyHandlers.ofString());
        
        String csrfToken = "";
        for (String line : loginRes.body().split("\n")) {
            if (line.contains("_csrf")) {
                int start = line.indexOf("value=\"") + 7;
                int end = line.indexOf("\"", start);
                csrfToken = line.substring(start, end);
                break;
            }
        }
        
        // 2. Perform Login
        System.out.println("Logging in...");
        String formData = "username=admin&password=admin123";
        if (!csrfToken.isEmpty()) {
            formData += "&_csrf=" + csrfToken;
        }
        
        HttpRequest postLogin = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8082/login"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(formData))
                .build();
        HttpResponse<String> postRes = client.send(postLogin, HttpResponse.BodyHandlers.ofString());
        
        // 3. Fetch Dashboard in ES
        System.out.println("Fetching dashboard in English...");
        HttpRequest dashReq = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8082/dashboard?lang=en"))
                .GET()
                .build();
        HttpResponse<String> dashRes = client.send(dashReq, HttpResponse.BodyHandlers.ofString());
        
        System.out.println("--- HTML CONTENT ---");
        String html = dashRes.body();
        if (html.contains("??nav.")) {
            System.out.println("ERROR: Found missing translation tags!");
        } else if (html.contains("Patients")) {
            System.out.println("SUCCESS: Found 'Patients'");
        } else if (html.contains("Pacientes")) {
            System.out.println("FAILURE: Found 'Pacientes' instead of 'Patients'. Language switch failed!");
        } else {
            System.out.println("UNKNOWN: Could not find navbar elements. Length: " + html.length());
        }
    }
}
