public class hello {
    public static void main(String[] args) {

        if (args.length > 0) {
            for(String name:args) {
                System.out.println("hello, " + name + "!");
            }
        } else {
            System.out.println("hello, world!");
        }

        for (int i=1;i<=5;i++) {
            System.out.println("this is count " +i);
        }


    }
}