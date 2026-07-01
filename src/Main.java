import org.w3c.dom.ls.LSOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String str = "Hello";
        StringBuilder strb = new StringBuilder("Hello");
        StringBuffer strbf = new StringBuffer("Hello");
        int loopCount = 100000;
        //String
        long startTime1 = System.currentTimeMillis();
        for (int i = 0; i < loopCount; i++){
            str += " World";
        }
        long endTime1 = System.currentTimeMillis();
        long timeString = endTime1 - startTime1;
        System.out.println("Thực hiện với String: " + timeString + " ms");

        //String builder
        long startTime2 = System.currentTimeMillis();
        for (int i = 0; i < loopCount; i++){
            strb.append(" World");
        }
        long endTime2 = System.currentTimeMillis();
        long timeStringBuilder = endTime2 - startTime2;
        System.out.println("Thực hiện với String Builder: " + timeStringBuilder + " ms");

        //String buffer
        long startTime3 = System.currentTimeMillis();
        for (int i = 0; i < loopCount; i++){
            strbf.append(" World");
        }
        long endTime3 = System.currentTimeMillis();
        long timeStringBuffer = endTime3 - startTime3;
        System.out.println("Thực hiện với StringBuffer: " + timeStringBuffer + " ms");
    }
}