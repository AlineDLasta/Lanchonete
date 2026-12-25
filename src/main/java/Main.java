public class Main {
    public static void main(String[] args) {

        Item item1 = new Item("Peixe", 35.99, 1);
        Item item2 = new Item("Chocolate", 15.99, 2);
        Item item3 = new Item("Banana", 10.00, 3);

        Carrinho c = new Carrinho();

        c.adicionarItem(item1);
        c.adicionarItem(item2);
        c.adicionarItem(item3);

        c.calcularPreco(); 
    }
}