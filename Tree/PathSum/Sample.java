public class Sample {
    static void sample(boolean res) {
        res = true;
    }
    public static void main(String[] args) {
        boolean res = false;
        sample(res);
        System.out.println(res);
    }
}
