package Concessionaria;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Estoque estoque = new Estoque();
    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Venda> vendas = new ArrayList<>();
    public static void main (String[] args) {

        int opcao;

        do {
            System.out.println("\n===== TECH & PLAY =====");
            System.out.println("1 - Cadastrar veiculo");
            System.out.println("2 - Cadastrar cliente");
            System.out.println("3 - Listar veiculos");
            System.out.println("4 - Listar clientes");
            System.out.println("5 - Editar veiculo");
            System.out.println("6 - Editar cliente");
            System.out.println("7 - Excluir veiculo");
            System.out.println("8 - Excluir cliente");
            System.out.println("9 - Realizar venda");
            System.out.println("10 - Historico de vendas");

            System.out.println("0 - Sair");

            System.out.println("Escolha uma opçao: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("=== CADASTRO DE VEICULOS ===");

                    System.out.println("Digite o tipo do veiculo (Carro ou Moto):");
                    String tipo = scanner.nextLine();

                    System.out.println("Digite o modelo:");
                    String modelo = scanner.nextLine();

                    System.out.println("Digite o fabricante:");
                    String fabricante = scanner.nextLine();

                    System.out.println("Digite o ano de fabricacao:");
                    int ano;
                    try {
                        ano = Integer.parseInt(scanner.nextLine());
                        if (ano < 1886 || ano > 2027) {
                            System.out.println("Ano de fabricacao invalido!");
                            break;

                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: digite um ano usando apenas numeros.");
                        break;
                    }

                    System.out.println("Digite o status (Disponivel):");
                    String status = scanner.nextLine();

                    System.out.println("Possui central multmidia? (s/n):");
                    boolean central = scanner.nextLine().equalsIgnoreCase("s");

                    System.out.println("Possui Bluetooth? (s/n):");
                    boolean bluetooth = scanner.nextLine().equalsIgnoreCase("s");
                    System.out.println("Possui entretenimento? (s/n):");
                    boolean entretenimento = scanner.nextLine().equalsIgnoreCase("s");
                    Veiculo novoVeiculo = null;
                    if (tipo.equalsIgnoreCase("Carro")) {
                        System.out.println("Digite a quantidade de portas:");
                        int portas = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("Digite o tipo de combustivel:");
                        String combustivel = scanner.nextLine();

                        novoVeiculo = new Carro(
                                modelo,
                                fabricante,
                                ano,
                                tipo,
                                status,
                                central,
                                bluetooth,
                                entretenimento,
                                portas,
                                combustivel
                        );
                        } else if (tipo.equalsIgnoreCase("Moto")) {

                        System.out.println("Digite as cilindradas:");
                        int cilindradas = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("Digite  a categoria da moto:");
                        String categoria = scanner.nextLine();

                        System.out.println("Possui painel digital? (s/n):");
                        boolean painelDigital = scanner.nextLine().equalsIgnoreCase("s");

                        System.out.println("Possui partida Eletrica? (s/n)");
                        boolean partidaEletrica = scanner.nextLine().equalsIgnoreCase("s");

                        System.out.println("Possui ABS? (s/n);");
                        boolean abs = scanner.nextLine(). equalsIgnoreCase("s");

                        System.out.println("Possui controle de tracao? (s/n):");
                        boolean controleDeTracao =scanner.nextLine().equalsIgnoreCase("s");

                        novoVeiculo = new Moto(
                                modelo,
                                fabricante,
                                ano,
                                tipo,
                                status,
                                central,
                                bluetooth,
                                entretenimento,
                                cilindradas,
                                categoria,
                                painelDigital,
                                partidaEletrica,
                                abs,
                                controleDeTracao
                        );
                    } else {
                        System.out.println("Tipo de veiculo invalido!");
                    }
                    if (novoVeiculo != null) {
                        estoque.adiconarVeiculo(novoVeiculo);
                        System.out.println("Veiculo cadastrado com sucesso");
                    }

                    break;

                case 2:
                    System.out.println("==== CADASTRO DE CLIENTE ====");

                    System.out.println("Digite o nome:");
                    String nome = scanner.nextLine();

                    System.out.println("Digite o CPF (somente 11 numeros):");
                    String cpf = scanner.nextLine();
                    try {
                        if (!cpf.matches("\\d{11}")) {
                            throw new IllegalArgumentException("CPF invalido!");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: informe um CPF com 11 numeros.");
                        break;
                    }

                    System.out.println("Digite o telefone:");
                    String telefone = scanner.nextLine();

                    System.out.println("Digite o email:");
                    String email = scanner.nextLine();

                    System.out.println("Digite a data de nascimento:");
                    String dataNascimento = scanner.nextLine();

                    System.out.println("Digite o endereco:");
                    String endereco = scanner.nextLine();

                    System.out.println("Digite a cidade:");
                    String cidade = scanner.nextLine();

                    System.out.println("Digite o estado");
                    String estado = scanner.nextLine();

                    Cliente novoCliente = new Cliente(
                            nome,
                            cpf,
                            telefone,
                            email,
                            dataNascimento,
                            endereco,
                            cidade,
                            estado
                    );

                    clientes.add(novoCliente);

                    System.out.println("Cliente cadastrado com sucesso");
                    break;

                case 3:
                    System.out.println("=== VEICULOS CADASTRADOS ===");

                    if (estoque.contarVeiculos() == 0) {
                        System.out.println("Nenhum veiculo cadastrado.");
                    } else {


                    for (Veiculo veiculo : estoque.listarVeiculos()) {
                        System.out.println(veiculo.exibirDetalhes());
                        System.out.println("------------------------------");
                    }
                    }


                    break;

                case 4:
                    System.out.println("=== CLIENTES CADASTRADOS===");

                    if (clientes.isEmpty()) {
                        System.out.println("Nenhum cliente cadastrado.");
                    } else {
                        for (Cliente cliente : clientes) {
                            System.out.println("Nome: " + cliente.getNome());
                            System.out.println("CPF: " + cliente.getCpf());
                            System.out.println("Telefone: " + cliente.getTelefone());
                            System.out.println("Email: " + cliente.getEmail());
                            System.out.println("Data de nascimento: " + cliente.getDataNascimento());
                            System.out.println("Endereco: " + cliente.getEndereco());
                            System.out.println("Cidade: " + cliente.getCidade());
                            System.out.println("Estado: " + cliente.getEstado());
                        }
                    }

                    break;

                case 5:
                    System.out.println("==== EDITAR VEICULO====");

                    System.out.println("Digite o modelo do veiculo que deseja editar:");
                    String modeloBusca = scanner.nextLine();

                    Veiculo veiculoEditar = estoque.buscarPorModelo(modeloBusca);

                    if (veiculoEditar == null) {
                        System.out.println("Veiculo nao encontrado:");
                    } else {
                        System.out.println("Digite o novo modelo:");
                        veiculoEditar.setModelo(scanner.nextLine());

                        System.out.println("Digite o novo fabricante:");
                        veiculoEditar.setFabricante(scanner.nextLine());

                        System.out.println("Digite o novo ano de fabricacao:");
                        veiculoEditar.setAnoFabricacao(scanner.nextInt() );
                        scanner.nextLine();

                        System.out.println("Digite o novo tipo:");
                        veiculoEditar.setTipo(scanner.nextLine());

                        System.out.println("Digite o novo status:");
                        veiculoEditar.setStatus(scanner.nextLine());

                        System.out.println("Veiculo atualizado com sucesso!");

                    }

                    break;

                case 6:
                    System.out.println("==== EDITAR CLIENTE====");

                    System.out.println("Digite o CPF do cliente que deseja editar:");
                    String cpfBusca = scanner.nextLine();

                    Cliente clienteEditar = null;

                    for (Cliente cliente : clientes) {
                        if (cliente.getCpf().equals(cpfBusca)) {
                            clienteEditar = cliente;
                            break;
                        }
                    }

                    if (clienteEditar == null) {
                        System.out.println("cliente nao encontrado.");
                    } else {
                        System.out.println("Digite o novo nome");
                        clienteEditar.setNome(scanner.nextLine());

                        System.out.println("Digite o novo telefone:");
                        clienteEditar.setTelefone(scanner.nextLine());

                        System.out.println("Digite o novo emaail:");
                        clienteEditar.setEmail(scanner.nextLine());

                        System.out.println("Digite a nova data de nascimento");
                        clienteEditar.setDataNascimento(scanner.nextLine());

                        System.out.println("Digite o novo endereco:");
                        clienteEditar.setEndereco(scanner.nextLine());

                        System.out.println("Digite a nova cidade:");
                        clienteEditar.setCidade(scanner.nextLine());

                        System.out.println("Digite o novo estado:");
                        clienteEditar.setEstado(scanner.nextLine());

                        System.out.println("Cliente atualizado com sucesso!");

                    }

                    break;

                case 7:
                    System.out.println("==== EXCLUIR VEICULO====");

                    System.out.println("Digite o modelo do veiculo que deseja excluir:");
                    String modeloExcluir = scanner.nextLine();

                    Veiculo veiculoExcluir =estoque.buscarPorModelo(modeloExcluir);

                    if (veiculoExcluir == null) {
                    System.out.println("Veiculo nao encontrado.");
                } else {
                    System.out.println("Veiculo encontrado: " + veiculoExcluir.getModelo());

                    System.out.println("Deseja realmente excluir? s/n");
                    String confirmacao = scanner.nextLine();

                    if (confirmacao.equalsIgnoreCase("s")) {
                        estoque.removerVeiculo(veiculoExcluir);
                        System.out.println("Veiculo excluido com sucesso!");
                    } else {
                        System.out.println("Exclusao cancelada.");
                    }

                }

                break;

                case 8:
                    System.out.println(("==== EXCLUIR CLIENTE ===="));

                    System.out.println("Digite o CPF do cliente que deseja excluir:");
                    String cpfExcluir = scanner.nextLine();

                    Cliente clienteExcluir = null;

                    for (Cliente cliente : clientes) {
                        if (cliente.getCpf().equals(cpfExcluir)) {
                            clienteExcluir = cliente;
                            break;
                        }
                    }
                    if (clienteExcluir == null) {
                        System.out.println("Cliente nao encontrado.");
                    } else {
                        System.out.println("Cliente encontrado: " + clienteExcluir.getNome());

                        System.out.println("Deseja realmente excluir? (s/n)");
                        String confirmacao = scanner.nextLine();

                        if (confirmacao.equalsIgnoreCase("s")) {
                            clientes.remove(clienteExcluir);
                            System.out.println("Cliente excliuido com sucesso!");
                        } else {
                            System.out.println("Exclusao cancelada.");
                        }
                    }
                    break;

                case 9:
                    System.out.println("==== REALIZAR VENDA ====");

                    System.out.println("Digitr o modelo do veiculo:");
                    String modeloVenda = scanner.nextLine();

                    Veiculo veiculoVenda = estoque.buscarPorModelo(modeloVenda);

                    if (veiculoVenda == null) {
                        System.out.println("Veiculo nao encontrado.");
                    } else if (!estoque.veiculoDisponivel(veiculoVenda)) {
                        System.out.println("Este veiculo nao esta disponivel para venda.");
                    } else {
                        System.out.println("Veiculo encontrado: " + veiculoVenda.getModelo());
                        System.out.println("Fabricante: " + veiculoVenda.getFabricante());
                        System.out.println("Digite o CPF do cliente:");
                        String cpfVenda = scanner.nextLine();

                        Cliente clienteVenda = null;

                        for (Cliente cliente : clientes) {
                            if (cliente.getCpf().equals(cpfVenda)) {
                                clienteVenda = cliente;
                                break;
                            }
                        }
                        if (clienteVenda == null) {
                            System.out.println("Cliente nao encontrado.");
                        } else {
                            System.out.println("Cliente encontrado: " + clienteVenda.getNome());

                            System.out.println("Digite a data da venda:");
                            String dataVenda = scanner.nextLine();

                            System.out.println("Digite o valor da venda:");
                            double valorVenda = scanner.nextDouble();
                            scanner.nextLine();

                            System.out.println("Digite a forma de pagamento:");
                            String formaPagamento = scanner.nextLine();

                            System.out.println("Digite o numero da venda:");
                            int numeroVenda = scanner.nextInt();
                            scanner.nextLine();

                            System.out.println("Digite o status do pagamento:");
                            String statusPagamento = scanner.nextLine();

                            Venda novaVenda = new  Venda(
                                    veiculoVenda,
                                    clienteVenda,
                                    dataVenda,
                                    valorVenda,
                                    formaPagamento,
                                    numeroVenda,
                                    statusPagamento
                            );
                            vendas.add(novaVenda);

                            estoque.marcarComoVendido(modeloVenda);

                            System.out.println("Venda registrada com sucesso.");
                            System.out.println("Veiculo atualizado para vendido.");
                        }
                    }

                case 10:
                    System.out.println("==== HISTORICO DE VENDAS ====");

                    if (vendas.isEmpty()) {
                        System.out.println("Nenhuma  venda registrada.");
                    } else {
                        for (Venda venda : vendas) {
                            System.out.println("Numero da venda: " + venda.getNumeroVenda());
                            System.out.println("Veiculo: " + venda.getVeiculo().getModelo());
                            System.out.println("Cliente: " + venda.getCliente().getNome());
                            System.out.println("Data: " + venda.getDataVenda());
                            System.out.println("Valor: R$ " + venda.getValorVenda());
                            System.out.println("Pagamento: " + venda.getFormaPagamento());
                            System.out.println("Status: " + venda.getStatusPagamento());
                            System.out.println("--------------------------------");
                        }
                    }

                        break;


                default:
                    System.out.println("Opcao selecionada: + opcao");
                    break;
            }

        } while (opcao != 0);
    }
}
