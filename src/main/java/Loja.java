
import java.util.ArrayList;

public class Loja implements ICadastro {
//ATRIBUTOS    

    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Venda> vendas;
    private Estoque estoque;

//CONSTRUTOR
    public Loja() {
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.estoque = new Estoque();
    }

    @Override
    public void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep) {

        //CRIAR OBJETO ENDEREÇO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
        //CRIAR OBJETO CLIENTE
        Cliente cliente = new Cliente(nome, cpf, endereco);
        //ADICIONAR CLIENTES NA LISTA DE CLIENTES
        clientes.add(cliente);
        //MENSAGEM
        System.out.println("Cliente" + nome + " cadastrado com secesso.");
    }

    @Override
    public void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {

        //INSTANCIAR ENDERECO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);

        //INSTANCIAR FUNCIONARIO
        Funcionario funcionario = new Funcionario(nome, cpf, endereco, cargo, salario);

        //INSTANCIAR ADICIONAR FUNCIONARIOS
        funcionarios.add(funcionario);

        //MENSAGEM
        System.out.println("Funcionario" + nome + " cadastrado com secesso.");
    }

    @Override
    public void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidade) {
        //INSTANCIAR CAMISETA
        Camiseta camiseta = new Camiseta(nome, preco, tamanho, quantidade);
        //METODO DE CHAMAR CAMISETA QUE FICA DENTRO DE ESTOQUE
        estoque.adicionarCamiseta(camiseta);
    }

    @Override
    public void cadastrarCalca(String nome, double preco, String tamanho, int quantidade) {
        //INSTANCIAR CALCA
        Calca calca = new Calca(nome, preco, tamanho, quantidade);
        //METODO DE CHAMAR CALCA QUE FICA DENTRO DE ESTOQUE
        estoque.adicionarCalca(calca);
    }

    //METODO REALIZAR VENDA
    public void realizarVenda(Venda v) {
        v.finalizarVenda();

        //VERIFICAR QUE A VENDA E VALIDA
        this.vendas.add(v);
        //CONECTAMOS A VENDA AO CLIENTE
        Cliente clienteDaVenda = v.getCliente();
        if (clienteDaVenda != null) {
            clienteDaVenda.adicionarCompra(v);

            System.out.println("Venda registrada com sucesso o histico da loja e do cliente");
            System.out.println(v.exibirDetalhes());
        }
    }

    //METODO PARA LISTAR CLIENTES
    public void listarClientes() {
        System.out.println("---Lista de Clientes---");
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (Cliente c : clientes) {
                System.out.println(c.exibirDetalhes());
            }
        }
    }

    //LISTAR FUNCIONARIOS
    public void listarFuncionarios() {
        System.out.println("---Lista de Funcionarios---");
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionario cadastrado.");
        } else {
            for (Funcionario c : funcionarios) {
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    //METODO PARA LISTAR VENDAS
    public void listarVendas(){
        System.out.println("-----Historico de Vendas da Loja-----");
        if(vendas.isEmpty()){
            System.out.println("Nenhuma venda registrada");
        }else{
            for(Venda v: vendas){
               System.out.println(v.exibirDetalhes());
        }
    }
}
    //BUSCAR CLIENTE POR CPF
    public Cliente buscarClientePorCpf(String cpf){
        for(Cliente c : clientes){
            if(c.getCpf().equals(cpf)){
                return c;
            }
        
        }
        return null;
    }
    //BUSCAR FUNCIONARIOS POR CPF
    public Funcionario buscarFuncionarioPorCpf(String cpf){
        for(Funcionario c : funcionarios){
            if(c.getCpf().equals(cpf)){
                return c;
            }
        }
        return null;
    }
    //BUSCAR CAMISA POR NOME
    public Camiseta buscarCamisetaPorNome(String nome){
        return estoque.buscarCamisetaPorNome(nome);
    }
    //BUSCAR CALÇAS POR NOME
     public Calca buscarCalcaPorNome(String nome){
        return estoque.buscarCalcaPorNome(nome);
     }
     //CONSULTAR ESTOQUE CAMISAS
     public void consultarEstoqueCamisetas(){
         estoque.consultarEstoqueCamisetas();
     }
     //CONSULTAR ESTOQUE CALÇAS
     public void consultarEstoqueCalcas(){
         estoque.consultarEstoqueCalca();
     }
     //REPOR ESTOQUE CAMISETAS
     public void reporEstoqueDeCamiseta(String nome, int quantidade){
         estoque.reporEstoqueCamiseta(nome, quantidade);
     }
     //REPOR ESTOQUE CALÇAS
      public void reporEstoqueDeCalca(String nome, int quantidade){
         estoque.reporEstoqueCalca(nome, quantidade);
     }
      //
}
