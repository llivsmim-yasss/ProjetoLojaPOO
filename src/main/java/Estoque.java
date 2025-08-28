
import java.util.ArrayList;

public class Estoque {
    //ATRIBUTOS
    private ArrayList<Camiseta>estoqueCamisetas;
    private ArrayList<Calca>estoqueCalcas;

    //CONSTRUTOR
    public Estoque(){
        this.estoqueCamisetas = new ArrayList<Camiseta>();
        this.estoqueCalcas = new ArrayList<Calca>();
    }
    
   //ADICIONAR CAMISA
    public void adicionarCamiseta(Camiseta camiseta){
        estoqueCamisetas.add(camiseta);
        System.out.println("Camiseta "+camiseta.getNome()+"Adicionar ao estoque!");
    }
   //BUSCAR CAMISA POR NOME
    public Camiseta buscarCamisetaPorNome(String nome){
        for(Camiseta c : estoqueCamisetas){
            if(c.getNome().equalsIgnoreCase(nome)){
               
               return c;

            }
        }
            return null;
    }
    //CONSULTAR ESTOQUE CAMISETAS
    public void consultarEstoqueCamisetas(){
        System.out.println("------- Estoque de Camisetas -------");
        if(estoqueCamisetas.isEmpty()){
            System.out.println("Nenhuma camiseta em estoque bro.");
        
        }else{
            for(Camiseta c : estoqueCamisetas){
                System.out.println(c.exibirDetalhes());
            }
        }
    }

    //REPOR ESTOQUE CAMISETA
    public void reporEstoqueCamiseta(String nome, int quantidade){
        Camiseta c = buscarCamisetaPorNome(nome);
        if(c!=null){      
        }else{
            System.out.println("Camiseta não encontrada no estoque!!!");
        }
    }
    //______________________________________________________________________________
    //ADICIONAR CAlca
    public void adicionarCalca(Calca calca){
        estoqueCalcas.add(calca);
        System.out.println("Camiseta "+calca.getNome()+"Adicionar ao estoque!");
    }
   //BUSCAR CAMISA POR NOME
    public Calca buscarCalcaPorNome(String nome){
        for(Calca c : estoqueCalcas){
            if(c.getNome().equalsIgnoreCase(nome)){
{               
               return c;

            }
            }
        }
        return null;
    }

    //CONSULTAR ESTOQUE CAMISETAS
    public void consultarEstoqueCalca(){
        System.out.println("------- Estoque de Calca -------");
        if(estoqueCalcas.isEmpty()){
            System.out.println("Nenhuma calca em estoque bro.");
        
        }else{
            for(Calca c : estoqueCalcas){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    //REPOR ESTOQUE Calças
    public void reporEstoqueCalca(String nome, int quantidade){
        Calca c = buscarCalcaPorNome(nome);
        if(c!=null){      
        }else{
            System.out.println("Calca não encontrada no estoque!!!");
        }
    }
    
    }

