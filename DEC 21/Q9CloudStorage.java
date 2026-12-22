abstract class CloudFile {
    double sizeMb;
    static final double MAX_FILE_SIZE_MB = 1000;
    CloudFile(double sizeMb) { this.sizeMb = sizeMb; }
    boolean validate() {
        boolean valid = sizeMb > 0 && sizeMb <= MAX_FILE_SIZE_MB;
        System.out.println("File validation: " + valid); return valid;
    }
    abstract double calculateStorageCost();
    void displayCost() { if (validate()) System.out.println("Size: " + sizeMb + " MB, storage cost: " + calculateStorageCost()); }
}
class ImageFile extends CloudFile {
    ImageFile(double size) { super(size); }
    double calculateStorageCost() { return sizeMb * 0.02; }
}
class VideoFile extends CloudFile {
    VideoFile(double size) { super(size); }
    double calculateStorageCost() { return sizeMb * 0.08; }
}
class DocumentFile extends CloudFile {
    DocumentFile(double size) { super(size); }
    double calculateStorageCost() { return sizeMb * 0.01; }
}
public class Q9CloudStorage {
    public static void main(String[] args) {
        CloudFile[] files = { new ImageFile(100), new VideoFile(500), new DocumentFile(20) };
        for (CloudFile file : files) file.displayCost();
    }
}
