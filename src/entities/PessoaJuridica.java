package entities;

public class PessoaJuridica extends Contribuinte{

    private Integer funcionarios;

    public PessoaJuridica(Integer funcionarios) {
        super();
        this.funcionarios = funcionarios;
    }

    public PessoaJuridica(String nome, double rendaAnual, Integer funcionarios) {
        super(nome, rendaAnual);
        this.funcionarios = funcionarios;
    }

    public Integer getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(Integer funcionarios) {
        this.funcionarios = funcionarios;
    }

    @Override
    public double imposto(){
        if (funcionarios >= 10) {
            return getRendaAnual() * 0.16;
        }
        else {
            return getFuncionarios() * 0.14;
        }
    }
}
