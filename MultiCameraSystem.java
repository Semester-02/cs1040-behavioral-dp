import java.util.Observable;
import java.util.Observer;
import java.util.Random;

// Helper class for the application
class Image {
    private String metadata;

    public Image(String metadata) {
        this.metadata = metadata;
    }

    public void show() {
        System.out.println(metadata);
    }
}

@SuppressWarnings("deprecation")
class Camera extends Thread implements Observer {
    private String id;
    private int seqno;

    public Camera(String id) {
        this.id = id;
        seqno = 0;
    }

    // Public method invoked by the Observable subject on state change
    public void update(Observable obs, Object obj) {
        if (((ImageProcessor) obs).capture()) {
            seqno++;
            ((ImageProcessor) obs).load(new Image(id + " " + seqno));
            ((ImageProcessor) obs).release();
        }
    }

    public void run() {
    }
}

@SuppressWarnings("deprecation")
class ImageProcessor extends Observable {
    private Random rand;
    private boolean available;

    public ImageProcessor() {
        rand = new Random();
        available = true;
    }

    public void load(Image img) {
        img.show();
        for (int i = 0; i < rand.nextInt(100000); i++) {
            System.out.print("");
        }
    }

    // Triggers asynchronous events
    public void process() {
        if (rand.nextInt(10) < 5) {
            setChanged();
            notifyObservers();
        }
    }

    public synchronized boolean capture() {
        if (available) {
            available = false;
            return true;
        } else {
            return false;
        }
    }

    public void release() {
        if (!available) {
            available = true;
        } else {
            System.out.println("Fatal error");
        }
    }
}

// Test application
@SuppressWarnings("deprecation")
public class MultiCameraSystem {
    public static void main(String[] args) {
        ImageProcessor imgsvr = new ImageProcessor();
        int cameraCount = 5;
        Camera[] cams = new Camera[cameraCount];
        for (int i = 0; i < cameraCount; i++) {
            cams[i] = new Camera("CAM" + i);
        }
        for (int i = 0; i < cameraCount; i++) {
            imgsvr.addObserver(cams[i]);
        }
        for (int i = 0; i < cameraCount; i++) {
            cams[i].start();
        }
        for (int i = 0; i < 10; i++) {
            imgsvr.process();
        }
    }
}
