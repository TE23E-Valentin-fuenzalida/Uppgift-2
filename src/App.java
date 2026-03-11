import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


void main(){
    String eposter="";
    try {
        eposter = Files.readString(Path.of("epost.txt"));
    } catch (Exception e) {
        IO.println("Fel på fil, meddelande: "+e.getMessage());
    }
    String[] eposter_arr = eposter.split(System.lineSeparator());
    
    IO.println("Antal innan resning: "+eposter_arr.length);

    Set<String> unikaGäster = new HashSet<>(Arrays.asList(eposter_arr));
    IO.println("Antal efter resning: "+unikaGäster.size());
    
    List<String> epost_lista =Arrays.asList(eposter_arr);
    HashSet<String> eposter_set = new HashSet<>(epost_lista);

    String bannade="";
    try {
        bannade = Files.readString(Path.of("bannlysta.txt"));
    } catch (Exception e) {
        IO.println("Fel på fil, meddelande: "+e.getMessage());
    }
    String[] Bannlysta = bannade.split(System.lineSeparator());

    List<String> bann_lista = Arrays.asList(Bannlysta);
    HashSet<String> bannlysta_set = new HashSet<>(bann_lista);

    IO.println("Skriv en e-postaddress för att kontrollera");
    String sökEmail = IO.readln();

    if (bannlysta_set.contains(sökEmail)) {
        IO.println("E-postadressen är bannad");
    }
    else{
        IO.println("E-postadressen är tillåten");
    }

    String Vip="";
    try {
        Vip = Files.readString(Path.of("vips.txt"));
    } catch (Exception e) {
        IO.println("Fel på fil, meddelande: "+e.getMessage());
    }

    String [] Vips = Vip.split(System.lineSeparator());

    Set<String> vips = new HashSet<>(Arrays.asList(Vips));


        String Volontär="";
    try {
        Volontär = Files.readString(Path.of("volontärer.txt"));
    } catch (Exception e) {
        IO.println("Fel på fil, meddelande: "+e.getMessage());
    }

    String [] Volontärer = Volontär.split(System.lineSeparator());

    Set<String> volontärer = new HashSet<>(Arrays.asList(Volontärer));

    Set<String> superVolontärer = new HashSet<>(volontärer);

    superVolontärer.retainAll(vips);

    IO.println("Personer som ska ha specialbadge: "+superVolontärer);

    Set<String> SuperVolontärer = new HashSet<>(volontärer);
    SuperVolontärer.addAll(vips);
    IO.println(SuperVolontärer);
}