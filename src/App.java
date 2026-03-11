import java.util.HashSet;

void main() {
    
    String[] epsoster_arr = läsInTxt("epost.txt");
    String[] bannlyst_arr = läsInTxt("bannlysta.txt"); 
    String[] vips_arr = läsInTxt("vips.txt");
    String[] volontärer_arr = läsInTxt("volontärer.txt");

    HashSet<String> bannlysta_set = new HashSet<>(Arrays.asList(bannlyst_arr));
    HashSet<String> eposter_Set = new HashSet<>(Arrays.asList(epsoster_arr));
    HashSet<String> vips_set = new HashSet<>(Arrays.asList(vips_arr));
    HashSet<String> volontärer_set = new HashSet<>(Arrays.asList(volontärer_arr));
    

    HashSet<String> supervolontärer_set = new HashSet<>(Arrays.asList(volontärer_arr));

    supervolontärer_set.retainAll(vips_set);

    IO.println("Antal innan rensning: " + epsoster_arr.length);
    IO.println("Antal efter unik: " + eposter_Set.size());
    
    eposter_Set.removeAll(bannlysta_set);
    
    IO.println("Antal efter banlystra: " + eposter_Set.size());

    IO.println("Personer med specialBadge: " + supervolontärer_set);
    
    vips_set.addAll(volontärer_set);
    IO.println("Antal sammalagt vips och volutnrär: " + vips_set.size());
}


public String[] läsInTxt(String path){
    String eposter = ""; 
    try {
        eposter = Files.readString(Path.of(path));
    } catch (Exception e) {
        IO.println("Fel på fil, meddelande: " + e.getMessage());
    }

    // IO.println(eposter);
    String[] epsoster_arr = eposter.split(System.lineSeparator());
    return epsoster_arr;
} 