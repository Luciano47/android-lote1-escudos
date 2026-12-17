import com.luciano.escudos.Escudos;
import java.util.List;
public class Testar100 {
    static int ok=0,total=0;
    static void c(boolean v){ total++; if(v) ok++; else System.out.println("FALHOU #"+total); }
    public static void main(String[] a){
        // Fecha Portas 10
        c(Escudos.fechaPorta(23)); c(Escudos.fechaPorta(3389)); c(!Escudos.fechaPorta(443));
        c(!Escudos.fechaPorta(8443)); c(Escudos.portaPerigosa(445)); c(Escudos.portaPerigosa(3306));
        c(!Escudos.portaPerigosa(443)); c(Escudos.fechaPorta(9999)); c(!Escudos.fechaPorta(80)); c(Escudos.portaPerigosa(21));
        // Instalador 10
        c(Escudos.instaladorBloquear("fatura.pdf.exe","1","x","x"));
        c(Escudos.instaladorBloquear("mailbird.exe","4.38.2","x","x"));
        c(!Escudos.instaladorBloquear("app.exe","1","abc","abc"));
        c(Escudos.instaladorBloquear("app.exe","1","abc","xyz"));
        c(Escudos.instaladorBloquear("doc.doc.exe","1","a","a"));
        c(Escudos.instaladorBloquear("foto.scr","1","a","a"));
        c(!Escudos.instaladorBloquear("mailbird.exe","4.38.3","a","a"));
        c(!Escudos.instaladorBloquear("setup.exe","2","",""));
        c(Escudos.instaladorBloquear("APP.PDF.EXE","1","a","a"));
        c(!Escudos.instaladorBloquear("app.msi","1","ABC","abc"));
        // Phishing 10
        c(Escudos.phishing("http://login@192.168.0.1/senha"));
        c(!Escudos.phishing("https://github.com/Luciano47"));
        c(Escudos.riscoPhishing("https://exemplo.com")<4);
        c(Escudos.phishing("http://premio-urgente.xyz/login"));
        c(!Escudos.phishing("https://dev.to/luciano47"));
        c(Escudos.riscoPhishing("http://a.com")>=2);
        c(Escudos.phishing("https://xn--banco-login.com/pix"));
        c(!Escudos.phishing("https://www.google.com"));
        c(Escudos.riscoPhishing("https://banco.com/login")==1);
        c(Escudos.phishing("http://1.2.3.4/verifique-senha"));
        // Senha 10
        c(Escudos.forcaSenha("Mosca#2026Forte!")==6);
        c(Escudos.forcaSenha("123456")<=1);
        c(Escudos.forcaSenha("senha123")<=1);
        c(Escudos.forcaSenha("")==0);
        c(Escudos.forcaSenha(null)==0);
        c(Escudos.forcaSenha("Abcdef1!")>=5);
        c(Escudos.forcaSenha("abcdefgh")==2);
        c(Escudos.forcaSenha("ABCDEFGH1")==3);
        c(Escudos.forcaSenha("qwerty123")<=1);
        c(Escudos.forcaSenha("Casa#Segura2026")==6);
        // Celular 10
        c(Escudos.appPerigoso(List.of("sms","camera")));
        c(!Escudos.appPerigoso(List.of("internet")));
        c(!Escudos.appPerigoso(List.of("camera")));
        c(Escudos.appPerigoso(List.of("microfone","contatos","sms")));
        c(!Escudos.appPerigoso(List.of()));
        c(Escudos.appPerigoso(List.of("SMS","CAMERA")));
        c(!Escudos.appPerigoso(List.of("internet","vibracao")));
        c(Escudos.appPerigoso(List.of("localizacao","acessibilidade")));
        c(!Escudos.appPerigoso(List.of("sms","internet")));
        c(Escudos.appPerigoso(List.of("contatos","localizacao")));
        // IoT 10
        c(Escudos.iotPermitir(true,"Casa#Segura2026",true));
        c(!Escudos.iotPermitir(false,"Casa#Segura2026",true));
        c(!Escudos.iotPermitir(true,"123456",true));
        c(!Escudos.iotPermitir(true,"Casa#Segura2026",false));
        c(!Escudos.iotPermitir(false,"123456",false));
        c(Escudos.iotPermitir(true,"Mosca#2026Forte!",true));
        c(!Escudos.iotPermitir(true,"abcdefgh",true));
        c(Escudos.iotPermitir(true,"Abcdef1!xyz",true));
        c(!Escudos.iotPermitir(true,"",true));
        c(!Escudos.iotPermitir(true,null,true));
        // Nuvem 10
        c(Escudos.nuvemSegura(false,true,true,443));
        c(Escudos.nuvemSegura(false,true,true,8443));
        c(!Escudos.nuvemSegura(true,true,true,443));
        c(!Escudos.nuvemSegura(false,false,true,443));
        c(!Escudos.nuvemSegura(false,true,false,443));
        c(!Escudos.nuvemSegura(false,true,true,22));
        c(!Escudos.nuvemSegura(false,true,true,3306));
        c(!Escudos.nuvemSegura(true,false,false,80));
        c(Escudos.nuvemSegura(false,true,true,443)==true);
        c(!Escudos.nuvemSegura(false,true,true,0));
        // Anti-Hacker 10
        c(Escudos.ataque("' OR 1=1 --"));
        c(Escudos.ataque("UNION SELECT senha"));
        c(Escudos.ataque("<script>alert(1)"));
        c(!Escudos.ataque("ola Luciano"));
        c(Escudos.ataque("../../etc/passwd"));
        c(Escudos.ataque("DROP TABLE usuarios"));
        c(!Escudos.ataque("select * from produtos"));
        c(Escudos.ataque("; rm -rf /"));
        c(!Escudos.ataque(""));
        c(Escudos.ataque("wget http://malicioso/x"));
        // Guardiao + Mosca 10
        c(!Escudos.guardiaoAlterado("abc","abc"));
        c(Escudos.guardiaoAlterado("abc","abd"));
        c(Escudos.sha256("abc").length()==64);
        c(Escudos.sha256("abc").equals(Escudos.sha256("abc")));
        c(!Escudos.sha256("abc").equals(Escudos.sha256("abd")));
        Escudos.Mosca m=new Escudos.Mosca("programa-original");
        c(m.integro("programa-original"));
        c(!m.integro("programa-infectado"));
        c(!m.ovoArmadilha("programa-original"));
        c(m.ovoArmadilha("parasita"));
        c(m.anomalias()==1);
        // Automacao 10
        c(Escudos.alertaConsumo(5,200).equals("NORMAL"));
        c(Escudos.alertaConsumo(20,200).equals("MEDIO"));
        c(Escudos.alertaConsumo(40,200).equals("ALTO"));
        c(Escudos.alertaConsumo(5,600).equals("MEDIO"));
        c(Escudos.alertaConsumo(5,1200).equals("ALTO"));
        c(Escudos.alertaConsumo(15,500).equals("NORMAL"));
        c(Escudos.alertaConsumo(30,1000).equals("MEDIO"));
        c(Escudos.alertaConsumo(0,0).equals("NORMAL"));
        c(Escudos.programas().length==11);
        c(Escudos.demonstracao().contains("Fecha Portas"));
        System.out.println(ok+"/"+total);
        if(ok!=100||total!=100) System.exit(1);
    }
}
