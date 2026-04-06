import java.util.*;

class Arista implements Comparable<Arista> {
    int nodo, destino, peso;

    public Arista(int n, int d, int p) {
        nodo = n;
        destino = d;
        peso = p;
    }

    public int compareTo(Arista otra) {
        return this.peso - otra.peso;
    }
}

class Grafo {
    int V; 
    List<Arista> aristas;

    public Grafo(int V) {
        this.V = V;
        aristas = new ArrayList<>();
    }

    public void agregarArista(int n, int d, int p) {
        aristas.add(new Arista(n, d, p));
    }


    int find(int[] origen, int i) {
        if (origen[i] != i)
            origen[i] = find(origen, origen[i]);
        return origen[i];
    }

    void union(int[] origen, int x, int y) {
        int raizX = find(origen, x);
        int raizY = find(origen, y);
        origen[raizX] = raizY;
    }

    public void kruskal() {
        Collections.sort(aristas);

        int[] origen = new int[V];
        for (int i = 0; i < V; i++)
            origen[i] = i;

        System.out.println("resultado con kruskal");

        for (Arista a : aristas) {
            int x = find(origen, a.nodo);
            int y = find(origen, a.destino);

            if (x != y) {
                System.out.println(a.nodo + " - " + a.destino + " : " + a.peso);
                union(origen, x, y);
            }
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Grafo g = new Grafo(7);

        g.agregarArista(6, 4, 6);
        g.agregarArista(3, 2, 1); 
        g.agregarArista(2, 6, 10);
        g.agregarArista(1, 5, 9);
        g.agregarArista(5, 1, 5);
        g.agregarArista(4, 2, 3);

        g.kruskal();
    }
}