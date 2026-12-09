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

    public int add(String value) {

        if (value == null) {
            return -1;
        }

        if (count == songs.length) {

            int newLength = songs.length + songs.length / 2;
            String[] newSongs = new String[newLength];

            for (int i = 0; i < songs.length; i++) {
                newSongs[i] = songs[i];
            }

            songs = newSongs;
        }


        //searching for the first empty index (else the array will have gaps)
        for (int i = 0; i < songs.length; i++) {

            if (songs[i] == null) {

                songs[i] = value;
                count++;

                return i;
            }
        }

        return -1;
    }
}
