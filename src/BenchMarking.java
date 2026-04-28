import java.util.concurrent.Callable;

import models.Results;

public class BenchMarking {

    public static Results medirTiempos(Callable < Void >funcion){

        try {
            //Va a calcular tiempo inicio
            long inicio =System.nanoTime();
            //Ejecutar la funcion
            funcion.call();
            //calcular tiempo fin
            long fin = System.nanoTime();
            //Calcular tiempo ejecucion
            double duracion = (fin-inicio) / 1_000_000_000.0;
            // devolver resultados

            Results results = new Results(duracion);
            return results;
        } catch (Exception e) {
            throw new RuntimeException("Error en la funcion");
            //System.out.println("Error en la funcion");
            //return null;

        }
  

    }
    
}
