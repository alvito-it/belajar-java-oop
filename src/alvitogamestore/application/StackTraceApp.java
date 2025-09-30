package alvitogamestore.application;

public class StackTraceApp {
    public static void main(String[] args) {
//        try {
//            String[] names = {
//                    "Muhammad", "Alvito", "Madisyahputra"
//            };
//
//            System.out.println(names[100]);
//        } catch (Throwable throwable) {
//            StackTraceElement[] stackTraceElement = throwable.getStackTrace();
//            for (var stack: stackTraceElement) {
//                System.out.println(stack);
//            }
//            throwable.printStackTrace();
//        }

//        try {
            sampleError();
//        } catch (RuntimeException exception) {
//            exception.printStackTrace();
//        }
    }

    public static void sampleError() {
        try {
            String[] names = {
                    "Muhammad", "Alvito", "Madisyahputra"
            };

            System.out.println(names[100]);
        } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }
}
