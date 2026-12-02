package ar.edu.uns.cs.ed.tdas.tdagrafo;

import ar.edu.uns.cs.ed.tdas.Position;

public class Arco<V,E> implements Edge<E> {
    
    private Vertice<V> v1;
    private Vertice<V> v2;
    private E elem;
    private Position<Arco<V,E>> posicionEnListaArcos;

    public Arco(Vertice<V> v, Vertice<V> v2, E rotulo) {
        this.v1 = v;
        this.v2 = v2;
        elem = rotulo;
    }

    public E element() {
        return elem;
    }

    public void setRotulo(E rotulo) {
        elem = rotulo;
    }

    public void setPosicionEnListaArcos(Position<Arco<V,E>> posicion) {
        posicionEnListaArcos = posicion;
    }

    public Vertice<V> getV1() {
        return v1;
    }

    public Vertice<V> getV2() {
        return v2;
    }

    public Position<Arco<V,E>> getPosicionEnListaArcos() {
        return posicionEnListaArcos;
    }
}
