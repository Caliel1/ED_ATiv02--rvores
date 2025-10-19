public class App {
    public static void main(String[] args) throws Exception {
       ArvoreBina bst = new ArvoreBina();

        bst.inserir(50);
        bst.inserir(30);
        bst.inserir(70);
        bst.inserir(20);
        bst.inserir(40);
        bst.inserir(60);
        bst.inserir(80);

        bst.emOrdem();

        System.out.println("Busca por 40: " + bst.buscar(40));
        System.out.println("Busca por 90: " + bst.buscar(90));
    }
}
