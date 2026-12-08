package aufgabe1;

public class StringArray {

    String [] songs = new String[10];

    String get (int index) {
        if (index < 0 || index >= songs.length){
            return null;
        }
        return songs[index];
    }

    void set (int index, String value) {
        if (index < 0 || index >= songs.length || value == null) {
            return;
        }
    }

    int size () {
        return 0;
    }

    void remove (int index) {

    }
























}
