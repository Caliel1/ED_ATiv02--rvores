public class App {
    public static void main(String[] args) {
        ArvoreAVL avl = new ArvoreAVL();

        avl.inserir(10);
        avl.inserir(20);
        avl.inserir(30);
        System.out.println("Após 10, 20, 30:");
        avl.emOrdem();

        avl.inserir(40);
        avl.inserir(50);

        System.out.println("Após 40, 50:");
        avl.emOrdem(); 
        
        avl.inserir(25);
        
        System.out.println("Após 25:");
        avl.emOrdem(); 
    }
}
