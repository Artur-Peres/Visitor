public class InspecaoSeguranca implements VisitanteSetor{
    @Override
    public void visitarArmazem(Armazem armazem) {
        System.out.println("Inspeção de Segurança - Armazém");

        if (armazem.isOrganizado()) {
            System.out.println("Armazém seguro e organizado.");
        } else {
            System.out.println("Armazém desorganizado.");
        }
    }

    @Override
    public void visitarAdministrativo(Administrativo administrativo) {
        System.out.println("Inspeção de Segurança - Administrativo");

        if (administrativo.isDocumentosPendentes()){
            System.out.println("Existem documentos pendentes.");
        } else {
            System.out.println("Setor administrativo regular.");
        }
    }

    @Override
    public void visitarFrota(Frota frota) {
        System.out.println("Inspeção de Segurança - Frota");

        if (frota.isManutencaoEmDia()) {
            System.out.println("Veículos em boas condições.");
        } else {
            System.out.println("Veículos precisam de manutenção.");
        }
    }

    @Override
    public void visitarProducao(Producao producao) {
        System.out.println("Inspeção de Segurança - Produção");

        if (producao.getNivelRisco() > 7) {
            System.out.println("Setor com alto nível de risco.");
        } else {
            System.out.println("Nível de risco aceitável.");
        }
    }
}
