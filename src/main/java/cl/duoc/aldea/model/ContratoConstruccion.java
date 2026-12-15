package cl.duoc.aldea.model;

// Construcción: el jugador coloca bloques.
// ✔ ENTREGADO: constructor completo, constantes y getTipo().
// ⛏ MISIÓN 2: agrega el constructor sobrecargado y la regla de calcularRecompensa().
public class ContratoConstruccion extends Contrato {

    public static final String TIPO = "CONSTRUCCION";
    public static final int BLOQUES_POR_TRAMO = 100;
    public static final int ESMERALDAS_POR_TRAMO = 3;
    public static final int UMBRAL_GRAN_OBRA = 1000;
    public static final int BONO_GRAN_OBRA = 10;

    // Contrato leído desde MySQL (lo usará el DAO en la MISIÓN 3).
    public ContratoConstruccion(int id, String codigo, String descripcion, int unidades,
                                int recompensaBase, boolean completado) {
        super(id, codigo, descripcion, unidades, recompensaBase, completado);
    }

    // ⛏ MISIÓN 2 · Constructor sobrecargado para contratos NUEVOS:
    //   (String codigo, String descripcion, int unidades, int recompensaBase)
    public ContratoConstruccion(String codigo, String descripcion, int unidades, int recompensaBase) {
        super(codigo,descripcion ,unidades ,recompensaBase);   // ← los 4 parámetros que recibe este constructor, en el mismo orden
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    // ⛏ MISIÓN 2 · Regla: recompensa base + 3 esmeraldas por cada 100 bloques COMPLETOS;
    //   si son 1000 bloques o más, suma además 10 esmeraldas de "gran obra" (condicional).
    @Override
    public int calcularRecompensa() {
        int recompensa = getRecompensaBase() + (getUnidades() / 100) * 3;   // ← según la regla: ¿cada cuántos bloques? y ¿cuántas esmeraldas por tramo? (también hay constantes en la clase)
        if (getUnidades() >= 1000) {        // ← desde cuántos bloques se considera "gran obra" (ver la regla)
            recompensa = recompensa + 10;     // ← el bono extra de gran obra (ver la regla)
        }
        return recompensa;
    }
}
