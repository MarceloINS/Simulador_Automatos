public class Automato {
    private String[] estados;
    private String[] alfabeto;
    private String[] stack_simbolos;
    private String[] funcao_transicao;
    private String estado_inicial;
    private String stack_inicial;
    private String[] estados_finais;

    public Automato(String[] estados, String[] alfabeto, String[] stack_simbolos, String[] funcao_transicao, String estado_inicial, String stack_inicial, String[] estados_finais) {
        this.estados = estados;
        this.alfabeto = alfabeto;
        this.stack_simbolos = stack_simbolos;
        this.funcao_transicao = funcao_transicao;
        this.estado_inicial = estado_inicial;
        this.stack_inicial = stack_inicial;
        this.estados_finais = estados_finais;
    }

    public String[] getEstados() {
        return estados;
    }

    public void setEstados(String[] estados) {
        this.estados = estados;
    }

    public String[] getAlfabeto() {
        return alfabeto;
    }

    public void setAlfabeto(String[] alfabeto) {
        this.alfabeto = alfabeto;
    }

    public String[] getStack_simbolos() {
        return stack_simbolos;
    }

    public void setStack_simbolos(String[] stack_simbolos) {
        this.stack_simbolos = stack_simbolos;
    }

    public String[] getFuncao_transicao() {
        return funcao_transicao;
    }

    public void setFuncao_transicao(String[] funcao_transicao) {
        this.funcao_transicao = funcao_transicao;
    }

    public String getEstado_inicial() {
        return estado_inicial;
    }

    public void setEstado_inicial(String estado_inicial) {
        this.estado_inicial = estado_inicial;
    }

    public String getStack_inicial() {
        return stack_inicial;
    }

    public void setStack_inicial(String stack_inicial) {
        this.stack_inicial = stack_inicial;
    }

    public String[] getEstados_finais() {
        return estados_finais;
    }

    public void setEstados_finais(String[] estados_finais) {
        this.estados_finais = estados_finais;
    }
}
