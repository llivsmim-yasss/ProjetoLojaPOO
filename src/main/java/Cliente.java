import java.util.ArrayList;

public class Cliente extends Pessoa{

    static void add(Cliente cliente) {
    }
    //ATRIBUTO ADICIONAL
    private ArrayList<Venda> historicoCompras;
    
    //CONSTRUTOR
    public Cliente(String nome, String cpf, Endereco endereco) {
        super(nome, cpf, endereco);
        this.historicoCompras = new ArrayList<Venda>();
    }
    //ADICIONAR COMPRA
    public void adicionarCompra(Venda venda){
        historicoCompras.add(venda);
    }
    //LISTAR COMPRAS
    public void listarCompra(){
        System.out.println("Historico de compras de "+getNome()+":");
        if(historicoCompras.isEmpty()){
            for (Venda venda : historicoCompras){
                System.out.println(venda.exibirDetalhes());
            }
        }else{
            System.out.println("Nenhuma compra registrada");
        }
    }
    
    //EXIBIR DETALHES
    public String exibirDetalhes(){
        return super.exibirDetalhes() + ", Numero de compras: "+historicoCompras.size();
    }
}
