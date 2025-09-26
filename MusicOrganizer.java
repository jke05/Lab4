import java.util.ArrayList;

/**
 * A class to hold details of audio files.
 * 
 * @author David J. Barnes and Michael Kölling
 * @version 7.0
 */
public class MusicOrganizer
{
    // An ArrayList for storing the file names of music files.
    private ArrayList<String> files;
    private ArrayList<Book> library;
    private MusicTrack tracks;
    private ArrayList<BomboClass> cs101;
    private String favouriteTrack;
    private ArrayList<String> dates;
    
    /**
     * Create a MusicOrganizer
     */
    public MusicOrganizer()
    {
        files = new ArrayList<>();
        library = new ArrayList<>();
        tracks = new MusicTrack();
        cs101 = new ArrayList<>();
    }
    
    /**
     * Add a file to the collection.
     * @param filename The file to be added.
     */
    public void addFile(String filename)
    {
        files.add(filename);
    }
    
    /**
     * Return the number of files in the collection.
     * @return The number of files in the collection.
     */
    public int getNumberOfFiles()
    {
        return files.size();
    }
    
    /**
     * List a file from the collection.
     * @param index The index of the file to be listed.
     */
    public void listFile(int index)
    {
        if(index >= 0 && index < files.size()) {
            String filename = files.get(index);
            System.out.println(filename);
        }
    }
    
    public void addFavouriteTrack(String favouriteTrack)
    {
        files.add(favouriteTrack);
    }
    
    public void listFifthFile()
    {
        if(files.size() > 4) {
            System.out.println(files.get(4));
        } else {
            System.out.println("There are fewer than 5 files");
        }
    }
    
    public void remove3rd(int index)
    {
        dates.remove(2);
    }
    
    /**
     * Remove a file from the collection.
     * @param index The index of the file to be removed.
     */
    public void removeFile(int index)
    {
        if(index >= 0 && index < files.size()) {
            files.remove(index);
        }
    }
}
