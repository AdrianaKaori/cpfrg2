public class DocumentoUtils {

    public static String calcularDigitosCPF(String cpf9) {
        cpf9 = cpf9.replaceAll("\\D", ""); // remove tudo que não é dígito

        if (cpf9.matches("(\\d)\\1{8}")) {
            throw new IllegalArgumentException("Número inválido: todos os dígitos iguais.");
        }

        if (cpf9.length() != 9) {
            throw new IllegalArgumentException("Digite apenas os 9 primeiros dígitos do CPF");
        }

        int soma = 0;
        for (int i = 0; i < 9; i++) {
            soma += Character.getNumericValue(cpf9.charAt(i)) * (10 - i);
        }

        int resto = (soma * 10) % 11;
        if (resto == 10 || resto == 11) resto = 0;
        int digito1 = resto;

        String cpf10 = cpf9 + digito1;
        soma = 0;
        for (int i = 0; i < 10; i++) {
            soma += Character.getNumericValue(cpf10.charAt(i)) * (11 - i);
        }

        resto = (soma * 10) % 11;
        if (resto == 10 || resto == 11) resto = 0;
        int digito2 = resto;

        return cpf9 + digito1 + digito2;
    }

    public static String calcularDigitoRG(String rgSemDV) {
        rgSemDV = rgSemDV.replaceAll("\\D", "");

        if (rgSemDV.matches("(\\d)\\1+")) {
            throw new IllegalArgumentException("Número inválido: todos os dígitos iguais.");
        }

        if (rgSemDV.length() < 7 || rgSemDV.length() > 8) {
            throw new IllegalArgumentException("RG deve ter 7 ou 8 dígitos antes do dígito verificador");
        }

        int[] pesos = {2, 3, 4, 5, 6, 7, 8, 9};
        int soma = 0;
        int indexPeso = pesos.length - rgSemDV.length();

        for (int i = 0; i < rgSemDV.length(); i++) {
            soma += Character.getNumericValue(rgSemDV.charAt(i)) * pesos[indexPeso + i];
        }

        int resto = soma % 11;
        String dv;
        if (resto == 0) dv = "0";
        else if (resto == 1) dv = "X";
        else dv = String.valueOf(11 - resto);

        return rgSemDV + dv;
    }

    public static void main(String[] args) {
        try {
            System.out.println(calcularDigitosCPF("529982247")); // "52998224725"
            System.out.println(calcularDigitoRG("12345678"));    // Exemplo: "12345678X"
            System.out.println(calcularDigitoRG("12345...678")); //mesma coisa só retirar os .
            System.out.println(calcularDigitosCPF("111548111")); // "11154811182"
            System.out.println(calcularDigitosCPF("111.548/111")); //mesma coisa só que retirando os . e /
            System.out.println(calcularDigitoRG("1158")); // deve dar erro
            System.out.println(calcularDigitosCPF("111111111")); // Deve lançar erro            
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        }
        try {
            System.out.println(calcularDigitosCPF("111111111")); // Deve lançar erro            
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}
