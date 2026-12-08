public class StringArray {

    String[] songs = new String[10];
    int count = 0;

    String get(int index) {
        if (index < 0 || index >= songs.length) {
            return null;
        }

        return songs[index];
    }

    void set(int index, String value) {
        if (index < 0 || index >= songs.length || value == null) {
            return;
        }

        if (songs[index] == null) {
            count++;
        }

        songs[index] = value;
    }

    int size() {
        return count;
    }

    void remove(int index) {
        if (index < 0 || index >= songs.length) {
            return;
        }

        if (songs[index] != null) {
            songs[index] = null;
            count--;
        }
    }
}