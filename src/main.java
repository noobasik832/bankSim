public class main {
    static void main(String[] args) {
        terminal ter = new terminal();
        account acc = new account();
        acc.login="Nursi";
        acc.password="1234%";
        if (ter.login(acc)){
            ter.menu(acc);
        }
        else{
            System.err.println("Wrong input");
        }
    }
}
