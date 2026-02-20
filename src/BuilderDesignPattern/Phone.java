package BuilderDesignPattern;

public class Phone {
private String os;
private String processor;
private int cameraPixels;
private double price;

    public Phone(String os, String processor, int cameraPixels, double price) {
        this.os = os;
        this.processor = processor;
        this.cameraPixels = cameraPixels;
        this.price = price;
    }

    public String getOs() {
        return os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public int getCameraPixels() {
        return cameraPixels;
    }

    public void setCameraPixels(int cameraPixels) {
        this.cameraPixels = cameraPixels;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "os='" + os + '\'' +
                ", processor='" + processor + '\'' +
                ", cameraPixels=" + cameraPixels +
                ", price=" + price +
                '}';
    }
}
