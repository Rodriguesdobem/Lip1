
public class Main {


    public static void main(String[] args) {
        // Bebida
        Bebidas Guarana = new Bebidas();
        Guarana.cod = 1;
        Guarana.nome = "Guaraná Antártica";
        Guarana.tamanho = "2L";
        Guarana.preco = 13.00;
        Guarana.tipo = "Refrigerante";
        Guarana.sabor = "Guaraná";

        System.out.println("Guarana.cod, Guarana.nome, Guarana.tamanho, Guarana.preco, Guarana.tipo, Guarana.sabor");

        // Sabor Pizza
        SaborPizzaITB Mussarela = new SaborPizzaITB();
        Mussarela.Cod = 2;
        Mussarela.Ingrediente = "Massa, Molho de tomate, Queijo mussarela e tomates cortados em rodela";
        Mussarela.Preco = 35.00;
        Mussarela.Tamanho = "Grande";
        Mussarela.Sabor = "Mussarela";

        System.out.println("Mussarela.Cod, Mussarela.Ingrediente, Mussarela.Preco, Mussarela.Tamanho, Mussarela.Sabor ");

        // Cliente

        Cliente cliente = new Cliente();
        cliente.RM = 96930;
        cliente.Endereco = "R. Interna Grupo Bandeirante, 138 - Jardim Belval, Barueri - SP, 06420-150";
        cliente.Nome = "Lucas Gomes da silva";
        cliente.Telefone = "(11)92222-7777";


        // Produto
        Produto produtoEstoque = new Produto();
        produtoEstoque.nome = "Guaraná Antartica";
        produtoEstoque.Cod = 1;
        produtoEstoque.Qtde = 100;
        produtoEstoque.TipoProduto = "Refrigerante";
        produtoEstoque.Obs = "Próximo do Vencimento (Desconto Promocional)";

        Produto produtoEstoque2 = new Produto();
        produtoEstoque2.nome = "Mussarela";
        produtoEstoque2.Cod = 2;
        produtoEstoque2.Qtde = 40;
        produtoEstoque2.TipoProduto = "Pizza de Mussarela";
        produtoEstoque2.Obs = "";

        // Pedido
        Pedido pedido = new Pedido();
        pedido.CPF = "01655";
        pedido.NumeroPedido = "001";
        pedido.data = "25/7/2025";

        //ItemPedido
        ItemPedido itempedido = new ItemPedido();
        itempedido.produto = "1 Pizza Calabresa, 1 Pizza Mussarela e 2 Coca-colas de 2L";
        itempedido.Qtde = "1 PC, 1 PM e 2 C-C";
        itempedido.numeropedido = 1;
    }



    }


