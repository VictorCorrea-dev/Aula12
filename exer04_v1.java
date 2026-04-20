 import static java.lang.IO.*;

void main() {
    int i = 1;
    int soma = 0;
    while(i <= 50){
        soma += i;
        i++;
    }
    print("Soma = " + soma);
}