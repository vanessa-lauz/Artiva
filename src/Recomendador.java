import model.Nivel;
import model.Estilo;

import java.util.List;
//CLASSE SOB ALTERAÇÃO
public class Recomendador {
    public void recomendar(Nivel nivelUsuario, List<Estilo> estilos) {
        for (Estilo estilo : estilos) {
                System.out.println("Estilo compatível: "+ estilo.getNome());//elemento estilo=cada estilo especifico.
                estilo.consultarEstilo();
                System.out.println(estilo.consultarEstilo());
            }
        }
    }