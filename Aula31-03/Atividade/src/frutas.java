public class frutas {
    public static void main(String[] args) {
        String frutas1 = "morango";
        String frutas2 = "melão";

        if(frutas1.compareTo(frutas2) > 0){
            System.out.println(frutas1);
        }else{
            System.out.println(frutas2);
        }
        System.out.println(frutas1.compareTo(frutas2));
        System.out.println(frutas1.compareTo(frutas1));
        System.out.println(frutas2.compareTo(frutas1));

        if(frutas1.compareToIgnoreCase(frutas2) > 0){
             System.out.println(frutas1);
        }else{
            System.out.println(frutas2);
        }
        if(frutas1.equals(frutas2)){
            System.out.println("frutas iguais");
        }else{
            System.out.println("Frutas diferentes");
        }
        char a = 'c';
        char b = 'a';

        if(a > b) System.out.println(b + " Vem primeiro " + a);
        else if (a < b) System.out.println(a + " Vem primeiro, depois " + b);
        else System.out.println("os caracteres são iguais");
    }
}
