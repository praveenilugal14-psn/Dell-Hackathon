package digitalTwin;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayDeque;
import java.util.Scanner;

public class prediction {

	private static final String API_URL = "https://api.groq.com/openai/v1/chat/completions";
	private static final String apiKey = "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";

	public static void predict(ArrayDeque<telemetry> t) throws Exception{
		
		StringBuilder trend = new StringBuilder();
		
		for(telemetry record : t) {
			trend.append(record).append("\n");
		}
        
        String prompt="You are a laptop digital twin assistant.%\n"+"These are last 5 telemetry records: "+trend+ "%\n"+"Analyse the trend and Predict: %\n"+"1. Health status after 30 to 40 minutes.%\n"+
				"2. Possible issues.%\n"+"3. Risc Level(low,medium,high).%\n"+"4. Root cause of risc\n5. Recommendations.%\n"+"Keep answers concise, simple and short"+"keep answer short and structured.\n"
						+ "Format:\n Health Status:\nIssue:\nRisc:\nRoot Cause:\nRecommendation:".formatted(trend.toString());
    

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
