package SoftwarePOO;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String[] nivelOpcoes= {"Iniciante", "Intermediário", "Avançado"};
        int nivelInput=JOptionPane.showOptionDialog(null, "Qual seu nível em pintura?", "NIVELAMENTO", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, nivelOpcoes, nivelOpcoes[0]);
        Nivel nivelUsuario=Nivel.INICIANTE;
        switch (nivelInput){
            case 0:
                nivelUsuario=Nivel.INICIANTE;
                System.out.println("iniciante");
                break;
        }

        List<estiloArtistico> estilos =new ArrayList<>();
        estiloArtistico barroco=new estiloArtistico("Barroco", "Arte desenvolvida no século XVII. Apresenta os objetos como manchas ou massas de cor; enfatiza a profundidade e não o plano; sua forma é aberta, pois as indeterminações dos limites entre os objetos representados e as perspectivas não centrais sugerem uma continuidade no espaço e no tempo; a sensação de unidade prevalece sobre a singularidade de cada parte; as formas têm clareza relativa. ", Nivel.INICIANTE);
        estiloArtistico neoclassicismo = new estiloArtistico("Neoclassicismo","Movimento cultural europeu, do século XVIII e parte do século XIX.", Nivel.INTERMEDIARIO);
        estiloArtistico realismo=new estiloArtistico("Realismo", "Se impõe como doutrina estética a partir de 1850 na França. pensado como forma de superação das tradições clássica e romântica, assim como dos temas históricos, mitológicos e religiosos.", Nivel.INTERMEDIARIO);
        estilos.add(barroco);
        estilos.add(neoclassicismo);
        estilos.add(realismo);
        Material tintaAcrilicia=new Material("Tinta acrílica", "Tinta à base de água", tipoMaterial.TINTA);
        Material tintaOleo=new Material("Tinta a oléo", "Tinta a base de óleo secante", tipoMaterial.TINTA);
        barroco.adicionarMaterial(tintaOleo);
        realismo.adicionarMaterial(tintaOleo);
        realismo.adicionarMaterial(tintaAcrilicia);
        System.out.println("Nível do usuário: "+ nivelUsuario);
        Recomendador recomendador=new Recomendador();
        recomendador.recomendar(nivelUsuario, estilos);
        barroco.consultarMateriais();
        realismo.consultarMateriais();
    }
}