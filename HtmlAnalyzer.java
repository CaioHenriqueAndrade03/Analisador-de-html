import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.util.Stack;
import java.net.URL;
import java.net.HttpURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class HtmlAnalyzer {
    static class TextoComProfundidade {
        String texto;
        int profundidade;

        TextoComProfundidade(String texto, int profundidade) {
            this.texto = texto;
            this.profundidade = profundidade;
        }
    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Erro de conexao");
            return;
        } else {
            String html = baixarHtml(args[0]);

            if(html == null){
                System.out.println("Erro de conexao");
                return;
            }

            String resultado = processarHtml(html);
            System.out.println(resultado);
        }
    }

    private static String baixarHtml(String urlString) {
        String linha;

        try {
            URL url = new URL(urlString);
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            BufferedReader leitor = new BufferedReader(
                    new InputStreamReader(conexao.getInputStream())
            );

            StringBuilder html = new StringBuilder();

            while ((linha = leitor.readLine()) != null) {
                html.append(linha);
                html.append("\n");
            }
            leitor.close();

            return html.toString();

        } catch (IOException e) {
            return null;
        }
    }

    private static String processarHtml(String html) {
        int profundidadeAtual = 0;
        List<TextoComProfundidade> todosTextos = new ArrayList<>();
        Stack<String> pilhaTags = new Stack<>();

        String[] linhas = html.split("\n");

        for (String linha : linhas) {
            String removeEspacos = linha.trim();
            if (removeEspacos.isEmpty()) {
                continue;

            } else if (removeEspacos.startsWith("</")) {
                if (pilhaTags.isEmpty()) {
                    return "HTML mal formatado";
                }

                profundidadeAtual -= 1;
                String nomeDaTag = extrairNomeTag(removeEspacos);

                String tagAberta = pilhaTags.pop();
                if (!tagAberta.equals(nomeDaTag)) {
                    return "HTML mal formatado";
                }


            } else if (removeEspacos.startsWith("<")) {
                profundidadeAtual += 1;
                String nomeDaTag = extrairNomeTag(removeEspacos);
                pilhaTags.push(nomeDaTag);

            } else {
                todosTextos.add(new TextoComProfundidade(removeEspacos, profundidadeAtual));
            }
        }
        if(!pilhaTags.isEmpty()){
            return "HTML mal formatado";
        }

        int profundidadeMaxima = 0;
        String textoMaisProfundo = "";

        for (TextoComProfundidade item : todosTextos) {
            if (item.profundidade > profundidadeMaxima) {
                profundidadeMaxima = item.profundidade;
                textoMaisProfundo = item.texto;
            }
        }
        return textoMaisProfundo;

    }

    private static String extrairNomeTag(String linha) {
        return linha.replaceAll("[<>/]","").trim();
    }
}
