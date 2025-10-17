import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

interface Cabinet {

    Optional<Folder> findFolderByName(String name);

    List<Folder> findFoldersBySize(String size);

    int count();
}


public class FileCabinet implements Cabinet {

    private final List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return getFlattenedFolders()
                .filter(f -> f.getName().equals(name))
                .findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return getFlattenedFolders()
                .filter(f -> f.getSize().equalsIgnoreCase(size))
                .toList();
    }

    @Override
    public int count() {
        return (int) getFlattenedFolders().count();
    }

    private Stream<Folder> getFlattenedFolders() {
        return folders.stream().mapMulti(this::mapRecursive);
    }

    private void mapRecursive(Folder folder, Consumer<Folder> downstream) {
        downstream.accept(folder);
        if (folder instanceof MultiFolder multi) {
            multi.getFolders().forEach(sub -> mapRecursive(sub, downstream));
        }
    }
}
