public class Item {
    private int codigo;
    private String nome;
    private double preco;

    public Item(String nome, double preco, int codigo){
        this.nome = nome;
        this.preco = preco;
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public Item setNome(String nome) {
        this.nome = nome;
        return this;
    }

    public double getPreco() {
        return preco;
    }

    public Item setPreco(double preco) {
        this.preco = preco;
        return this;
    }

    public int getCodigo() {
        return codigo;
    }

    public Item setCodigo(int codigo) {
        this.codigo = codigo;
        return this;
    }

    public void apresentar(){
        System.out.printf("Nome do item: %s, Preço do item: R$ %f, Código do item: %d", nome, preco, codigo);
    }
}
