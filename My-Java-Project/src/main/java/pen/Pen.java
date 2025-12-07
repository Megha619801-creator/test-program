package pen;

public class Pen {
    public enum Color {
        RED("red"), GREEN("green"), BLUE("blue");
        private final String color;
        Color(String color) { this.color = color; }
        @Override public String toString() { return color; }
    }

    private Color color;
    private boolean capOn;

    public Pen() {
        this.color = Color.RED; // default color
        this.capOn = true;      // cap on by default
    }

    public Pen(Color color) {
        this.color = color;
        this.capOn = true;      // cap on by default
    }

    public void capOn() {
        this.capOn = true;
    }

    public void capOff() {
        this.capOn = false;
    }

    public void changeColor(Color color) {
        this.color = color;
    }

    public String draw() {
        return capOn ? "" : "Drawing " + color.toString();
    }
}
