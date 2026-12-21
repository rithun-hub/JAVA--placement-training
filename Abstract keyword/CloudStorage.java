abstract class CloudFile {

    double fileSize;

    static final double MAX_FILE_SIZE = 100;

    CloudFile(double size) {
        fileSize = size;
    }

    void validateFile() {
        if (fileSize <= MAX_FILE_SIZE) {
            System.out.println("File is Valid");
        } else {
            System.out.println("File Size Exceeded");
        }
    }

    abstract void calculateStorageCost();
}

class ImageFile extends CloudFile {

    ImageFile(double size) {
        super(size);
    }

    void calculateStorageCost() {
        System.out.println("Image Storage Cost: Rs. " + (fileSize * 2));
    }
}

class VideoFile extends CloudFile {

    VideoFile(double size) {
        super(size);
    }

    void calculateStorageCost() {
        System.out.println("Video Storage Cost: Rs. " + (fileSize * 5));
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(double size) {
        super(size);
    }

    void calculateStorageCost() {
        System.out.println("Document Storage Cost: Rs. " + (fileSize * 1));
    }
}

public class CloudStorage {

    public static void main(String[] args) {

        ImageFile i = new ImageFile(10);
        VideoFile v = new VideoFile(20);
        DocumentFile d = new DocumentFile(5);

        i.validateFile();
        i.calculateStorageCost();

        System.out.println();

        v.validateFile();
        v.calculateStorageCost();

        System.out.println();

        d.validateFile();
        d.calculateStorageCost();
    }
}