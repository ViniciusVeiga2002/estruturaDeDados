import listasLineares.MyStack;

public class teste {
    public static void main(String[] args) {
        Carro jetta = new Carro("branco", "jetta");
        Carro gol = new Carro("branco", "gol");
        Carro polo = new Carro("branco", "polo");
        Carro nivus = new Carro("branco", "nivus");

        MyStack<Carro> listaDeCarros = new MyStack<>();
        System.out.println(listaDeCarros.getTop());
        listaDeCarros.push(jetta);
        System.out.println(listaDeCarros.getTop());
        listaDeCarros.push(gol);
        System.out.println(listaDeCarros.getTop());
        listaDeCarros.push(polo);
        System.out.println(listaDeCarros.getTop());
        listaDeCarros.push(nivus);
        System.out.println(listaDeCarros.getTop());

    }
}
