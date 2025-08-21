package br.com.testeiniflex;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Principal {

    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final NumberFormat NF = NumberFormat.getNumberInstance(new Locale("pt","BR"));
    private static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");

    public static void main(String[] args) {
        NF.setMinimumFractionDigits(2);
        NF.setMaximumFractionDigits(2);

        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria",   LocalDate.of(2000,10,18), bd("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João",    LocalDate.of(1990,5,12),  bd("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio",    LocalDate.of(1961,5,2),   bd("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel",  LocalDate.of(1988,10,14), bd("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice",   LocalDate.of(1995,1,5),   bd("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor",  LocalDate.of(1999,11,19), bd("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur",  LocalDate.of(1993,3,31),  bd("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura",   LocalDate.of(1994,7,8),   bd("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003,5,24),  bd("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena",  LocalDate.of(1996,9,2),   bd("2799.93"), "Gerente"));

        System.out.println("Inserir todos os funcionários, na mesma ordem e informações da tabela:");
        imprimirLista(funcionarios);

        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getNome().equalsIgnoreCase("João")) {
                funcionarios.remove(i);
                break;
            }
        }

        System.out.println("Lista de funcionários (após remover o João):");
        imprimirLista(funcionarios);

        for (Funcionario f : funcionarios) {
            BigDecimal novo = f.getSalario().multiply(new BigDecimal("1.10"));
            f.setSalario(novo.setScale(2, RoundingMode.HALF_UP));
        }

        System.out.println("Funcionários após aumento de 10%:");
        imprimirLista(funcionarios);

        Map<String, List<Funcionario>> porFuncao = new LinkedHashMap<>();
        for (Funcionario f : funcionarios) {
            if (!porFuncao.containsKey(f.getFuncao())) {
                porFuncao.put(f.getFuncao(), new ArrayList<>());
            }
            porFuncao.get(f.getFuncao()).add(f);
        }

        System.out.println("Funcionários agrupados por função:");
        for (String funcao : porFuncao.keySet()) {
            System.out.println("Função: " + funcao);
            imprimirLista(porFuncao.get(funcao));
        }

        System.out.println("Aniversariantes em outubro e dezembro:");
        for (Funcionario f : funcionarios) {
            int mes = f.getDataNascimento().getMonthValue();
            if (mes == Month.OCTOBER.getValue() || mes == Month.DECEMBER.getValue()) {
                imprimirLinha(f);
            }
        }

        System.out.println("Funcionário mais velho:");
        Funcionario maisVelho = null;
        for (Funcionario f : funcionarios) {
            if (maisVelho == null || f.getDataNascimento().isBefore(maisVelho.getDataNascimento())) {
                maisVelho = f;
            }
        }
        if (maisVelho != null) {
            int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
            System.out.println(maisVelho.getNome() + " - " + idade + " anos");
        }

        System.out.println("Funcionários em ordem alfabética:");
        List<Funcionario> copia = new ArrayList<>(funcionarios);
        Collections.sort(copia, (a,b) -> a.getNome().compareToIgnoreCase(b.getNome()));
        imprimirLista(copia);

        System.out.println("Total dos salários:");
        BigDecimal total = BigDecimal.ZERO;
        for (Funcionario f : funcionarios) {
            total = total.add(f.getSalario());
        }
        System.out.println("Total: " + NF.format(total));

        System.out.println("Quantos salários mínimos cada funcionário ganha:");
        for (Funcionario f : funcionarios) {
            BigDecimal qtd = f.getSalario().divide(SALARIO_MINIMO, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + " - " + NF.format(qtd) + " salários mínimos");
        }
    }

    private static BigDecimal bd(String v) { return new BigDecimal(v); }

    private static void imprimirLista(List<Funcionario> lista) {
        for (Funcionario f : lista) {
            imprimirLinha(f);
        }
        System.out.println();
    }

    private static void imprimirLinha(Funcionario f) {
        String data = f.getDataNascimento().format(DTF);
        String salario = NF.format(f.getSalario());
        System.out.println(f.getNome() + " | " + data + " | " + salario + " | " + f.getFuncao());
    }
}
