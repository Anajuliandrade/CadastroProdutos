
package CadastroProdutos;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class CadastroProduto {
	 private List<Produto> produtos;
	    private Map<String, Integer> contadorIds;
	    public CadastroProduto() {
	        produtos = new ArrayList<>();
	        contadorIds = new HashMap<>();
	    }
	    private String gerarId(String categoria) {
	        String prefixo = categoria.substring(0, Math.min(3, categoria.length())).toUpperCase(); // Pega os 3 primeiros caracteres da categoria
	        int numero = contadorIds.getOrDefault(categoria, 0) + 1;
	        contadorIds.put(categoria, numero);
	        return prefixo + String.format("%03d", numero); // Formata o número com 3 dígitos
	    }
	    public void cadastrarProduto() {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Nome do Produto: ");
	        String nome = scanner.nextLine();
	        System.out.print("Descrição do Produto: ");
	        String descricao = scanner.nextLine();
	        int quantidade = 0;
	        while (true) {
	            System.out.print("Quantidade: ");
	            if (scanner.hasNextInt()) {
	                quantidade = scanner.nextInt();
	                if (quantidade >= 0) {
	                    break; // Saia do loop se a quantidade for válida
	                } else {
	                    System.out.println("A quantidade deve ser um número não negativo.");
	                }
	            } else {
	                System.out.println("Por favor, insira um número válido.");
	                scanner.next(); // Limpa a entrada inválida
	            }
	        }
	        double preco = 0.0;
	        while (true) {
	            System.out.print("Preço: ");
	            if (scanner.hasNextDouble()) {
	                preco = scanner.nextDouble();
	                if (preco >= 0) {
	                    break; // Saia do loop se o preço for válido
	                } else {
	                    System.out.println("O preço deve ser um número não negativo.");
	                }
	            } else {
	                System.out.println("Por favor, insira um número válido.");
	                scanner.next(); // Limpa a entrada inválida
	            }
	        }
	        scanner.nextLine(); // Consumir a nova linha
	        System.out.print("Categoria: ");
	        String categoria = scanner.nextLine();
	        String id = gerarId(categoria);
	        Produto produto = new Produto(id, nome, descricao, quantidade, preco, categoria);
	        produtos.add(produto);
	        System.out.println("Produto cadastrado com sucesso! ID: " + id);
	    }
	    public void listarProdutos() {
	        if (produtos.isEmpty()) {
	            System.out.println("Nenhum produto cadastrado.");
	            return;
	        }
	        for (Produto produto : produtos) {
	            System.out.println("ID: " + produto.getId() + ", Nome: " + produto.getNome() +
	                               ", Descrição: " + produto.getDescricao() +
	                               ", Quantidade: " + produto.getQuantidade() +
	                               ", Preço: " + produto.getPreco() +
	                               ", Categoria: " + produto.getCategoria());
	        }
	    }
}