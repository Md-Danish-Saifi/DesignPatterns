import BuilderDesignPattern.PhoneBuilder;

import static java.lang.System.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        PhoneBuilder phoneBuilder = new PhoneBuilder();
        phoneBuilder.setPrice(10000);
        out.println(phoneBuilder.getPhone().toString());

    }
}