import java.math.BigDecimal;

public class RecompensaStrategy {

    public static BigDecimal parte(CalculadorDeRecompensa classe, BigDecimal recompensa) {
        return classe.receber(recompensa);
    }
}
