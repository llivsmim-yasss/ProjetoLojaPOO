
import java.util.Scanner;


public class ProjetoExemplo_2B {
    
    private static Scanner scanner = new Scanner(System.in);
   
    public static void main(String[] args) {
        Loja loja = new Loja ();
        int opcao;
      
        do{
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); //limpa  o buffer
            
            
            
            switch(opcao){
                case 1: cadastrarCliente(loja); break;
                case 2: cadastrarFuncionario(loja); break;
                case 3: cadastrarCamiseta(loja); break;
                case 4: cadastrarCalca(loja); break;
                case 5: realizarVenda(loja); break;
                case 6: loja.consultarEstoqueCamisetas(); break;
                case 7: loja.consultarEstoqueCalcas(); break;
                case 8: reporEstoqueCamiseta(loja); break;
                case 9: reporEstoqueCalca(loja); break;
                case 10: loja.listarClientes(); break;
                case 11: loja.listarFuncionarios(); break;
                case 12: loja.listarVendas(); break;
                case 13: System.out.println("Saindo do sistema!!!"); break;
                default: System.out.println("Opcao invalida");
            }
                    
                    
        }while(opcao!=13);
    }
    
    private static void exibirMenu(){
        System.out.println("----Menu da soloutlet----");
        System.out.println("1 - Cadastrar Clientes");
        System.out.println("2 - Cadastrar Funcionarios");
        System.out.println("3 - Cadastrar Camiseta no Estoque");
        System.out.println("4 - Cadastrar Calça no Estoque");
        System.out.println("5 - Finalizar venda");
        System.out.println("6 - Consultar Estoque de Camisetas");
        System.out.println("7 - Consultar Estoque de Calças");
        System.out.println("8 - Repor Estoque de Camisetas");
        System.out.println("9 - Repor Estoque de Calças");
        System.out.println("10 - Listar Clientes");
        System.out.println("11 - Listar Funcionarios");
        System.out.println("12 - Listar Vendas");
        System.out.println("13 - Sair");
        System.out.println("Escolha uma Opção");
    }
    
    private static Endereco coletarDadosEndereco(){
        System.out.println("Rua: ");
        String rua = scanner.nextLine();
        System.out.println("Numero: ");
        String numero = scanner.nextLine();
        System.out.println("Bairro: ");
        String bairro = scanner.nextLine();
        System.out.println("Cidade: ");
        String cidade = scanner.nextLine();
        System.out.println("Estado: ");
        String estado = scanner.nextLine();
        System.out.println("CEP: ");
        String cep = scanner.nextLine();
        return new Endereco(rua,numero,bairro,cidade,estado,cep);
    }
    private static void cadastrarCliente(Loja loja){
        System.out.println("----Cadastrar Cliente----");
         System.out.println("Nome: ");
        String nome = scanner.nextLine();
         System.out.println("CPF: ");
        String cpf = scanner.nextLine();
        Endereco endereco = coletarDadosEndereco();
        loja.cadastrarCliente(nome, cpf, endereco.getRua(),  endereco.getNumero(),  endereco.getBairro(),  endereco.getCidade(),  endereco.getEstado(),  endereco.getCep());
    }
    
      private static void cadastrarFuncionario(Loja loja){
          System.out.println("Cadastro de funcionario");
          System.out.println("Nome: ");
          String nome = scanner.nextLine();
          System.out.println("CPF: ");
          String cpf = scanner.nextLine();
          Endereco endereco = coletarDadosEndereco();
          System.out.println("Cargo: ");
          String cargo = scanner.nextLine();
          System.out.println("Salario: R$");
          double salario = scanner.nextDouble();
          scanner.nextLine();
          loja.cadastrarFuncionario(nome,cpf,endereco.getRua(),endereco.getNumero(),endereco.getBairro(),endereco.getCidade(),endereco.getEstado(),endereco.getCep(), cargo, salario);
      }
      
      private static void cadastrarCamiseta(Loja loja){
          System.out.println("cadastro de camiseta");
          System.out.println("Nome da camiseta: ");
          String nome = scanner.nextLine();
          System.out.println("Preco: R$");
          double preco = scanner.nextDouble();
          System.out.println("Tammanho: ");
          String tamanho = scanner.nextLine();
          System.out.println("Quantidade em estoque: ");
          int qtd = scanner.nextInt();
          scanner.nextLine();
          loja.cadastrarCamiseta(nome, preco, tamanho, qtd);
      }
      
       private static void cadastrarCalca(Loja loja){
          System.out.println("cadastro de calca");
          System.out.println("Nome da calca: ");
          String nome = scanner.nextLine();
          System.out.println("Preco: R$");
          double preco = scanner.nextDouble();
          System.out.println("Tammanho: ");
          String tamanho = scanner.nextLine();
          System.out.println("Quantidade em estoque: ");
          int qtd = scanner.nextInt();
          scanner.nextLine();
          loja.cadastrarCalca(nome, preco, tamanho, qtd);
      }
       
       private static void reporEstoqueCamiseta(Loja loja){
           System.out.println("Repor estoque camiseta");
           System.out.println("Nome da camiseta: ");
           String nome = scanner.nextLine();
           System.out.println("Quantidade a repor: ");
           int qtd = scanner.nextInt();
           scanner.nextLine();
           loja.reporEstoqueDeCamiseta(nome, qtd);
       }
       
       private static void reporEstoqueCalca(Loja loja){
           System.out.println("Repor estoque calça");
           System.out.println("Nome da calça: ");
           String nome = scanner.nextLine();
           System.out.println("Quantidade a repor: ");
           int qtd = scanner.nextInt();
           scanner.nextLine();
           loja.reporEstoqueDeCalca(nome, qtd);
       }
       private static void realizarVenda(Loja loja){
           System.out.println("Realizar nova venda");
           System.out.println("CPF do cliente");
           String cpfCliente = scanner.nextLine();
           Cliente cliente = loja.buscarClientePorCpf(cpfCliente);
           if(cliente==null){
               System.out.println("Erro: Cliente com CPF"+cpfCliente+"nao encontrado");
               return;
               
           }
  
           System.out.println("CPF do Funcionario");
           String cpfFuncionario = scanner.nextLine();
           Funcionario funcionario = loja.buscarFuncionarioPorCpf(cpfFuncionario);
           if(funcionario==null){
               System.out.println("Erro: Funcionario com CPF"+cpfFuncionario+"nao encontrado");
               return;
              
           }
           
           Venda venda = new Venda(cliente, funcionario);
           String continuar;
           do{
               System.out.println("Adicionar item na compra(1 - camiseta, 2 - calca: )");
               int tipoProduto = scanner.nextInt();
               if(tipoProduto==1){
                   System.out.println("Nome da camiseta: ");
                   String nomeCamiseta = scanner.nextLine();
                   Camiseta camiseta = loja.buscarCamisetaPorNome(nomeCamiseta);
                   
                   if(camiseta!=null){
                       System.out.println("Digite a quantidade: ");
                       int qtd = scanner.nextInt();
                       scanner.nextLine();
                       venda.adicionarCamiseta(camiseta, qtd);
                   }else{
                       System.out.println("Erro camiseta não encontrada no estoque");
                   }
               }else if(tipoProduto == 2){
                    System.out.println("Nome da calça: ");
                   String nomeCalca = scanner.nextLine();
                   Calca calca = loja.buscarCalcaPorNome(nomeCalca);
                   
                   if(calca!=null){
                       System.out.println("Digite a quantidade: ");
                       int qtd = scanner.nextInt();
                       scanner.nextLine();
                       venda.adicionarCalca(calca, qtd);
                   }else{
                       System.out.println("Erro calça não encontrada no estoque");
                   }
               }else{
                   System.out.println("opcao de produto invalida");
               }
               System.out.println("adicionar outro produto? (s/n)");
               continuar = scanner.nextLine();
           }while(continuar.equalsIgnoreCase("s"));
       }
}