package skill4;

public class answer {

	public static void main(String[] args) {
		Final obj = new Final(100);
        obj.showMessage();
        System.out.println(" final variable value: " + obj.getNumber());

        final StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World"); 
        System.out.println(sb);

	}

}
