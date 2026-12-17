package com.luciano.escudos;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/** Lote 1: 10 programas de seguranca rodando no Android Studio.
 *  Logica pura em Java (sem Android), para testar 100/100 fora do aparelho.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}

    // ---------- Mosca Imune (cabeca, corpo, asas, ovos-armadilha) ----------
    public static final class Mosca {
        private final String assinatura;
        private int anomalias = 0;
        public Mosca(String conteudoProtegido) { this.assinatura = sha256(conteudoProtegido); }
        public boolean integro(String conteudoAtual) { return assinatura.equals(sha256(conteudoAtual)); }
        /** Ovo-armadilha: eclode na hora (milissegundos) e trava quem mexeu. */
        public boolean ovoArmadilha(String conteudoAtual) {
            if (integro(conteudoAtual)) return false;
            anomalias++; return true; // travado
        }
        public int anomalias() { return anomalias; }
    }

    public static String sha256(String s) {
        try {
            byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x));
            return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }

    // 1) Fecha Portas: porta perigosa ou desconhecida = fechar
    static final Set<Integer> PORTAS_PERIGOSAS = Set.of(21,23,25,53,69,111,135,139,161,389,445,1433,1521,3306,3389,5432,5900,6379,8080,27017);
    static final Set<Integer> PORTAS_OK = Set.of(80,443,8443,8883);
    public static boolean fechaPorta(int porta) { return !PORTAS_OK.contains(porta); }
    public static boolean portaPerigosa(int porta) { return PORTAS_PERIGOSAS.contains(porta); }

    // 2) Escudo Instalador: versao adulterada, disfarce e hash
    public static boolean instaladorBloquear(String nome, String versao, String hash, String hashOficial) {
        String n = nome.toLowerCase(Locale.ROOT);
        if (n.contains(".pdf.exe") || n.contains(".doc.exe") || n.endsWith(".scr")) return true;
        if ("4.38.2".equals(versao) && n.contains("mailbird")) return true;
        return hashOficial != null && !hashOficial.isEmpty() && !hashOficial.equalsIgnoreCase(hash);
    }

    // 3) Detector de Phishing
    public static int riscoPhishing(String url) {
        String u = url.toLowerCase(Locale.ROOT); int r = 0;
        if (!u.startsWith("https://")) r += 2;
        if (u.contains("@")) r += 2;
        if (u.matches(".*\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}.*")) r += 2;
        for (String p : new String[]{"login","senha","pix","premio","urgente","verifique"}) if (u.contains(p)) r++;
        if (u.contains("xn--")) r += 2;
        return r;
    }
    public static boolean phishing(String url) { return riscoPhishing(url) >= 4; }

    // 4) Detector de Senha Fraca/Vazada (forca)
    public static int forcaSenha(String s) {
        if (s == null) return 0; int f = 0;
        if (s.length() >= 8) f++; if (s.length() >= 12) f++;
        if (s.matches(".*[A-Z].*")) f++; if (s.matches(".*[a-z].*")) f++;
        if (s.matches(".*\\d.*")) f++; if (s.matches(".*[^A-Za-z0-9].*")) f++;
        String[] fracas = {"123456","senha","password","qwerty","111111","abc123"};
        for (String w : fracas) if (s.toLowerCase(Locale.ROOT).contains(w)) f = Math.min(f, 1);
        return f; // 0..6
    }

    // 5) Escudo Celular / Protecao Celular: permissoes perigosas
    public static boolean appPerigoso(Collection<String> permissoes) {
        Set<String> mau = Set.of("sms","contatos","microfone","camera","localizacao","acessibilidade");
        int n = 0; for (String p : permissoes) if (mau.contains(p.toLowerCase(Locale.ROOT))) n++;
        return n >= 2;
    }

    // 6) Escudo IoT: so entra aparelho conhecido, senha forte e firmware oficial
    public static boolean iotPermitir(boolean conhecido, String senha, boolean firmwareOficial) {
        return conhecido && firmwareOficial && forcaSenha(senha) >= 4;
    }

    // 7) Escudo Nuvem: nada publico por padrao, MFA e menor privilegio
    public static boolean nuvemSegura(boolean publico, boolean mfa, boolean menorPrivilegio, int porta) {
        return !publico && mfa && menorPrivilegio && (porta == 443 || porta == 8443);
    }

    // 8) Escudo Anti-Hacker: sinais de ataque no texto/comando
    public static boolean ataque(String entrada) {
        String e = entrada.toLowerCase(Locale.ROOT);
        String[] sinais = {"' or 1=1","union select","<script","; rm -rf","../","drop table","xp_cmdshell","wget http","curl http","base64 -d"};
        for (String s : sinais) if (e.contains(s)) return true;
        return false;
    }

    // 9) Guardiao dos Programas: alteracao detectada por SHA-256
    public static boolean guardiaoAlterado(String antes, String depois) {
        return !sha256(antes).equals(sha256(depois));
    }

    // 10) Automacao Apartamento e Casa: consumo e alerta
    public static String alertaConsumo(double kwhDia, double litrosDia) {
        if (kwhDia > 30 || litrosDia > 1000) return "ALTO";
        if (kwhDia > 15 || litrosDia > 500) return "MEDIO";
        return "NORMAL";
    }

    public static String[] programas() {
        return new String[]{
            "1. Fecha Portas","2. Escudo Instalador","3. Detector de Phishing",
            "4. Detector de Senha","5. Protecao Celular","6. Escudo IoT",
            "7. Escudo Nuvem","8. Escudo Anti-Hacker","9. Guardiao dos Programas",
            "10. Automacao Apartamento e Casa","Mosca Imune sempre ativa"};
    }

    public static String demonstracao() {
        StringBuilder b = new StringBuilder();
        for (String p : programas()) b.append(p).append("\n");
        b.append("\nPorta 23 fechar? ").append(fechaPorta(23));
        b.append("\nPhishing? ").append(phishing("http://login@192.168.0.1/senha"));
        b.append("\nForca senha forte: ").append(forcaSenha("Mosca#2026Forte!"));
        b.append("\nApp perigoso? ").append(appPerigoso(List.of("sms","camera")));
        b.append("\nNuvem segura? ").append(nuvemSegura(false,true,true,443));
        return b.toString();
    }
}
