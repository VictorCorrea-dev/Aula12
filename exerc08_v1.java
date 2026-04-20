 import static java.lang.IO.*;

void main() {
    int valor = 0, soma = 0, media = 0;
    while (valor != -1) {
        valor = Integer.parseInt(readln("Digite um valor: "));
        if (valor == -1) {
            break;
        }
        soma += valor;
        media = (valor)
    }
    println("Média = " + media);
    println("Soma = " + soma);
    print("Fim do programa!!!");

}

