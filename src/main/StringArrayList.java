package main;

import java.util.ArrayList;

// ohne import:
// java: cannot find symbol
//  symbol:   class ArrayList
//  location: class main.StringArrayList
// Kann die Klasse ArrayList nicht im Paket finden

public class StringArrayList {

    ArrayList<String> songs = new ArrayList<String>();

    public int add (String value){
        if (value == null){
            return - 1;
        }
        songs.add(value);
        return songs.size() - 1;
    }

    public String get (int index){
        if  (index < 0 || index >= songs.size()){
            return null;
        }
        return songs.get(index);
    }

    public void set (int index, String value){
        if (index < 0 || index >= songs.size() || value == null){
            return;
        }

        songs.set(index, value);
    }

    public void remove(int index){
        if (index < 0 || index >= songs.size()){
            return;
        }
        songs.remove(index);
    }

    public int size(){
        return songs.size(); //arraylist does the count
    }

    //Aufgabe 3
    public int indexOf(String value){
        if (value == null){
            return -1;
        }
        return songs.indexOf(value);
    }

    public void clear() {
        songs.clear();
    }

    public String[] toArray() {
        return songs.toArray(new String[0]); //we need to write new String[0] else the it returns a Object[]
    }

    public boolean isEmpty() {
        return songs.isEmpty();
    }
}
