package digitalTwin;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class issueDiagnose {
	private static final String API_URL = "https://api.groq.com/openai/v1/chat/completions";
	private static final String apiKey = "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";

	public static void issue(telemetry t) throws Exception{

        //String apiKey = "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";
        
        String prompt="Analyze this telemetry.\n" +
				"CPU: " + t.getCpuUsage() + "%\n" +
				"RAM: " + t.getRamUsage() + "%\n" +
				"Temperature: " + t.getTemperature() + "°C\n" +
				"Battery: " + t.getBattery() + "%\n"+"if any issue found provide following things\n"+"1. issues found\n"+"2. Root cause\n"+"3.Recommendations\n"
						+ "else just say 'no issue found' no further explanation needed";
    

        String json = """
        {
          "model": "llama-3.3-70b-versatile",
          "messages": [
            {
              "role": "user",
              "content": "%s"
        	}		
          ]
        }
        """.formatted(prompt.replace("\\", "\\\\")
        		.replace("\"", "\\\"")
        		.replace("\n", "\\n"));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.groq.com/openai/v1/chat/completions"))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpClient client = HttpClient.newHttpClient();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        String result = response.body();
        
        

        int start = result.indexOf("\"content\":\"") + 11;
        int end = result.indexOf("\"}", start);

        String content = result.substring(start, end);

        content = content.replace("\\n", "\n");

        System.out.println(content);

	}

}

