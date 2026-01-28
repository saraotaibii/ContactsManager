//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        contactsManager myContactManager = new contactsManager();
        contact Sara = new contact();
        Sara.name= "sara";
        Sara.phoneNumber="1234";
        myContactManager.AddingContact(Sara);
        contact mhmd = new contact();
        mhmd.name="mohammed";
        mhmd.phoneNumber="12345";
        myContactManager.AddingContact(mhmd);
        contact eyad= new contact();
        eyad.name="eyad";
        eyad.phoneNumber="123456";
        myContactManager.AddingContact(eyad);
        contact lookfor=myContactManager.searchContact("sara");
        System.out.println(lookfor.name);


    }
    }
