import java.lang.IO.*;

void main() {
    float i = 1.0f;
    while(i <= 5.0f){
          IO.println(String.format("%.2f", i));
             i+= 0.01f;
    }
}