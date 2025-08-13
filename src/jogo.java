import java.util.Scanner;
import java.util.Random;
public class jogo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        String [] icon = new String [] {"🍒", "🍋", "🍊", "🍇", "🔔", "💎", "7️⃣", "⭐"};
        int [] numRodada = new int [3];
        String [] finalIcon = new String [3];
        double valor, valorInicial;
        int [] cont=new int [8];

        System.out.println("""
                Bem vindo à 💸ROLETA DA SORTE!!💸
                {REGRAS}
                Preço de cada rodada=R$100
                Valores individuais:
                🍊=R$100
                🍇=R$100
                ⭐=R$500
                Valores de trios:
                3 Cerejas (🍒🍒🍒):
                    saldo: 5x a aposta.
            
                3 Limões (🍋🍋🍋):
                    saldo: 10x a aposta.
            
                3 Sinos (🔔🔔🔔):
                    saldo: 20x a aposta.
            
                3 Barras (💎💎💎):
                    saldo: 50x a aposta.
            
                3 Setes (7️⃣7️⃣7️⃣) – Jackpot:
                    saldo: 100x a aposta.
                Digite o valor que deseja apostar:""");
        valor = sc.nextDouble();
        valorInicial=valor;
        while (true) {
            System.out.println("Digite ENTER para rodar a roleta!!");
            String input = sc.nextLine();
            if (input.isEmpty()){
                break;
            }
        }
        do {
            valor-=100;
            for (int i = 0; i < 3; i++) {
                numRodada[i] = random.nextInt(20);
                if (numRodada[i] <= 3) {
                    finalIcon[i] = icon[0];
                } else if (numRodada[i] <= 6) {
                    finalIcon[i] = icon[1];
                } else if (numRodada[i] <= 9) {
                    finalIcon[i] = icon[2];
                } else if (numRodada[i] <= 12) {
                    finalIcon[i] = icon[3];
                } else if (numRodada[i] <= 14) {
                    finalIcon[i] = icon[4];
                } else if (numRodada[i] <= 16) {
                    finalIcon[i] = icon[5];
                } else if (numRodada[i] == 17) {
                    finalIcon[i] = icon[6];
                } else if (numRodada[i] <= 19) {
                    finalIcon[i] = icon[7];
                }
            }
            System.out.println("""
                     _____________________
                    | $$ROLETA DA SORTE$$ |
                    |__%s__|__%s__|__%s__|
                    """.formatted(finalIcon[0], finalIcon[1], finalIcon[2]));

            for (int i = 0; i < 3; i++) {
                switch (finalIcon[i]){
                    case "🍒":
                        cont[0] += 1;
                        break;
                    case "🍋":
                        cont[1] += 1;
                        break;
                    case "🍊":
                        cont[2] += 1;
                        break;
                    case "🍇":
                        cont[3] += 1;
                        break;
                    case "🔔":
                        cont[4] += 1;
                        break;
                    case "💎":
                        cont[5] += 1;
                        break;
                    case "7️⃣":
                        cont[6] += 1;
                        break;
                    case "⭐":
                        cont[7] += 1;
                        break;
                }
            }
            if (cont[0]==3) {
                valor=valor*5;
                System.out.println("""
                        💵$$$$$$$$$$$💸 5x 💸$$$$$$$$$$💵
                        Parábens!! Você tirou três cerejas
                        """);
            }
            if (cont[1]==3) {
                valor=valor*10;
                System.out.println("""
                        💵$$$$$$$$$$$💸 10x 💸$$$$$$$$$$💵
                        Parábens!! Você tirou três limões
                        """);
            }
            if (cont[2]==3) {
                valor+=300;
                System.out.println("""
                        💵$$$$$$$$$$$💸 +300 💸$$$$$$$$$$💵
                        Parábens!! Você tirou três laranjas
                        """);
            } else if (cont[2]==2) {
                valor+=200;
                System.out.println("""
                        💵$$$$$$$$$$$💸 +200 💸$$$$$$$$$$💵
                        Parábens!! Você tirou duas laranjas
                        """);
            } else if (cont[2]==1) {
                valor+=100;
                System.out.println("""
                        💵$$$$$$$$$$$💸 +100 💸$$$$$$$$$$💵
                        Parábens!! Você tirou uma laranja
                        """);
            }
            if (cont[3]==3) {
                valor+=300;
                System.out.println("""
                        💵$$$$$$$$$$$💸 +300 💸$$$$$$$$$$💵
                        Parábens!! Você tirou três uvas
                        """);
            } else if (cont[3]==2) {
                valor+=200;
                System.out.println("""
                        💵$$$$$$$$$$$💸 +200 💸$$$$$$$$$$💵
                        Parábens!! Você tirou duas uvas
                        """);
            } else if (cont[3]==1) {
                valor+=100;
                System.out.println("""
                        💵$$$$$$$$$$$💸 +100 💸$$$$$$$$$$💵
                        Parábens!! Você tirou uma uva
                        """);
            }
            if (cont[4]==3) {
                valor=valor*20;
                System.out.println("""
                        💵$$$$$$$$$$$💸 20x 💸$$$$$$$$$$💵
                        Parábens!! Você tirou três sinos
                        """);
            }
            if (cont[5]==3) {
                valor=valor*50;
                System.out.println("""
                        💵$$$$$$$$$$$💸 50x 💸$$$$$$$$$$💵
                        Parábens!! Você tirou três diamantes
                        """);
            }
            if (cont[6]==3) {
                valor=valor*100;
                System.out.println("""
                        💵$$$$$$$$$$$💸 100x 💸$$$$$$$$$$💵
                        Parábens!! Você tirou três 7's
                        """);
            }
            if (cont[7]==3) {
                valor+=1500;
                System.out.println("""
                        💵$$$$$$$$$$$💸 +1500 💸$$$$$$$$$$💵
                        Parábens!! Você tirou três estrelas
                        """);
            } else if (cont[7]==2) {
                valor+=1000;
                System.out.println("""
                        💵$$$$$$$$$$$💸 +1000 💸$$$$$$$$$$💵
                        Parábens!! Você tirou duas estrelas
                        """);
            } else if (cont[7]==1) {
                valor += 500;
                System.out.println("""
                        💵$$$$$$$$$$$💸 +500 💸$$$$$$$$$$💵
                        Parábens!! Você tirou uma estrela
                        """);
            }
            for (int i=0;i<8;i++){
                cont[i]=0;
            }
            System.out.println("""
                    Seu saldo atual é de %.2f""".formatted(valor));
            System.out.println("Deseja parar? Se sim digite (Sim), caso não, continue rodando clincando ENTER!!");
            String input = sc.nextLine();
            if (!input.isEmpty()){
                break;
            }
        }while(true);
        if (valor>valorInicial) {
            System.out.println("""
                    Parabéns!! Você aplicou R$ %.2f e lucrou R$ %.2f!😁😁""".formatted(valorInicial, valor-valorInicial));
        } else if (valor<0) {
            System.out.println("""
                    Que pena!! Você ficou com o saldo negativo😭
                    Pague o valor ao cassino.""");
        } else if (valor<valorInicial) {
            System.out.println("""
                    Infelizmente você não teve lucro😔
                    Você teve R$ %.2f em perdas!!""".formatted(valorInicial-valor));
        }

        System.out.println(String.format("Seu saldo final foi de R$ %.2f", valor));
    }
}
