public class TestBall {
    public static void main(String[] args) {
        Ball b1 = new Ball(1000, 1000);
        System.out.println("До:");
        System.out.println(b1);
        b1.move(300, 999);
        System.out.println("После:");
        System.out.println(b1);
    }
}