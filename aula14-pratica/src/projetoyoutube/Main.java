package projetoyoutube;

public class Main {
    public static void main(String[] args) {
        Video v[] = new Video[3];


        v[0] = new Video("Aula 1 de POO");
        v[1] = new Video("Aula 12 de PHP");
        v[2] = new Video("Aula 10 de HTML5");

        Gafanhoto[] g = new Gafanhoto[2];

        g[0] = new Gafanhoto("Guilherme", 29, "M", "gui_reinheimer");
        g[1] = new Gafanhoto("Diana", 28, "F", "Diana_reinheimer");

        Vizualizacao[] vis = new Vizualizacao[3];
        vis[0] = new Vizualizacao(g[0], v[2]);
        vis[0].avaliar();
        System.out.println(vis[0].toString());

        vis[1] = new Vizualizacao(g[0], v[0]);
        vis[1].avaliar(87.0f);
        System.out.println(vis[1].toString());

        //System.out.println(v[0].toString());
        // System.out.println(g[0].toString());
    }
}
