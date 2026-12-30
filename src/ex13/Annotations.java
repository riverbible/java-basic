package ex13;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Annotations {
    public static void main(String[] args) throws Exception {
        Hero hero = new Hero();

        for (Method m : Hero.class.getDeclaredMethods()) {
            Skill tag = m.getAnnotation(Skill.class);
            if (tag != null) {
                System.out.println("스킬 사용: " + tag.value() + " (MP: " + tag.mp() + " )");
                m.invoke(hero);
            }
        }
    }

    static void use(Hero hero, String name) throws Exception {
        for (Method m : Hero.class.getDeclaredMethods()) {
            Skill tag = m.getAnnotation(Skill.class);
            if (tag != null && tag.value().equals(name)) {
                m.invoke(hero);
                return;
            }
        }
        System.out.println("없는 스킬:" + name);
    }
}
