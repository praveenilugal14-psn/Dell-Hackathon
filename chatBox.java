package digitalTwin;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class chatBox {

	private static final String API_URL = "https://api.groq.com/openai/v1/chat/completions";
	private static final String apiKey = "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";

	public static void chat(telemetry t) throws Exception{
		
		System.out.println("Welcome");
		Scanner sc = new Scanner(System.in);
        //String apiKey = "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";
        
		
        String str = "";
        
        do {
        	System.out.print("Ask: ");
        str = sc.nextLine();
        
        String prompt="You are a laptop digital twin assistant.%\n"+"CPU: " + t.getCpuUsage() + "%\n" +
				"RAM: " + t.getRamUsage() + "%\n" +
				"Temperature: " + t.getTemperature() + "°C\n" +
				"Battery: " + t.getBattery() + "%\n"+"Answer the user's question using telemetry only if relevant.%\n"+
				"if the question is general (hi,hello,good morning,thank u,etc), respond normally%\n"+"Question: "+str;
    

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
        }while(!str.contains("bye"));
	}
}
