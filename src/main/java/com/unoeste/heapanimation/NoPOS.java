package com.unoeste.heapanimation;

public class NoPOS {
    private int posX, posY;
    private NoPOS prox, ant;

    public NoPOS(NoPOS ant, int posX, int posY, NoPOS prox) {
        this.ant = ant;
        this.posX = posX;
        this.posY = posY;
        this.prox = prox;
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public NoPOS getAnt() {
        return ant;
    }

    public NoPOS getProx() {
        return prox;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public void setProx(NoPOS prox) {
        this.prox = prox;
    }

    public void setAnt(NoPOS ant) {
        this.ant = ant;
    }
}
