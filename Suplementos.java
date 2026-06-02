package suplementos;

// CLASSE BASE
class Produto {
    String nome;
    String codigo;
    double preco;

    public Produto(String nome, String codigo, double preco) {
        this.nome = nome;
        this.codigo = codigo;
        this.preco = preco;
    }

    public void exibir() {
        System.out.println("Nome: " + nome);
        System.out.println("Código: " + codigo);
        System.out.println("Preço: R$ " + preco);
    }
}

// CLASSE HIPERTROFIA
class Hipertrofia extends Produto {

    public Hipertrofia(String nome, String codigo, double preco) {
        super(nome, codigo, preco);
    }

    @Override
    public void exibir() {
        System.out.println("\n=== HIPERTROFIA ===");
        super.exibir();
    }
}

// CLASSE EMAGRECIMENTO
class Emagrecimento extends Produto {

    public Emagrecimento(String nome, String codigo, double preco) {
        super(nome, codigo, preco);
    }

    @Override
    public void exibir() {
        System.out.println("\n=== EMAGRECIMENTO ===");
        super.exibir();
    }
}

// CLASSE GANHO DE MASSA
class GanhoDeMassa extends Produto {

    public GanhoDeMassa(String nome, String codigo, double preco) {
        super(nome, codigo, preco);
    }

    @Override
    public void exibir() {
        System.out.println("\n=== GANHO DE MASSA ===");
        super.exibir();
    }
}

// CLASSE PRINCIPAL
public class Suplementos {

    public static void main(String[] args) {

        Hipertrofia p1 = new Hipertrofia("Whey Protein", "H01", 120.00);
        Emagrecimento p2 = new Emagrecimento("Termogênico", "E01", 89.90);
        GanhoDeMassa p3 = new GanhoDeMassa("Hipercalórico", "G01", 99.90);

        p1.exibir();
        p2.exibir();
        p3.exibir();

        double total = p1.preco + p2.preco + p3.preco;

        System.out.println("\nVALOR TOTAL: R$ " + total);
    }
}