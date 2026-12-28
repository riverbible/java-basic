package cafe.app;

import cafe.menu.Menu;

public class CafeApp {
    public static void main(String[] args) {
        Menu a = new Menu("아메리카노", 4500);
        Menu b = new Menu("라떼", 5000);
        Menu c = new Menu("카푸치노", 5500);

        System.out.println(a.info());
        System.out.println(b.info());
        System.out.println(c.info());
        System.out.println("만든 메뉴 수:" + Menu.getCount());
    }
}
