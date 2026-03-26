package Dominio;

public class Dados {
    private String nome;
    private String CPF;
    private Double peso;
    private Double altura;

    public Dados(){

    }


    public String getNome() {
        return nome;
    }

    public String getCPF() {
        return CPF;
    }

    public Double getPeso() {
        return peso;
    }

    public Double getAltura() {
        return altura;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }
    public Double calcularIMC() {
        return peso / (altura * altura);
    }

    @Override
    public String toString() {
        return
                "Nome: " + nome +
                ", CPF: " + CPF +
                ", Peso: " + peso +
                ", Altura: " + altura +
                ", IMC: " + calcularIMC() +
                ", Situação: " + status();
    }

    public String status() {
        Double imc = calcularIMC();
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc > 18.5 && imc < 24.9) {
            return "Saudável";
        } else if (imc > 25 && imc < 29.9) {
            return "Sobrepeso";
        }
        else if (imc > 30 && imc < 39.9){
            return "Obesidade";
        }
        else {
            return "Obesidade grau II";
        }



    }
}


