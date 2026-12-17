import java.math.BigDecimal;

public class DPS implements CalculadorDeRecompensa{
    @Override
    public BigDecimal receber(BigDecimal recompensa) {
        return recompensa.multiply(new BigDecimal("0.25"));
    }
}
