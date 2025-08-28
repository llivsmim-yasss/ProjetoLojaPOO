
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Venda {

    //ZTRIBUTOS
    private Cliente cliente;
    private Funcionario funcionario;
    private ArrayList<Camiseta> camisetas;
    private ArrayList<Calca> calcas;
    private LocalDateTime data;
    private double total;

    //CONSTRUTOR
    public Venda(Cliente cliente, Funcionario funcionario) {
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.camisetas = new ArrayList<>();
        this.calcas = new ArrayList<>();
        this.data = LocalDateTime.now();
        this.total = 0.0;
    }

    //GETTER PARA TOTAL CLIENTE E FUNCIONARIO
    public double getTotal() {
        return this.total;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public Funcionario getFuncionario() {
        return this.funcionario;
    }

    //ADICIONAR PRODUTO CAMISA
    public void adicionarCamiseta(Camiseta c, int quant) {
        if (c.diminuirEstoque(quant)) {
            for (int i = 0; i < quant; i++) {
                this.camisetas.add(c);
            }
            this.total += c.getPreco() * quant;
            System.out.println(quant + "x " + c.getNome() + "Adicionar a venda.");
        } else {
            System.out.println("ERRO: não tem estoque para " + c.getNome() + ". Disponivel: " + c.getQuantidadeEstoque());
        }
    }
    //CALÇA

    public void adicionarCalca(Calca c, int quant) {
        if (c.diminuirEstoque(quant)) {
            for (int i = 0; i < quant; i++) {
                this.calcas.add(c);
            }
            this.total += c.getPreco() * quant;
            System.out.println(quant + "x " + c.getNome() + "Adicionar a venda.");
        } else {
            System.out.println("ERRO: não tem estoque para " + c.getNome() + ". Disponivel: " + c.getQuantidadeEstoque());
        }
    }

    //FINALIZAR A VENDA]
    public void finalizarVenda() {
        if (this.total > 0) {
            System.out.println("venda finalizada! Total: R$" + String.format("%.2f", total));
        } else {
            System.out.println("Venda cancelada pois nenhum item foi adicionado");
        }
    }

    //EXIBIR DETALHES
    public String exibirDetalhes() {
        String dataFormada = data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        //CABEÇALHO DO RECIBO
        String recibo = "------ RECIBO DE VENDA ------/n";
        recibo += "Data: " + dataFormada + "/n";
        recibo += "Cliente: " + cliente.getNome() + "/n";
        recibo += "Funcionario: " + funcionario.getNome() + "/n";
        recibo += "--------------------------------------------------------------/n";
        recibo += "Itens:/n";

        //VERIFICAR SE TEM ALGUM ITEN
        if (camisetas.isEmpty() && calcas.isEmpty()) {
            recibo += "Sem itens na venda./n";
        } else {
            //ADICIONAR CADA CAMISETA NO RECIBO
            for (Camiseta camiseta : camisetas) {
                recibo += " - Camisetas: " + camiseta.getNome() + " - R$" + String.format("%.2f", camiseta.getPreco()) + "/n";
            }
            //ADICIONAR CALÇA NO RECIBO
            for (Calca calca : calcas) {
                recibo += " - Calca: " + calca.getNome() + " - R$" + String.format("%.2f", calca.getPreco()) + "/n";
            }
            //ADICIONAR O TOTAL NO RODAPE
            recibo += "--------------------------------------------------------------/n";
            recibo += "Total: R$" + String.format("%.2f", total) + "/n";
            recibo += "--------------------------------------------------------------/n";

            
        }
        return recibo;
    }
}
