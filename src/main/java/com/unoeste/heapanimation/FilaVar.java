package com.unoeste.heapanimation;

public class FilaVar {
    NoVariaveis inicio, fim;

    public FilaVar(NoVariaveis inicio, NoVariaveis fim) {
        this.inicio = inicio;
        this.fim = fim;
    }

    public FilaVar() {
        inicio = null;
        fim = null;
    }

    public void addFim(int pai, int F1, int F2, int maiorF, int aux, int TL) {
        NoVariaveis novo = new NoVariaveis(pai, F1, F2, maiorF, aux, TL, null);
        if (inicio == null) {
            inicio = fim = novo;
        }else{
            fim.setProx(novo);
            fim = novo;
        }
    }

    public NoVariaveis retiraInicio(){
        NoVariaveis aux = inicio;
        if (inicio == fim){
            inicio = null;
            fim = null;
        }else if(inicio!=null)
            inicio = inicio.getProx();
        return aux;
    }
}
