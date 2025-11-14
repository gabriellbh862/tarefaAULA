import java.util.ArrayList;
import java.util.List;
public class Banco {
    Usuario[] Clientes;
    int n=1;

public void cadastrarCliente(Usuario usuario){
    Clientes[n]=usuario;
    n++;
}
public void deletar_Cliente(Usuario usuario){
    int x=1;//de controle
    for (int i = 0; i < n; i++) {
        if(Clientes[i] == usuario){
            Clientes[i]=null;
            x=0;
            break;//achou
        }
    }
    if(x==1){
        System.out.println("Cliente nao encontrado");
    }else{
        System.out.println("cliente deletado");
    }
}
}
