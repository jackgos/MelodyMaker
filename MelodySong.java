import java.util.ArrayList;


/**
 * Represents a complete melody or song in the Music Maker program.
 * A MelodySong object stores a title and a collection of MusicNote
 * objects that make up the melody.
 *
 * @author Jack Gosdin
 */


public class MelodySong{
    private String title;
    private ArrayList<MusicNote> notes;

        /**
     * Constructs a MelodySong with the specified title.
     *
     * @param title the name of the melody
     */

    public MelodySong(String title){
        this.title = title;
        notes = new ArrayList<>();
    }

        /**
     * Returns the title of the melody.
     *
     * @return the melody title
     */

    public String getTitle(){
        return title;
    }


    /**
     * Adds a note to the melody.
     *
     * @param note the MusicNote object to add
     */

    public void addNote(MusicNote note){
        notes.add(note);
    }

        /**
     * Returns the list of notes in the melody.
     *
     * @return the melody's notes
     */

    public ArrayList<MusicNote> getNotes(){
        return notes;
    }

        /**
     * Returns the number of notes currently stored
     * in the melody.
     *
     * @return the number of notes
     */

    public int getNumberOfNotes(){
        return notes.size();
    }
}