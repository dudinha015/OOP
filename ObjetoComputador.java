public class ObjetoComputador {
    public static void main ( String [] args) {
        Computador computador1 = new Computador ();
        Computador computador2 = new Computador ();
        Computador computador3 = new Computador ();

        //Computador 01
        computador1.setMarca("lenovo");
        computador1.setModelo("Windows 10");
        computador1.setUsoEspecificodoProduto("Atender usuários domésticos e empresas");

        //Computador 02
        computador2.setMarca("Dell");
        computador2.setModelo("Windows 10");
        computador2.setUsoEspecificodoProduto("Produtividade,Entretenimento, Jogos e trabalho");

        //Computador 03
        computador3.setMarca("Samsung");
        computador3.setModelo("Windows 11");
        computador3.setUsoEspecificodoProduto("Tarefas básicas e aplicações mais exigentes");

        System.out.println("-----COMPUTADOR 01-----");
        System.out.println(computador1.getMarca());
        System.out.println(computador1.getModelo());
        System.out.println(computador1.getusoEspecificodoProduto());

        System.out.println("-----COMPUTADOR 02-----");
        System.out.println(computador2.getMarca());
        System.out.println(computador2.getModelo());
        System.out.println(computador2.getusoEspecificodoProduto());

        System.out.println("-----COMPUTADOR 03-----");
        System.out.println(computador3.getMarca());
        System.out.println(computador3.getModelo());
        System.out.println(computador3.getusoEspecificodoProduto());


    }
}
