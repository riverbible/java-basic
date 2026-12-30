package ex13;

public class Hero {
    @Skill(value = "파이어볼", mp = 30)
    public void fireball() {
        System.out.println("파이어볼");
    }

    @Skill(value = "기본공격")
    public void attack() {
        System.out.println("기본공격");
    }

    @Skill(value = "휴식", mp = 5)
    public void rest() {
        System.out.println("휴식");
    }
}
