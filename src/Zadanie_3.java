void main(String[] args) {
    String wynik = "";

    for (int i = 0; i < args.length; i++) {
        wynik += args[i] + ", ";
    }

    System.out.println(wynik);
}
