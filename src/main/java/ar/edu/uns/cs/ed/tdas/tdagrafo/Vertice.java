package ar.edu.uns.cs.ed.tdas.tdagrafo;

import ar.edu.uns.cs.ed.tdas.Position;

public class Vertice<V> implements Vertex<V> {
    
    private V elem;
    private Position<Vertice<V>> posicionEnListaVertices;

    public Vertice(V rotulo) {
        elem = rotulo;
    }

    public V element() {
        return elem;
    }

    public void setRotulo(V rotulo) {
        elem = rotulo;
    }

    public void setPosicionEnListaVertices(Position<Vertice<V>> posicion) {
        posicionEnListaVertices = posicion;
    }

    public Position<Vertice<V>> getPositionEnListaVertices() {
        return posicionEnListaVertices;
    }
    
}
