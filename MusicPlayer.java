import javax.sound.midi.*;

/**
 * Handles all MIDI functionality for the Music Maker program.
 * This class is responsible for playing notes, changing instruments,
 * playing scales, and managing the MIDI synthesizer.
 *
 * @author Jack Gosdin
 */

public class MusicPlayer{

    private Synthesizer synthesizer;
    private MidiChannel channel;

        /**
     * Constructs a MusicPlayer object and initializes
     * the MIDI synthesizer and channel.
     */

    public MusicPlayer(){
        try{
            synthesizer = MidiSystem.getSynthesizer();
            synthesizer.open();

            channel = synthesizer.getChannels()[0];

        }
        catch(Exception e){
            System.out.println("ERROR INITIALIZING MIDI.");
        }
    }

        /**
     * Plays a MIDI note using the specified pitch,
     * volume, and duration.
     *
     * @param pitch the MIDI pitch value
     * @param volume the MIDI volume value
     * @param duration the length of the note in milliseconds
     */

    public void playNote(int pitch, int volume, int duration){
        try{
            channel.noteOn(pitch, volume);
            Thread.sleep(duration);
            channel.noteOff(pitch);
        }
        catch(Exception e){
            System.out.println("ERROR PLAYING NOTE.");
        }
    }

        /**
     * Changes the current instrument used by the MIDI channel.
     *
     * @param instrument the MIDI instrument number
     */

    public void changeInstrument(int instrument){
        channel.programChange(instrument);

    }

        /**
     * Plays a C Major scale using predefined note values.
     */

    public void playScale()
    {
        playNote(60, 100, 500);
        playNote(62, 100, 500);
        playNote(64, 100, 500);
        playNote(65, 100, 500);
        playNote(67, 100, 500);
        playNote(69, 100, 500);
        playNote(71, 100, 500);
        playNote(72, 100, 500);
    }

        /**
     * Closes the MIDI synthesizer and releases resources.
     */

    public void close(){
        synthesizer.close();
    }
}
