import java.util.ArrayList;
import java.util.List;


interface FileSystemComponent {
    void display(String indent);
}

class FileLeaf implements FileSystemComponent {
    private final String name;

    public FileLeaf(String name) {
        this.name = name;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "- File: " + name);
    }
}

class FolderComposite implements FileSystemComponent {
    private final String name;
    private final List<FileSystemComponent> children = new ArrayList<>();

    public FolderComposite(String name) {
        this.name = name;
    }

    public void add(FileSystemComponent component) {
        children.add(component);
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "+ Folder: " + name);
        for (FileSystemComponent child : children) {
            child.display(indent + "  ");
        }
    }
}

public class CompositeDemo {
    public static void main(String[] args) {
        FolderComposite root = new FolderComposite("root");
        root.add(new FileLeaf("readme.txt"));

        FolderComposite src = new FolderComposite("src");
        src.add(new FileLeaf("Main.java"));
        src.add(new FileLeaf("Utils.java"));

        root.add(src);
        root.display("");
    }
}
