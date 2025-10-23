import java.util.ArrayList;
import java.util.List;

public class Sistema {

    List<Funcionarios> people = new ArrayList<>();
    private Funcionarios atual = null;

    public void add(String pessoa) {
        people.add(new Funcionarios(pessoa));
        System.out.println("funcionario " + pessoa + " adicionado com sucesso!\n");
    }

    public void all() {
        for (Funcionarios funcionario : people) {
            System.out.println(funcionario.getNome());
        }
    }

    public void busca(String nome) {
        boolean encontrado = false;
        for (Funcionarios funcionario : people) {
            if (funcionario.getNome().equals(nome)) {
                atual = funcionario;
                System.out.println(atual.toString());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("funcionário não encontrado!\n");
        }
    }

    public void defSalario(double valor) {
        if (atual != null) {
            atual.setSalario(valor);
        } else {
            System.out.println("Nenhum funcionário selecionado.");
        }
    }

    public void defVendas(double valor) {
        if (atual != null) {
            atual.setSalario(valor);
        } else {
            System.out.println("Nenhum funcionário selecionado.");
        }
    }

    public void info() {
        if (atual != null) {
            System.out.println(atual.toString());
        } else {
            System.out.println("Nenhum funcionário selecionado.");
        }
    }

    public void remove(String nome) {
        Funcionarios paraRemover = null;
        for (Funcionarios funcionario : people) {
            if (funcionario.getNome().equals(nome)) {
                paraRemover = funcionario;
                break;
            }
        }
        if (paraRemover != null) {
            people.remove(paraRemover);
            System.out.println("Funcionário " + nome + " removido com sucesso.");
        } else {
            System.out.println("Funcionário não encontrado para remoção.");
        }
    }

}