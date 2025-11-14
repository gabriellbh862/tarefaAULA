public class contaBancaria extends Banco{
    int Numero_Conta;
    float saldo;
    String usuario;
    private String senha;

    public contaBancaria( Usuario usuario,String senha) {
        this.Numero_Conta = n;
        this.saldo = 0;
        this.usuario = usuario;
        this.senha = senha;
    }

    public contaBancaria() {

    }

    public void add_dinheiro(float valor, String senha){
        if(senha.equals(this.senha)) {
            this.saldo += valor;
            System.out.println("O novo saldo é de :" + this.saldo + "reais");
        }else{
            System.out.println("Senha da conta incorreta");
        }

    }
    public void sacar(float valor){
        if(valor>=this.saldo){
            if(senha.equals(this.senha)){
                this.saldo-=valor;
                System.out.println("Valor de "+valor+" sacado");
                System.out.println("o novo saldo é de : "+ this.saldo+"Reais");
            }
            else{
                System.out.println("Senha da conta incorreta");
            }
        }else{
            System.out.println("Saldo indisponivel");
        }
    }
    public int getNumero_Conta() {
        return Numero_Conta;
    }

    public float getSaldo() {
        return saldo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setNumero_Conta(int numero_Conta) {
        Numero_Conta = numero_Conta;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
