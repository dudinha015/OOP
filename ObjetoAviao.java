public class ObjetoAviao {
    public static void main (String[] args) {

        Aviao aviao1 = new Aviao();
        Aviao aviao2 = new Aviao();
        Aviao aviao3 = new Aviao();

        //Avião 1
        aviao1.setTipo("aeróstato");
        aviao1.setCor("Azul");
        aviao1.setVelocidade(900);
        aviao1.setQtdeAssento(4);

        //Avião 2
        aviao2.setTipo("aeródinos");
        aviao2.setCor("Branco");
        aviao2.setVelocidade(860);
        aviao2.setQtdeAssento(20);

        //Avião 3
        aviao3.setTipo("aeróstato");
        aviao3.setCor("Cinza");
        aviao3.setVelocidade(880 );
        aviao3.setQtdeAssento(25);

        //Avião 1
        System.out.println("-----AVIAO 1-----");
        System.out.println(aviao1.getTipo());
        System.out.println(aviao1.getCor());
        System.out.println(aviao1.getVelocidade());
        System.out.println(aviao1.getQtdeAssento());

        //Avião 2
        System.out.println("-----AVIAO 2-----");
        System.out.println(aviao2.getTipo());
        System.out.println(aviao2.getCor());
        System.out.println(aviao2.getVelocidade());
        System.out.println(aviao2.getQtdeAssento());

        //Avião 3
        System.out.println("-----AVIAO 3-----");
        System.out.println(aviao3.getTipo());
        System.out.println(aviao3.getCor());
        System.out.println(aviao3.getVelocidade());
        System.out.println(aviao3.getQtdeAssento());





    }
}
