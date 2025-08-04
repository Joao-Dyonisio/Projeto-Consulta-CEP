package Generator;

import Entities.ConsultaAPI;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class GeradorArquivoJSON {

    public void geradorJson(ConsultaAPI consultaAPI) throws IOException {

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        FileWriter fileWriter = new FileWriter(consultaAPI.cep() + ".json");
        fileWriter.write(gson.toJson(consultaAPI));
        fileWriter.close();
    }
}
