public class exemploPizzaria {
    public static void main(String[] args) {
        //1° Exemplo de Array
        System.out.println("1° Exemplo de Array");
        String[] bebidasPizzaria = {"Água", "Refrigerante", "Suco", "Cerveja"};
        System.out.println(bebidasPizzaria[0]);
        System.out.println(bebidasPizzaria[1]);
        System.out.println(bebidasPizzaria[2]);
        System.out.println(bebidasPizzaria[3]);
        System.out.println("Quantidade de bebidas no array: " + bebidasPizzaria.length);

        //2° Exemplo de Array
        System.out.println("2° Exemplo de Array");
        String[] bebidas = new String[10];
        bebidas[0]="Água com gás";
        bebidas[1]="Água sem gás";
        bebidas[2]="Suco de polpa";
        bebidas[3]="Suco natural";
        bebidas[4]="Refrigerante de Guaraná";
        bebidas[5]="Refrigerante de Limão zero";
        bebidas[6]="Cerveja com álcool";
        bebidas[7]="Cerveja sem álcool";
        bebidas[8]="Vinho tinto";
        bebidas[9]="Achocolatado";

        int x = 0;
        while (x <= 9){
            System.out.println((x + 1) + "Bebida: " + bebidas[x]);
            x++;
        }
    }
}
