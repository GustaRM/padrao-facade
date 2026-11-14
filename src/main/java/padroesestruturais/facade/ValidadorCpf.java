package padroesestruturais.facade;

/** Subsistema 1: valida CPF (11 dígitos, dígitos verificadores corretos, sem sequência repetida). */
public class ValidadorCpf {

    public boolean validar(String cpf) {
        if (cpf == null || !cpf.matches("\\d{11}") || cpf.matches("(\\d)\\1{10}")) {
            return false;
        }
        return calcularDigito(cpf, 9) == Character.getNumericValue(cpf.charAt(9))
                && calcularDigito(cpf, 10) == Character.getNumericValue(cpf.charAt(10));
    }

    private int calcularDigito(String cpf, int tamanho) {
        int soma = 0;
        for (int i = 0; i < tamanho; i++) {
            soma += Character.getNumericValue(cpf.charAt(i)) * (tamanho + 1 - i);
        }
        int digito = (soma * 10) % 11;
        return digito == 10 ? 0 : digito;
    }
}
