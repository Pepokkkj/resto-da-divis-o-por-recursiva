import javax.swing.JOptionPane;
public class ex2reclist2 {
public static int resto(int dividendo, int divisor) {
        
        if (divisor == 0) {
            throw new ArithmeticException("Divisão por zero não é permitida.");
        }

        if (dividendo < 0) {
            return resto(-dividendo, divisor);
        }
        
        if (divisor < 0) {
            return resto(dividendo, -divisor);
        }

        if (dividendo < divisor) {
            return dividendo;
        }

        return resto(dividendo - divisor, divisor);
    }

    public static void main(String[] args) {
        int dividendo = Integer.parseInt(JOptionPane.showInputDialog("me fale o valor"));
        int divisor = Integer.parseInt(JOptionPane.showInputDialog("me fale o valor"));
        
        System.out.println("Resto: " + resto(dividendo, divisor));
    }
}