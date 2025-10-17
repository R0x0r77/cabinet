import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Folder thriller = new MultiFolderImpl("thriller", "SMALL", new ArrayList<>());
        Folder sciFi = new MultiFolderImpl("sci-fi", "LARGE", new ArrayList<>());
        Folder drama = new MultiFolderImpl("drama", "MEDIUM", new ArrayList<>());

        MultiFolderImpl moviesA = new MultiFolderImpl("movies - 2015", "LARGE", List.of(thriller));
        MultiFolderImpl moviesB = new MultiFolderImpl("movies - 2013", "MEDIUM", List.of(drama));
        MultiFolderImpl movies = new MultiFolderImpl("Movies", "LARGE", List.of(moviesA, moviesB));

        FileCabinet cabinet = new FileCabinet(List.of(sciFi, movies));

        moviesB.addFolder(new MultiFolderImpl("fantasy", "SMALL", new ArrayList<>()));

        System.out.println(cabinet.findFolderByName("movies - 2015")
                .orElseThrow());
        System.out.println(cabinet.findFoldersBySize("SMALL"));
        System.out.println("Total folder count: " + cabinet.count());
    }
}
