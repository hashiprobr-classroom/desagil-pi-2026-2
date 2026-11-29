package br.edu.insper.desagil.pi.camelo;

public class Data {
    private int ano;
    private int mes;
    private int dia;

    public Data(int ano, int mes, int dia) {
        if (ano < 1970) {
            ano = 1970;
        }

        if (mes < 1) {
            mes = 1;
        } else if (mes > 12) {
            mes = 12;
        }

        int maximo = maximoDias(mes, ano);
        if (dia < 1) {
            dia = 1;
        } else if (dia > maximo) {
            dia = maximo;
        }

        this.ano = ano;
        this.mes = mes;
        this.dia = dia;
    }

    public int getAno() {
        return ano;
    }

    public int getMes() {
        return mes;
    }

    public int getDia() {
        return dia;
    }

    private boolean bissexto(int ano) {
        if (ano % 400 == 0 || (ano % 4 == 0 && ano % 100 != 0)) {
            return true;
        }
        return false;
    }

    private int maximoDias(int mes, int ano) {
        switch (mes) {
            case 1: // janeiro
            case 3: // março
            case 5: // maio
            case 7: // julho
            case 8: // agosto
            case 10: // outubro
            case 12: // dezembro
                return 31;
            case 4: // abril
            case 6: // junho
            case 9: // setembro
            case 11: // novembro
                return 30;
        }
        // fevereiro
        if (bissexto(ano)) {
            return 29;
        }
        return 28;
    }

    public int timestamp() {
        int t = 0;

        for (int a = 1970; a < ano; a++) {
            t += 365;
            if (bissexto(a)) {
                t += 1;
            }
        }

        for (int m = 1; m < mes; m++) {
            t += maximoDias(m, ano);
        }

        t += dia - 1;

        return t;
    }
}
