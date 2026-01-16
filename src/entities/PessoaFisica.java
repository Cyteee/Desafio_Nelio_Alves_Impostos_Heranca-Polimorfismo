package entities;

public class PessoaFisica extends Contribuinte {

    private double gastosComSaude;

    public PessoaFisica(double gastosComSaude) {
        super();
        this.gastosComSaude = gastosComSaude;
    }

    public PessoaFisica(String nome, double rendaAnual, double gastosComSaude) {
        super(nome, rendaAnual);
        this.gastosComSaude = gastosComSaude;
    }

    public double getGastosComSaude() {
        return gastosComSaude;
    }

    public void setGastosComSaude(double gastosComSaude) {
        this.gastosComSaude = gastosComSaude;
    }

    @Override
    public double imposto() {
        double valorImposto;
        if (getRendaAnual() <= 20000.0) {
            valorImposto = getRendaAnual() * 0.15;
        } else {
            valorImposto = getRendaAnual() * 0.25;
        }
        valorImposto = -(getGastosComSaude() * 0.50);
        if (gastosComSaude <= 0) {
            return 0.0;
        }
        return valorImposto;
    }
}
