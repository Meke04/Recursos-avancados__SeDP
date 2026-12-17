import java.math.BigDecimal;

public class Tank implements CalculadorDeRecompensa{
    @Override
    public BigDecimal receber(BigDecimal recompensa) {
        return recompensa.multiply(new BigDecimal("0.35"));
    }
}
