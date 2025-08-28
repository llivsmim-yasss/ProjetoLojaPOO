public class Endereco {
    //ATRIBUTOS
    private String rua;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    
    //CONSTRUTOR
    public Endereco(String rua, String numero, String bairro, String cidade, String estado, String cep){
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }
    //GETTERS E SETTERS
    public String getRua(){return rua;}
    public void setRua(String rua){this.rua = rua;
    }
    
    public String getNumero(){return numero;}
    public void serNumero(String numero){this.numero = numero;
    }
    
     public String getBairro(){return bairro;}
    public void setBairro(String bairro){this.bairro = bairro;
    }
    
     public String getCidade(){return cidade;}
    public void setCidade(String cidade){this.cidade = cidade;
    }
    
     public String getEstado(){return estado;}
    public void setEstado(String estado){this.estado = estado;
    }
    
     public String getCep(){return cep;}
    public void setcep(String cep){this.cep = cep;
    }
    
    
    //METODO PARA EXIBIR INFORMAÇÕES
    public String exibirDetalhes(){
       return " Rua: "+rua+", Nu: "+numero+", Bairro: "+bairro+", Cidade: "+cidade+", Estado: "+estado+", CEP: "+cep;
    }
}