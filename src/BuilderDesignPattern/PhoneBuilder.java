package BuilderDesignPattern;

public class PhoneBuilder {
    private String os;
    private String processor;
    private int cameraPixels;
    private double price;

    public Phone getPhone() {
        return new Phone(os,processor,cameraPixels,price);
    }

    public void setOs(String os) {
        this.os = os;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public void setCameraPixels(int cameraPixels) {
        this.cameraPixels = cameraPixels;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
