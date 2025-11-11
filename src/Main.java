public class Main {
    public static void main(String[] args) {
        MessagePrinter printer = new MessagePrinter();


        MessagePrinter.Message msg1 = new MessagePrinter.Message("Привіт!", "Катерина");
        printer.print(msg1);


        MessagePrinter.Message msg2 = new MessagePrinter.Message("Без підпису", null);
        printer.print(msg2);


        MessagePrinter.Message msg3 = new MessagePrinter.Message(null, null);
        printer.print(msg3);
    }
}
