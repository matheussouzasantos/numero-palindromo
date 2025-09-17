/*
	Pontifícia Universidade Católica de Góias
	Goiânia, ** de ** de 2025
	Matéria: Laboratório de Programação
	Curso: Análise e Desenvolvimento de Sistemas
	Aluno: Matheus Souza Santos
	Matrícula: 2025.2.0120.0035-8
*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, d1, d2, d3, d4, d5, resto;
        String mensagem;

        System.out.println("***** VERIFICAÇÃO DE PALÍNDROMO *****\n");
        System.out.println("Digite um número de 5 dígitos (ex: 12345)");
        num = sc.nextInt();

        if (num >= 10000 && num <= 99999) {
            d1 = num / 10000;
            resto = num % 10000;
            d2 = resto / 1000;
            resto = resto % 1000;
            d3 = resto / 100;
            resto = resto % 100;
            d4 = resto / 10;
            d5 = resto % 10;

            if (d1 == d5 && d2 == d4) {
                mensagem = "O número %d é um palíndromo";
            } else {
                mensagem = "O número %d não é um palíndromo";
            }
            System.out.printf(mensagem, num);
        } else {
            System.out.println("O número digitado não atende aos requisitos");
        }
    }
}