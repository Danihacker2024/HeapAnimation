package com.unoeste.heapanimation;

public class NoString {
    private String codigo;
    private boolean MudouVariavel;
    private NoString prox;

    public NoString(String codigo,boolean Mudou, NoString prox) {
        this.codigo = codigo;
        this.MudouVariavel = Mudou;
        this.prox = prox;
    }

    public String getCodigo() {
        return codigo;
    }

    public NoString getProx() {
        return prox;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setProx(NoString prox) {
        this.prox = prox;
    }

    public boolean isMudouVariavel() {
        return MudouVariavel;
    }

    public void setMudouVariavel(boolean mudouVariavel) {
        MudouVariavel = mudouVariavel;
    }
}
