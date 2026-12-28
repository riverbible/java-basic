package ex08;

public class Inherit {
    public static void main(String[] args) {
        Drink[] drinks={
                new Coffee("아메리카노",3000,2, true),
                new Tea("케모마일",5000)
        };
        for(Drink d:drinks){
            System.out.println(d.info()+" : "+d.recipe());
        }
    }
}
