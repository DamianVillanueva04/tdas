package ar.edu.uns.cs.ed.tdas.tdagrafo;

import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidEdgeException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidVertexException;
import ar.edu.uns.cs.ed.tdas.tdalista.ListaDoble;
import ar.edu.uns.cs.ed.tdas.tdalista.PositionList;


//implementado con lista de arcos   
public class MiGrafo<V,E> implements Graph<V,E> {

    protected PositionList<Arco<V,E>> listaArcos;
    protected PositionList<Vertice<V>> listaVertices;

    public MiGrafo() {
        listaArcos = new ListaDoble<Arco<V,E>>();
        listaVertices = new ListaDoble<Vertice<V>>();
    }
    
    public Iterable<Vertex<V>> vertices() {
        PositionList<Vertex<V>> lista = new ListaDoble<Vertex<V>>();
        for (Vertex<V> v: listaVertices)
            lista.addLast(v);
        return lista;
    }

    public Iterable<Edge<E>> edges() {
        PositionList<Edge<E>> lista = new ListaDoble<Edge<E>>();
        for (Edge<E> e: listaArcos)
            lista.addLast(e);
        return lista;
    }

    public Iterable<Edge<E>> incidentEdges(Vertex<V> v) {
        Vertice<V> vv = checkVertex(v);
        PositionList<Edge<E>> lista = new ListaDoble<Edge<E>>();
        for (Arco<V,E> e: listaArcos) {
            if ((e.getV1() == vv) || (e.getV2() == vv))
                lista.addLast(e);
                                        }
        return lista;
    }

    private Vertice<V> checkVertex(Vertex<V> v) {
        try {
            if (v == null) throw new InvalidVertexException("el vertice es nulo");
            Vertice<V> vv = (Vertice<V>) v;
            if (vv.getPositionEnListaVertices() == null) 
                throw new InvalidVertexException("el vertice fue eliminado");
            return vv;
        } catch (ClassCastException c) { throw new InvalidVertexException("El vertice no es de este tipo de grafo");
        }
    }

    private Arco<V,E> checkEdge(Edge<E> e) {
        try {
            if (e == null) throw new InvalidEdgeException("el arco es nulo");
            Arco<V,E> arco = (Arco<V,E>) e;
            if (arco.getPosicionEnListaArcos() == null) 
                throw new InvalidEdgeException("el arco fue eliminado");
            return arco;
        } catch (ClassCastException c) { throw new InvalidEdgeException("El arco no es de este tipo de grafo"); }
    }

    public Vertex<V> opposite(Vertex<V> v, Edge<E> e) {
        Vertice<V> vv = checkVertex(v);
        Arco<V,E> a = checkEdge(e);
        Vertice<V> opuesto = null;
        if (a.getV1() == vv)
            opuesto = a.getV2();
        if (a.getV2() == vv) 
            opuesto = a.getV1();
        if (opuesto == null)
            throw new InvalidEdgeException("el arco no es incidente a estos vertices");
        return opuesto;
}

    public Vertex<V>[] endVertices(Edge<E> e) {
        Arco<V,E> arco = checkEdge(e);
        Vertex<V>[] extremos = (Vertex<V>[]) new Vertex[2];
        extremos[0] = arco.getV1();
        extremos[1] = arco.getV2();
        return extremos;
    }

    public boolean areAdjacent(Vertex<V> v, Vertex<V> w) {
        Vertice<V> vv = checkVertex(v);
        Vertice<V> ww = checkVertex(w);
        boolean rta = false;
        for (Arco<V,E> arco: listaArcos) {
            if (((arco.getV1() == vv) && (arco.getV2() == ww)) ||
            ((arco.getV1() == ww) && (arco.getV2() == vv)))           {
                rta = true;
                return rta;                                         }
        }
        return rta;
    }

    public V replace(Vertex<V> v, V x) {
        Vertice<V> vv = checkVertex(v);
        V toRet = vv.element();
        vv.setRotulo(x);
        return toRet;
    }

    public E replace(Edge<E> e, E x) {
        Arco<V,E> arco = checkEdge(e);
        E toRet = arco.element();
        arco.setRotulo(x);
        return toRet;
    }

    public Vertex<V> insertVertex(V x) {
        Vertice<V> nuevo = new Vertice<V>(x);
        listaVertices.addLast(nuevo);
        nuevo.setPosicionEnListaVertices(listaVertices.last());
        return nuevo;
    }

    public Edge<E> insertEdge(Vertex<V> v, Vertex<V> w, E e) {
        Vertice<V> v1 = checkVertex(v);
        Vertice<V> w1 = checkVertex(w);
        Arco<V,E> nuevo = new Arco<V,E>(v1,w1,e);
        listaArcos.addLast(nuevo);
        nuevo.setPosicionEnListaArcos(listaArcos.last());
        return nuevo;
    }

    public V removeVertex(Vertex<V> v) {
        Vertice<V> vv = checkVertex(v);
        Position<Vertice<V>> pos = vv.getPositionEnListaVertices();
        for (Edge<E> e: this.incidentEdges(vv)) {
            removeEdge(e); }
        listaVertices.remove(pos);
        V toRet = vv.element();
        vv.setPosicionEnListaVertices(null);
        return toRet;
    }

    public E removeEdge(Edge<E> e) {
        Arco<V,E> arco = checkEdge(e);
        E toRet = arco.element();
        Position<Arco<V,E>> pos = arco.getPosicionEnListaArcos();
        listaArcos.remove(pos);
        arco.setPosicionEnListaArcos(null);
        return toRet;
    }
}