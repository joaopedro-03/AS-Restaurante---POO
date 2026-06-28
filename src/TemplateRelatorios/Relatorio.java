package TemplateRelatorios;

public abstract class Relatorio {
    public void gerarRelatorio() {
        cabecalho();
        corpo();
        rodape();
    }

    public void cabecalho() {
        System.out.println("----- RELATORIO SISTEMA -----");
    }

    public abstract void corpo();

    public void rodape() {
        System.out.println("----- FIM DO RELATÓRIO -----");
    }

}
