import java.util.ArrayList;

public class StringArrayList {

    ArrayList<String> songs = new ArrayList<String>();

    int add (String value){
        if (value == null){
            return -1;
        }
        songs.add(value);
        return songs.size() - 1;
    }

    String get (int index){
        if  (index < 0 || index >= songs.size()){
            return null;
        }
        return songs.get(index);
    }
    void set (int index, String value){
        if (index < 0 || index >= songs.size() || value == null){
            return;
        }

        songs.set(index, value);
    }
    void remove(int index){
        if (index < 0 || index >= songs.size()){
            return;
        }
        songs.remove(index);
    }
    int size(){
        return songs.size();
    }

    //Aufgabe 3
    int indexOf(String value){
        if (value == null){
            return -1;
        }
        return songs.indexOf(value);
    }

    void clear() {
        songs.clear();
    }

    String[] toArray() {
        return songs.toArray(new String[0]);
    }

    boolean isEmpty() {
        return songs.isEmpty();
    }
}

