package com.unoeste.heapanimation;

public class NoVariaveis {
    private int pai, F1, F2, maiorF, aux, TL;
    private NoVariaveis prox;

    public NoVariaveis(int pai, int f1, int f2, int maiorF, int aux, int TL, NoVariaveis prox) {
        this.pai = pai;
        F1 = f1;
        F2 = f2;
        this.maiorF = maiorF;
        this.aux = aux;
        this.TL = TL;
        this.prox = prox;
    }

    public NoVariaveis() {
        pai = -1;
        F1 = -1;
        F2 = -1;
        maiorF = -1;
        aux = -1;
        TL = -1;
        prox = null;
    }

    public int getPai() {
        return pai;
    }

    public void setPai(int pai) {
        this.pai = pai;
    }

    public int getF1() {
        return F1;
    }

    public void setF1(int f1) {
        F1 = f1;
    }

    public int getF2() {
        return F2;
    }

    public void setF2(int f2) {
        F2 = f2;
    }

    public int getMaiorF() {
        return maiorF;
    }

    public void setMaiorF(int maiorF) {
        this.maiorF = maiorF;
    }

    public int getAux() {
        return aux;
    }

    public void setAux(int aux) {
        this.aux = aux;
    }

    public int getTL() {
        return TL;
    }

    public void setTL(int TL) {
        this.TL = TL;
    }

    public NoVariaveis getProx() {
        return prox;
    }

    public void setProx(NoVariaveis prox) {
        this.prox = prox;
    }
}
