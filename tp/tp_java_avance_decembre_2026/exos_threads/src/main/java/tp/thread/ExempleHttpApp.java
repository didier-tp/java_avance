package tp.thread;

import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;

public class ExempleHttpApp {

    public static Dto.CatFact parseCatFactJsonStringAsRecord(String catFactAsJsonString){
        JsonMapper jsonMapper = JsonMapper.builder()
                .enable(SerializationFeature.INDENT_OUTPUT)
                .build();
        return jsonMapper.readValue(catFactAsJsonString,Dto.CatFact.class);
    }
    public static void main(String[] args)  throws Exception{
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest req =
                HttpRequest.newBuilder(URI.create("https://catfact.ninja/fact"))
                        .header("User-Agent","Java")
                        .GET()
                        .build();

        //en tp , ajouter au moins une etape intermédiaire (ex de json en java et/ou soit transformer .fact en majuscule , ).

        HttpResponse<String> response = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("response status="+ response.statusCode());
        System.out.println("response body="+response.body());
        //on part d'une liste avec ici un seul élément pour enchainer des traitements via .stream() ...
        Arrays.asList(response.body()).stream()
                .map(jsonBodyAsString -> parseCatFactJsonStringAsRecord(jsonBodyAsString) )
                .map(bodyAsCatFactRecord -> new Dto.CatFact(bodyAsCatFactRecord.fact().toUpperCase(),bodyAsCatFactRecord.length()) )
                .forEach(objCatFact -> { System.out.println("response java:" + objCatFact.toString());});

    }
}
