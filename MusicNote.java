/**
 * Represents a single musical note in the Music Maker program.
 * Each note contains a pitch, volume, and duration, and can be
 * compared to other notes by pitch for sorting purposes.
 *
 * @author Jack Gosdin
 */

public class MusicNote implements Comparable<MusicNote>{

    private int pitch;
    private int volume;
    private int duration;

    public MusicNote(int pitch, int volume, int duration){

        this.pitch = pitch;
        this.volume = volume;
        this.duration = duration;

        /**
     * Constructs a MusicNote object with the specified pitch,
     * volume, and duration.
     *
     * @param pitch the MIDI pitch value
     * @param volume the MIDI volume value
     * @param duration the duration of the note in milliseconds
     */

    }


    /**
     * Returns the pitch of the note.
     *
     * @return the note pitch
     */

    public int getPitch(){
        return pitch;
    }

        /**
     * Returns the volume of the note.
     *
     * @return the note volume
     */

    public int getVolume(){
        return volume;
    }

    /**
     * Returns the duration of the note.
     *
     * @return the note duration
     */

    public int getDuration(){
        return duration;
    }

    /**
     * Returns a formatted string containing the note's
     * pitch, volume, and duration.
     *
     * @return information about the note
     */
    public String noteInfo(){

        return "PITCH; " + pitch + " Volume" + volume + " duration" + duration;
    }

    @Override
    public int compareTo(MusicNote other){
        return this.pitch - other.pitch;
    }
}