class ATM {
    public static void main(String[] args) {
        UI ui = new UI();
        if (ui.verifyPin()) {  
            while (true) {
                ui.showMenu();
                ui.transaction(ui.getChoice());
            }
        } else {
            System.out.println("Too many incorrect attempts. Exiting...");
        }
    }
}




