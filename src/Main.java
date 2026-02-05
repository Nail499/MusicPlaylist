import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static LinkedList<Song> playlist = new LinkedList<>();
    public static void main(String[] args) {
        playlist.add(new Song("Musiqi1","artist",2));
        playlist.add(new Song("Musiqi2","artist",3));
        playlist.add(new Song("Musiqi3","artist",4));
        playlist.add(new Song("Musiqi4","artist",5));
        playlist.add(new Song("Musiqi5","artist",6));

            Scanner input = new Scanner(System.in);
            String enteredName;
            System.out.println("Istediyiniz musiqinin adini daxil edin: ");
            enteredName = input.nextLine();
            moveToSong(enteredName);

            for(Song song : playlist){
                System.out.println(song);
            }
    }
    public static void moveToSong(String title){
        Song foundsong = null;

        for (Song song : playlist){
            if(song.title.equalsIgnoreCase(title)){
                foundsong = song;
                break;
            }
        }

        if(foundsong != null){
            playlist.remove(foundsong);
            playlist.addFirst(foundsong);
            System.out.println("Mahni en evvele kecirildi!");
        }else{
            System.out.println("Mahni tapilmadi");
        }

    }
}
