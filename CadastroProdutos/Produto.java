package CadastroProdutos;

public class Produto {
	    private String id;
	    private String nome;
	    private String descricao;
	    private int quantidade;
	    private double preco;
	    private String categoria;

	    public Produto(String id, String nome, String descricao, int quantidade, double preco, String categoria) {
	        this.id = id;
	        this.nome = nome;
	        this.descricao = descricao;
	        this.quantidade = quantidade;
	        this.preco = preco;
	        this.categoria = categoria;
	    }

	    // Getters
	    public String getId() {
	        return id;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public String getDescricao() {
	        return descricao;
	    }

	    public int getQuantidade() {
	        return quantidade;
	    }

	    public double getPreco() {
	        return preco;
	    }

	    public String getCategoria() {
	        return categoria;
	    }
	}
