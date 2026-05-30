import javax.swing.JOptionPane;
import java.text.DecimalFormat;

public class CalculadoraImc {
    public static void main(String[] args){
        double peso, altura, imc;
        
        altura = Double.parseDouble(JOptionPane.showInputDialog("Digite sua altura em centímetros (Ex: 175):"));
        peso = Double.parseDouble(JOptionPane.showInputDialog("Digite seu peso em Kg (Ex: 70.5):"));
        
        altura = altura / 100;
        
        imc = peso / (altura * altura);

        DecimalFormat decimal = new DecimalFormat("0.00");
        String valorFormatado = decimal.format(imc);

        String classificacao;

        if (imc < 17) {
            classificacao = "Muito abaixo do peso";
        } else if (imc >= 17 && imc < 18.5) {
            classificacao = "Abaixo do peso";   
        } else if (imc >= 18.5 && imc < 25) {
            classificacao = "Peso normal";
        } else if (imc >= 25 && imc < 30) {
            classificacao = "Acima do peso";
        } else if (imc >= 30 && imc < 35) {
            classificacao = "Obesidade I";
        } else if (imc >= 35 && imc < 40) {
            classificacao = "Obesidade II (severa)";
        } else {
            classificacao = "Obesidade III (mórbida)";
        }

        JOptionPane.showMessageDialog(null, "Seu IMC é: " + valorFormatado + "\nClassificação: " + classificacao);
    }
}