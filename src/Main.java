import Entities.ConsultaAPI;
import Entities.EnderecoAPI;
import Generator.GeradorArquivoJSON;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EnderecoAPI enderecoAPI = new EnderecoAPI();

        System.out.println("Digite o CEP para consulta: ");
        var cep = sc.nextLine();

        try {
            ConsultaAPI consultaAPI = enderecoAPI.buscaEndereco(cep);
            System.out.println(consultaAPI);
            GeradorArquivoJSON geradorArquivoJSON = new GeradorArquivoJSON();
            geradorArquivoJSON.geradorJson(consultaAPI);

        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("FIM DO PROGRAMA");
        }
        sc.close();
    }
}
