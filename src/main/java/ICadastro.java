public interface ICadastro {
    //CADASTRAR CLIENTES
    void cadastrarCliente(String nome, String cpf, String rua,String numero, String bairro, String cidade, String estado, String cep);
    
    //CADASTRAR FUNCIONARIO
    void cadastrarFuncionario(String nome, String cpf, String rua,String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario);
    //CADASTRAR CAMISETA
    void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque);
    
    //CADASTRAR CALÇA
    void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque);
}
