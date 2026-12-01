package function;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Encrypt {
    public void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("masukan yang akan di konversi: ");
        String mainKalimat = sc.nextLine();
        System.out.print("\nmasukan kunci: ");
        String key = sc.nextLine();
        int[][] hasilMain = matriksIsi(mainKalimat.split(" "));
        int[][] hasilKey = matriksIsi(key.split(" "));
        System.out.println(Arrays.deepToString(hasilMain));
        System.out.println(Arrays.deepToString(hasilKey));

        if (hasilKey[0].length != hasilMain.length) {
            throw new IllegalArgumentException(
                    "Jumlah kolom matriks kunci harus sama dengan jumlah baris matriks utama.");
        }

        int[][] hasilPerkalian = new int[hasilKey.length][hasilMain[0].length];
        for (int i = 0; i < hasilKey.length; i++) {
            for (int j = 0; j < hasilMain[0].length; j++) {
                int total = 0;
                for (int k = 0; k < hasilKey[i].length; k++) {
                    total = (total + hasilKey[i][k] * hasilMain[k][j]) % 26;
                }
                hasilPerkalian[i][j] = total;
            }
        }

        System.out.println(Arrays.deepToString(hasilPerkalian));

        StringBuilder teksEnkripsi = new StringBuilder();
        for (int[] baris : hasilPerkalian) {
            for (int nilai : baris) {
                for (char huruf = 'a'; huruf <= 'z'; huruf++) {
                    if (findingNumeric(String.valueOf(huruf)) == nilai) {
                        teksEnkripsi.append(Character.toUpperCase(huruf));
                        break;
                    }
                }
            }
        }
        System.out.println("Hasil enkripsi: " + teksEnkripsi);
    }

    public int[][] matriksIsi(String[] keyword) {
        int[][] tes = arrayMaker(keyword);
        int hasil = 0;
        for (int i = 0; i < tes.length; i++) {
            hasil += tes[i].length;
        }
        int[] faktorPengkali = findFaktor(hasil);
        int[][] matriksUtuh = new int[faktorPengkali[0]][faktorPengkali[1]];
        int[] semuaAngka = new int[hasil];
        int posisi = 0;

        for (int[] baris : tes) {
            for (int angka : baris) {
                semuaAngka[posisi++] = angka;
            }
        }

        for (int i = 0; i < matriksUtuh.length; i++) {
            for (int j = 0; j < matriksUtuh[i].length; j++) {
                matriksUtuh[i][j] = semuaAngka[i * matriksUtuh[i].length + j];
            }
        }
        return matriksUtuh;
    }

    public int[] findFaktor(int bilangan) {
        for (int i = 2; i * i <= bilangan; i++) {
            if (bilangan % i == 0) {
                return new int[] { i, bilangan / i };
            }
        }

        return new int[] { 1, bilangan };
    }

    public int[][] arrayMaker(String[] kalimat) {
        int[][] hasil = new int[kalimat.length][];

        for (int i = 0; i < kalimat.length; i++) {
            hasil[i] = new int[kalimat[i].length()];

            for (int j = 0; j < kalimat[i].length(); j++) {
                String huruf = kalimat[i].substring(j, j + 1);
                hasil[i][j] = findingNumeric(huruf);
            }
        }

        return hasil;
    }

    public int findingNumeric(String character) {
        int result = 0;
        switch (character.toLowerCase()) {
            case "a":
                result = 0;
                break;
            case "b":
                result = 1;
                break;
            case "c":
                result = 2;
                break;
            case "d":
                result = 3;
                break;
            case "e":
                result = 4;
                break;
            case "f":
                result = 5;
                break;
            case "g":
                result = 6;
                break;
            case "h":
                result = 7;
                break;
            case "i":
                result = 8;
                break;
            case "j":
                result = 9;
                break;
            case "k":
                result = 10;
                break;
            case "l":
                result = 11;
                break;
            case "m":
                result = 12;
                break;
            case "n":
                result = 13;
                break;
            case "o":
                result = 14;
                break;
            case "p":
                result = 15;
                break;
            case "q":
                result = 16;
                break;
            case "r":
                result = 17;
                break;
            case "s":
                result = 18;
                break;
            case "t":
                result = 19;
                break;
            case "u":
                result = 20;
                break;
            case "v":
                result = 21;
                break;
            case "w":
                result = 22;
                break;
            case "x":
                result = 23;
                break;
            case "y":
                result = 24;
                break;
            case "z":
                result = 25;
                break;
        }
        return result;
    }
}