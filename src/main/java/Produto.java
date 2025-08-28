public abstract class Produto {
    //ATRIBUTOS
    private String nome;
    private double preco;
    private String tamanho;
    private int quantidadeEstoque;
    
    //CONSTRUTOR
    public Produto(String nome, double preco, String tamanho, int quantidadeEstoque){
        this.nome = nome;
        this.preco= preco;
        this.tamanho = tamanho;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
    
    //DIMINUIR ESTOQUE
    public boolean diminuirEstoque(int quantidade){
        if(quantidade>0 && quantidade<=this.quantidadeEstoque){
            int novoEstoque = this.quantidadeEstoque - quantidade;
            this.setQuantidadeEstoque(novoEstoque);
            return true;
        }else{
            System.out.println("ERRO: quantidade deve ser maior que zero");
            return false;
        }
    }
    //REPOR ESTOQUE
    public void reporEstoque(int quantidade){
        if(quantidade>0){
            int novoEstoque = this.quantidadeEstoque + quantidade;
            this.setQuantidadeEstoque(novoEstoque);
        }else{
            System.out.println("ERRO: quantidade deve ser maior que zero");
        }
    }
    //EXIBIR DETALHES
    public String exibirDetalhes() {
        return "Produto: " + nome + ", Preco: r$" + String.format("%.2f", preco) + ", Tamanho: " + tamanho + ", Estoque: " + quantidadeEstoque;
}
}