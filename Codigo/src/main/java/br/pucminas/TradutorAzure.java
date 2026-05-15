package br.pucminas;

import okhttp3.*;
import com.google.gson.*;
import java.io.IOException;

public class TradutorAzure {
    private static final String KEY = "8pCpfzgA7wrkbQob5nQw7Wo7qm3DIzISIVjIXYd4tK50yBcyqVJgJQQJ99CEACBsN54XJ3w3AAAbACOGYr9r"; 
    
    private static final String ENDPOINT = "https://canadacentral.api.cognitive.microsofttranslator.com";
    
    private static final String REGION = "canadacentral";

    public static void main(String[] args) throws IOException {
        OkHttpClient client = new OkHttpClient();

        String textToTranslate = "Estou realizando a atividade de Computação em Nuvem da PUC Minas utilizando Azure.";
        
        String jsonBody = "[{\"Text\": \"" + textToTranslate + "\"}]";
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));

        Request request = new Request.Builder()
                .url("https://api.cognitive.microsofttranslator.com/translate?api-version=3.0&from=pt&to=en")
                .post(body)
                .addHeader("Ocp-Apim-Subscription-Key", KEY)
                .addHeader("Ocp-Apim-Subscription-Region", REGION)
                .addHeader("Content-Type", "application/json")
                .build();

        try (Response response = client.newCall(request).execute()) {
            String result = response.body().string();
            
            if (response.isSuccessful()) {
                JsonArray jsonArray = JsonParser.parseString(result).getAsJsonArray();
                String traducao = jsonArray.get(0).getAsJsonObject()
                                          .get("translations").getAsJsonArray()
                                          .get(0).getAsJsonObject()
                                          .get("text").getAsString();

                System.out.println("========== SUCESSO ==========");
                System.out.println("Texto Original: " + textToTranslate);
                System.out.println("Tradução: " + traducao);
                System.out.println("=============================");
            } else {
                System.out.println("Falha na Autorização: " + response.code());
                System.out.println("Detalhes: " + result);
                System.out.println("\nDICA: Se o erro for 401, a Chave 1 no código não é a mesma do Portal.");
            }
        }
    }
}