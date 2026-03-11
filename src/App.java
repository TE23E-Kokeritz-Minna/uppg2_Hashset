void main() {
    String eposter = ""; 
    try {
        eposter = Files.readString(Path.of("epost.txt"));
    } catch (Exception e) {
        IO.println("Fel på fil, meddelande: " + e.getMessage());
    }

}
