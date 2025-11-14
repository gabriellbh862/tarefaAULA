import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);
        int x=1;
        while (true) {

                System.out.println("Digite 1 para cadastrar cliente");
                System.out.println("Digite 2 para cadastro de conta");
                System.out.println("Digite 3 para sacar");
                System.out.println("Digite 4 para depositar");
                System.out.println("Digite 5 para encerrar conta");
                System.out.println("Digite 6 para listar clientes do banco");
                System.out.println("DIGITE SUA OPCAO ABAIXO");
                x=teclado.nextInt();
                if(x==7)
                    break;
                if(x==1){
                    Usuario usuario = new Usuario();

                    System.out.println("nome:");
                    usuario.nome=teclado.nextLine();
                    System.out.println("CPF:");
                    usuario.cpf=teclado.nextLine();
                    System.out.println("Data Nascimento");
                    usuario.dataNascimento=teclado.nextLine();
                }
                else{
                    if(x==2){
                        contaBancaria nova =new contaBancaria();
                        System.out.println("Digite o Usuario");
                        System.out.println("Digite sua senha:");
                        nova.setSenha()=;

                    }
                }
            }
    }

        }

    }

