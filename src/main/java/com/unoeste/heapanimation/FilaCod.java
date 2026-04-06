package com.unoeste.heapanimation;

public class FilaCod {
    private NoString inicio;
    private NoString fim;

    public FilaCod(NoString inicio, NoString fim) {
        this.inicio = inicio;
        this.fim = fim;
    }

    public FilaCod() {
        this.inicio = null;
        this.fim = null;
    }

    public NoString getFim() {
        return fim;
    }

    public NoString getInicio() {
        return inicio;
    }

    public void addFim(String cod, boolean MudouVar){
        NoString novo = new NoString(cod,MudouVar, null);
        if (inicio == null) {
            inicio = fim = novo;
        }else{
            fim.setProx(novo);
            fim = novo;
        }
    }

    public NoString retiraInicio(){
        NoString aux = inicio;
        if (inicio == fim){
            inicio = null;
            fim = null;
        }else if(inicio!=null)
            inicio = inicio.getProx();
        return aux;
    }
}
