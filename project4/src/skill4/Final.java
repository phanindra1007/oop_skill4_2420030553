package skill4;

public class Final {
	private final int number;

    Final(int num) {
        this.number = num;
    }

    public final void showMessage() {
        System.out.println("This is a final method.");
    }

    public int getNumber() {
        return number;
    }
}
