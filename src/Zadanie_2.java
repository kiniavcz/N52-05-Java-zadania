void main(String[] args) {
    String imie = "Jan";
    String nazwisko = "Kowalski";

    if((args.length == 2) && (args[0].equals(imie)) && (args[1].equals(nazwisko)))
    {
        System.out.println("Przy tym komputerze siedzi wlasciciel");
    }

    else if(args.length == 2)
    {
        System.out.println("Przy tym komputerze siedzi " + args[0] + " " + args[1]);
    }

    else
    {
        System.out.println("Proszę podać dokładnie 2 parametry");
    }
}
