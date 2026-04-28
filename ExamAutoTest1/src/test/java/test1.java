public class test1 {
    public void test1(){
        String stackTrace = Thread.currentThread().getStackTrace()[1].getClassName();
        System.out.println(stackTrace);
//
    }

/*    public static void main(String[] args) {
        test1 test1 = new test1();
        test1.test1();

    }*/

    public static void main(String[] args) {
        System.out.println("断言启动");
        assert 1 == 2;
    }
}
