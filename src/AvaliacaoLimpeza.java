    public class AvaliacaoLimpeza implements VisitanteSetor{
    @Override
    public void visitarArmazem(Armazem armazem) {
        System.out.println("Avaliação de Limpeza - Armazém");

        if (armazem.isOrganizado()) {
            System.out.println("Armazém limpo.");
        } else {
            System.out.println("Armazém precisa de limpeza.");
        }
    }

    @Override
    public void visitarAdministrativo(Administrativo administrativo) {
        System.out.println("Avaliação de Limpeza - Admiinistrativo");

        System.out.println("Mesas e documentos avaliados.");
    }

    @Override
    public void visitarFrota(Frota frota) {
        System.out.println("Avaliação de Limpeza - Frota");

        System.out.println("Veículos avaliados para limpeza.");
    }

    @Override
    public void visitarProducao(Producao producao) {
        System.out.println("Avaliação de Limpeza - Produção");

        if (producao.getQuantidadeMaquinas()>10){
            System.out.println("Setor exige limpeza frequente.");
        } else {
            System.out.println("Limpeza dentro do padrão.");
        }
    }
}
