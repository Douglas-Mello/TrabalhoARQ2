import java.io.*;

class Leitor {

    // Registradores (armazenam valores de X e Y)
    int a = -1;
    int b = -1;
    public enum Opcode{ //lISTA DQ É ACEITO
        CopiaA,
        CopiaB,
        AxB,
        nAxnB,
        AeBn,
        nB,
        nAonB,
        nA,
        AonB,
        UmL,
        ZeroL,
        AeB,
        nAeB,
        AenB,
        AoB,
        nAenB;
    }
    public void lerArquivo() {

        try (
                // Abre arquivo que vai ler
                BufferedReader br = new BufferedReader(new FileReader("src/testeula.ula"));
                // Cria arquivo de saída
                BufferedWriter bw = new BufferedWriter(new FileWriter("testeula.hex"))
        ) {

            String linha; // Variavel para ler a linha

            // Lê linha por linha
            while ((linha = br.readLine()) != null) {

                String linhaLimpa = linha.trim(); // remove espaços

                // Ignora linha vazia
                if (linhaLimpa.isEmpty()) continue;

                // Ignora marcador de início
                if (linhaLimpa.equalsIgnoreCase("inicio:")) continue;

                // Para no fim do programa
                if (linhaLimpa.equalsIgnoreCase("fim.")) break;

                // Só processa linhas válidas com ;
                if (!linhaLimpa.endsWith(";"))
                    continue; // vê se a linha não terminar com ; caso seja verdade pula a linha

                // Remove ; e espaços
                linhaLimpa = linhaLimpa.substring(0, linhaLimpa.length() - 1); // divide a linha como se fosse um array de char
                linhaLimpa = linhaLimpa.replace(" ", "");//tira todos os espaços da linha


                // X (atribui valor ao registrador A)
                if (linhaLimpa.startsWith("X=")) {
                    try {
                        int valor = Integer.parseInt(linhaLimpa.substring(2));

                        // Verifica se está no intervalo válido (0-15)
                        if (valor >= 0 && valor <= 15) {
                            a = valor;
                        }

                    } catch (Exception e) {
                        // não faz nada → mantém valor anterior
                    }
                    continue;
                }

                // Y (atribui valor ao registrador B)

                if (linhaLimpa.startsWith("Y=")) {
                    try {
                        int valor = Integer.parseInt(linhaLimpa.substring(2));

                        // Verifica intervalo válido
                        if (valor >= 0 && valor <= 15) {
                            b = valor;
                        }
                    } catch (Exception e) {
                        // não faz nada → mantém valor anterior
                    }
                    continue;
                }

                // W (executa operação)

                if (linhaLimpa.startsWith("W=")) {

                    String operacao = linhaLimpa.substring(2).trim(); // pega operação

                    // Só executa se A e B forem válidos
                    if (a < 0 || b < 0) continue;

                    Opcode op;

                    try {
                         op = Opcode.valueOf(operacao); // converte para enum
                    } catch (Exception e) {
                        continue; // operação inválida
                    }

                    String opcode;

                    // TRADUZ O OPCODE PARA HEXA
                    switch (op) {
                        case CopiaA:
                            opcode = "0";
                            break;
                        case CopiaB:
                            opcode = "1";
                            break;
                        case AxB:
                            opcode = "2";
                            break;
                        case nAxnB:
                            opcode = "3";
                            break;
                        case AeBn:
                            opcode = "4";
                            break;
                        case nB:
                            opcode = "5";
                            break;
                        case nAonB:
                            opcode = "6";
                            break;
                        case nA:
                            opcode = "7";
                            break;
                        case AonB:
                            opcode = "8";
                            break;
                        case UmL:
                            opcode = "9";
                            break;
                        case ZeroL:
                            opcode = "A";
                            break;
                        case AeB:
                            opcode = "B";
                            break;
                        case nAeB:
                            opcode = "C";
                            break;
                        case AenB:
                            opcode = "D";
                            break;
                        case AoB:
                            opcode = "E";
                            break;
                        case nAenB:
                            opcode = "F";
                            break;
                        default:
                            continue;
                    }

                    // Converte A e B para HEX
                    String hexA = Integer.toHexString(a).toUpperCase();
                    String hexB = Integer.toHexString(b).toUpperCase();

                    // Escreve no formato: A B Opcode
                    bw.write(hexA + hexB + opcode);
                    bw.newLine(); // quebra de linha
                }
            }

            // Confirma sucesso
            System.out.println("Arquivo testeula.hex gerado com sucesso!");

        } catch (IOException e) {
            // Trata erro de arquivo
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Leitor leitor = new Leitor();
        leitor.lerArquivo();
    }
}