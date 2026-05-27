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

        if (imc < 18.5) {
            classificacao = "Abaixo do peso";
        } else if (imc >= 18.5 && imc < 25.0) {
            classificacao = "Peso normal";
        } else if (imc >= 25.0 && imc < 30.0) {
            classificacao = "Sobrepeso I";
        } else if (imc >= 30.0 && imc < 39.9) {
            classificacao = "Obesidade II";
        } else {
            classificacao = "Obesidade Grave III";
        }

        JOptionPane.showMessageDialog(null, "Seu IMC é: " + valorFormatado + "\nClassificação: " + classificacao);
    }
}