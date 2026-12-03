import java.util.Scanner;
import java.util.ArrayList;
import java.util.Stack;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedList;
import java.util.Queue;

/**
 * MusicMaker is a console-based music creation program that allows
 * users to create, play, save, load, and edit simple melodies using
 * Java MIDI functionality.
 *
 * @author Jack Gosdin
 */

public class MusicMaker{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        MusicPlayer player = new MusicPlayer();
        ArrayList<MusicNote> melody = new ArrayList<>();
        Stack<MusicNote> undoStack = new Stack<>();

        Map<String, ArrayList<MusicNote>> melodyLibrary = new HashMap<>();

        Queue<MusicNote> playbackQueue = new LinkedList<>();

        int choice = 0;
        
        //MENU:

        do{
            System.out.println();
            System.out.println("MUSIC MAKER PROGRAM");
            System.out.println("PRESS 1 TO PLAY A TEST NOTE");
            System.out.println("PRESS 2 TO PLAY THE C MAJOR SCALE");
            System.out.println("PRESS 3 TO ADD NOTE TO MELODY");
            System.out.println("PRESS 4 TO PLAY MELODY");
            System.out.println("PRESS 5 TO UNDO LAST NOTE");
            System.out.println("PRESS 6 TO SAVE MELODY");
            System.out.println("PRESS 7 TO LOAD MELODY");
            System.out.println("PRESS 8 TO CHANGE INSTRUMENT");
            System.out.println("PRESS 9 TO EXIT");
            System.out.print("ENTER YOUR CHOICE: ");
            choice = input.nextInt();

            switch(choice){
                case 1:
                    System.out.println("PLAYING TEST NOTE");
                    player.playNote(60, 100, 1000);
                    break;

                case 2:
                    System.out.println("PLAYING C MAJOR SCALE");
                    System.out.println("DO RE MI FA SO LE TI DO!!!!!");
                    player.playScale();
                    break;

                case 3:
                    System.out.print("ENTER PITCH: ");
                    int pitch = input.nextInt();

                    System.out.print("ENTER VOLUME: ");
                    int volume = input.nextInt();

                    System.out.print("ENTER DURATION: ");
                    int duration = input.nextInt();

                    MusicNote newNote = new MusicNote(pitch, volume, duration);

                    melody.add(newNote);
                    undoStack.push(newNote);

                    System.out.println("NOTE ADDED");

                    break;

                case 4:
                    System.out.println("PLAYING MELODY");

                    playbackQueue.clear();
                    playbackQueue.addAll(melody);
                    
                    while(!playbackQueue.isEmpty()){
                        MusicNote currentNote = playbackQueue.remove();

                        player.playNote(currentNote.getPitch(), currentNote.getVolume(), currentNote.getDuration());
                    }

                    break;

                case 5:

                    if(!undoStack.isEmpty()){
                        MusicNote removeNote = undoStack.pop();
                        melody.remove(removeNote);

                        System.out.println("NOTE REMOVED");
                    }
                    else{
                        System.out.println("OPTION NOT AVALIABLE, PLEASE ADD A NOTE");
                    }

                    break;

                    case 6:

                    System.out.println("ENTER A NAME FOR THIS MELODY: ");
                    String saveName = input.next();

                    melodyLibrary.put(saveName, new ArrayList<>(melody));

                    System.out.println("MELODY HAS BEEN SAVED...");

                    break;

                    case 7:

                        System.out.print("ENTER MELODY NAME: ");
                        String loadName = input.next();

                        if(melodyLibrary.containsKey(loadName)){
                            melody = new ArrayList<>( melodyLibrary.get(loadName));
                        }

                        else{
                            System.out.println("MELODY DOES NOT EXIST.");
                        }

                        break;

                    case 8:
                        System.out.print("ENTER INSTRUMENT NUMBER, SOME OPTIONS INCLUDE (0 PIANO, 24 GUITAR, 40 Violin, 56 TRUMPET, 73 FLUTE): ");
                        int instrument = input.nextInt();

                        player.changeInstrument(instrument);

                        break;

                    case 9:
                    System.out.println("EXITING PROGRAM");
                    break;
                default:
                    System.out.println("INVALID CHOICE, PLEASE TRY AGAIN.");
            }
        }
        while(choice != 9);
        player.close();
        input.close();
    }
}

