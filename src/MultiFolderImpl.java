import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

interface Folder {

    String getName();

    String getSize();
}


interface MultiFolder extends Folder {

    List<Folder> getFolders();
}

public class MultiFolderImpl implements MultiFolder {

    private final String name;

    private final String size;

    private final List<Folder> folders;

    public MultiFolderImpl(String name, String size, List<Folder> folders) {
        this.name = name;
        this.size = size;
        this.folders = new ArrayList<>(folders);
    }

    public void addFolder(Folder folder) {
        folders.add(folder);
    }

    public void removeFolder(Folder folder) {
        folders.remove(folder);
    }

    @Override
    public List<Folder> getFolders() {
        return Collections.unmodifiableList(folders);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getSize() {
        return size;
    }

    @Override
    public String toString() {
        return "MultiFolderImpl{" +
                "name='" + name + '\'' +
                ", size=" + size +
                ", folders=" + folders +
                '}';
    }
}
