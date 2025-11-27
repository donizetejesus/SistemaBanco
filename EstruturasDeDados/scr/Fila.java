
class No {
    String senha; 
    No proximo;

    public No(String senha) {
        this.senha = senha;
        this.proximo = null;
    }
}
class Fila {
    private No inicio; 
    private No fim;  
    private int contador; 
    public Fila() {
        this.inicio = null;
        this.fim = null;
        this.contador = 0;
    }
 
    public boolean estaVazia() {
        return inicio == null;
    }

   
    public int tamanho() {
        return contador; 
    }

    public void enfileirar(String senha) {
        No novoNo = new No(senha);
        
        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
        
            fim.proximo = novoNo;
            fim = novoNo;
        }
        contador++;
        System.out.println("✅ Cliente adicionado! Senha: " + senha);
    }

    public String desenfileirar() {
        if (estaVazia()) {
            throw new RuntimeException("A fila está vazia. Não há clientes para atender.");
        }
        String senhaAtendida = inicio.senha;

        inicio = inicio.proximo;
        contador--;
        
        if (inicio == null) {
            fim = null;
        }
        return senhaAtendida;
    }

    public String frente() {
        if (estaVazia()) {
            return "Nenhum cliente aguardando na frente.";
        }
        return inicio.senha;
    }
}