
import java.util.ArrayList;

public class AutoboxingUnboxing {

    public static void main(String[] args) {

        //arraylist darf kein primitive int haben muss Integer sein

        // Eine ArrayList für Integer-Werte erstellen
        ArrayList<Integer> numbers = new ArrayList<>();

        // Eine int-Variable mit dem Wert 42 erstellen
        int value = 42;

        // Autoboxing: int wird automatisch zu Integer
        numbers.add(value);

        // Den ersten Wert aus der Liste holen
        Integer entry = numbers.get(0);

        // Unboxing: Integer wird automatisch zu int
        int result = entry;

        // Das Ergebnis ausgeben
        System.out.println("Ergebnis: " + result);
    }
}
