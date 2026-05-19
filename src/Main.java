import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        VisitanteSetor inspecaoSeguranca= new InspecaoSeguranca();
        VisitanteSetor avaliacaoLimpeza= new AvaliacaoLimpeza();

        List<Setor> setores = new ArrayList<>();

        setores.add(new Armazem(200, false));
        setores.add(new Administrativo(20, false));
        setores.add(new Frota(16, true));
        setores.add(new Producao(14, 9));

        System.out.println("-----------Inspeção de segurança: ");

        for (Setor s: setores){
            s.aceitar(inspecaoSeguranca);
            System.out.println();
        }
        System.out.println("-----------Avaliação de limpeza: ");

        for (Setor s: setores){
            s.aceitar(avaliacaoLimpeza);
            System.out.println();
        }
    }
}
