public class ObjetoCadeira {

    public static void main (String [] args) {
        Cadeira cadeira1 = new Cadeira();
        Cadeira cadeira2 = new Cadeira();
        Cadeira cadeira3 = new Cadeira();

        //Cadeira 1
        cadeira1.setTipodeEncosto("Encostos vazados");
        cadeira1.setCor("Bege");
        cadeira1.setAlturadoEncosto(45);
        cadeira1.setLarguradoApoiodeBracos(62);

        //Cadeira 2
        cadeira2.setTipodeEncosto("Encostos vazados");
        cadeira2.setCor("Rosa");
        cadeira2.setAlturadoEncosto(85);
        cadeira2.setLarguradoApoiodeBracos(62);

        //Cadeira 3
        cadeira3.setTipodeEncosto("Estofados");
        cadeira3.setCor("Azul");
        cadeira3.setAlturadoEncosto(45);
        cadeira3.setLarguradoApoiodeBracos(62);

        System.out.println("-----CADEIRA 01-----");
        System.out.println(cadeira1.getTipodeEncosto());
        System.out.println(cadeira1.getCor());
        System.out.println(cadeira1.getAlturadoEncosto());
        System.out.println(cadeira1.getLarguradoApoiodeBracos());

        System.out.println("-----CADEIRA 02-----");
        System.out.println(cadeira2.getTipodeEncosto());
        System.out.println(cadeira2.getCor());
        System.out.println(cadeira2.getAlturadoEncosto());
        System.out.println(cadeira2.getLarguradoApoiodeBracos());

        System.out.println("-----CADEIRA 03-----");
        System.out.println(cadeira3.getTipodeEncosto());
        System.out.println(cadeira3.getCor());
        System.out.println(cadeira3.getAlturadoEncosto());
        System.out.println(cadeira3.getLarguradoApoiodeBracos());



    }
}
