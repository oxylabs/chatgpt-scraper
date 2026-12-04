package org.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Requires Java 11 or later. Uses only the standard library; for real projects,
// parse the response with a JSON library such as Jackson or org.json.
public class Main {
    private static final String API = "https://webapi.oxylabs.io";
    private static final String API_KEY = System.getenv("OXYLABS_WEB_API_KEY");

    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        String payload = """
                {
                  "query": "best supplements for better sleep",
                  "search": true,
                  "location": "US",
                  "output": ["json"]
                }
                """;

        // Submit the job.
        HttpRequest submit = HttpRequest.newBuilder(URI.create(API + "/v1/async/scrape/chatgpt"))
                .header("Authorization", "Bearer " + API_KEY)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(payload))
                .build();
        String job = client.send(submit, HttpResponse.BodyHandlers.ofString()).body();
        String jobId = find(job, "\"request_id\"\\s*:\\s*\"(\\d+)\"");

        // Poll until the job is no longer pending.
        HttpRequest poll = HttpRequest.newBuilder(URI.create(API + "/v1/async/scrape/" + jobId))
                .header("Authorization", "Bearer " + API_KEY)
                .GET()
                .build();
        String result;
        do {
            Thread.sleep(10_000);
            result = client.send(poll, HttpResponse.BodyHandlers.ofString()).body();
        } while ("pending".equals(find(result, "\"state\"\\s*:\\s*\"(\\w+)\"")));

        // Print the full JSON response.
        System.out.println(result);
    }

    private static String find(String text, String regex) {
        Matcher matcher = Pattern.compile(regex).matcher(text);
        return matcher.find() ? matcher.group(1) : null;
    }
}
