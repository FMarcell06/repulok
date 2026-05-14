import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Repulo> repulok = new ArrayList<>();
        try(Scanner scanner = new Scanner(new File("repulok.csv"),"UTF-8")){
            scanner.nextLine();
            while(scanner.hasNextLine()){
                repulok.add(new Repulo(scanner.nextLine()));
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        List<Repulo> ferohelyek = repulok;
        System.out.println("0) Összesen " + repulok.size() + " repülő adata beolvasva");
        Random randNum = new Random();
        System.out.printf("Közülük egy véletlen kiválaszott: %s",repulok.get(randNum.nextInt(repulok.size())).getTipus());

        Collections.sort(ferohelyek,(a, b) -> a.getFerohelyek() - b.getFerohelyek());
        System.out.printf("1) A legtöbb férőhellyel rendelkezik:%s (%d hely)",ferohelyek.getLast().getTipus(),ferohelyek.getLast().getFerohelyek());
        System.out.printf("\nA második legtöbb férőhellyel rendelkezik: %s (%d hely)",ferohelyek.get(ferohelyek.size()-2).getTipus(),ferohelyek.get(ferohelyek.size()-2).getFerohelyek());

        List<Repulo> kisSulyu = repulok.stream().filter(obj->obj.getSuly()<100000).toList();
        double osszSuly = 0;
        for(Repulo elem:kisSulyu){
            osszSuly+=elem.getSuly();
        }

        System.out.printf("\n2) A 10000kg súlynál kisebb gépek (%d darab) átlagsúlya: %.2f kg",kisSulyu.size(),osszSuly/kisSulyu.size());

        List<Repulo> szamNelkuli = repulok.stream().filter(obj->!obj.getTipus().matches(".*\\d.*")).toList();
        System.out.printf("\n3) Típusok amelyekben nincsen szám:");
        for(Repulo elem:szamNelkuli){
            System.out.printf(" %s,", elem.getTipus());
        }
        System.out.printf("\b");

        List<String> gyartok = repulok.stream().map(obj->obj.getTipus().split(" ")[0]).distinct().sorted().toList();
        System.out.printf("\n4) Gyártók: ");
        for(String elem:gyartok){
            System.out.printf(" %s,",elem);
        }
        System.out.printf("\b");
        String randGyarto = gyartok.get(randNum.nextInt(gyartok.size()));
        System.out.printf("\nKözüéük egy véletlenszerű gyártó: %s",randGyarto);
        List<Repulo> termekeik = repulok.stream().filter(obj->obj.getTipus().toLowerCase().contains(randGyarto.toLowerCase())).toList();
        System.out.printf("\nTermékeik:");
        for(Repulo elem:termekeik){
            System.out.printf("\n\t- %s",elem.getTipus());
        }

        List<Repulo> sokutas = repulok.stream().filter(obj->obj.getFerohelyek()>300).toList();
        List<String> sokutasStr = sokutas.stream().map(obj->obj.toString()).toList();

        try{
            Files.write(Paths.get("sokutas.txt"),sokutasStr);
            System.out.println("\n5) A 300 főnél több férőhelyű gépek adatai a sokutas.txt fájlba mentve.");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
