package prototype;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Swordman swordman = new Swordman();
        swordman.attact();
        Swordman swordman2 =(Swordman) swordman.clone();
    }
}
