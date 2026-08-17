package SoftwarePOO;

import java.util.List;

public class Recomendador {
    public void recomendar(Nivel nivelUsuario, List<estiloArtistico> estilos) {
        for (estiloArtistico estilo : estilos) {
            if (nivelUsuario == estilo.getNivelDificuldade()){
                System.out.println("Estilo compatível: "+ estilo.getNome());//elemento estilo=cada estilo artistico especifico.
                estilo.consultarEstilo();
                System.out.println(estilo.consultarEstilo());
            }
        }
        //receber nivelusuario tipo Nivel e verificar quaias testilos tem msm nivel: estilos tipo List<estiloArtistico>
    }
}
