package com.unoeste.heapanimation;

public class FilaPOS {
    private NoPOS inicio;
    private NoPOS fim;

    public FilaPOS(NoPOS inicio, NoPOS fim) {
        this.inicio = inicio;
        this.fim = fim;
    }

    public NoPOS getInicio() {
        return inicio;
    }

    public NoPOS getFim() {
        return fim;
    }

    public void addFim(int infoX, int infoY){
        NoPOS novo = new NoPOS(null , infoX, infoY, null);
        if (inicio == null) {
            inicio = fim = novo;
        }else{
            fim.setProx(novo);
            novo.setAnt(fim);
            fim = novo;
        }
    }

    public NoPOS retiraInicio(){
        NoPOS aux = inicio;
        if (inicio == fim){
            inicio = null;
            fim = null;
        }else if(inicio!=null){
            inicio = inicio.getProx();
            inicio.setAnt(null);
        }
        return aux;
    }
}
