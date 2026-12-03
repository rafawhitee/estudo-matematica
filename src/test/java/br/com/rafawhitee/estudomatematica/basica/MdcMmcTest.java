package br.com.rafawhitee.estudomatematica.basica;

import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MdcMmcTest {
    @Test
    void calculaMdcEMmcDeNumerosNaoCoprimos() {
        BigInteger dezoito = BigInteger.valueOf(18);
        BigInteger trinta = BigInteger.valueOf(30);

        assertEquals(BigInteger.valueOf(6), _05MdcMmc.mdc(dezoito, trinta));
        assertEquals(BigInteger.valueOf(90), _05MdcMmc.mmc(dezoito, trinta));
        assertEquals(dezoito.multiply(trinta), _05MdcMmc.mdc(dezoito, trinta).multiply(_05MdcMmc.mmc(dezoito, trinta)));
    }

    @Test
    void removeMdcEObtemQuocientesCoprimos() {
        _05MdcMmc.Decomposicao resultado = _05MdcMmc.decomporPorMdc(
                BigInteger.valueOf(18), BigInteger.valueOf(30));

        assertEquals(BigInteger.valueOf(6), resultado.divisor());
        assertEquals(BigInteger.valueOf(3), resultado.x());
        assertEquals(BigInteger.valueOf(5), resultado.y());
        assertTrue(_05MdcMmc.saoCoprimos(resultado.x(), resultado.y()));
    }

    @Test
    void aceitaInteirosNegativosSemMdcOuMmcNegativo() {
        assertEquals(BigInteger.valueOf(6), _05MdcMmc.mdc(BigInteger.valueOf(-18), BigInteger.valueOf(30)));
        assertEquals(BigInteger.valueOf(90), _05MdcMmc.mmc(BigInteger.valueOf(-18), BigInteger.valueOf(30)));
    }

    @Test
    void defineMmcComZeroComoZero() {
        assertEquals(BigInteger.ZERO, _05MdcMmc.mmc(BigInteger.ZERO, BigInteger.valueOf(7)));
        assertEquals(BigInteger.ZERO, _05MdcMmc.mdc(BigInteger.ZERO, BigInteger.ZERO));
        assertFalse(_05MdcMmc.saoCoprimos(BigInteger.ZERO, BigInteger.ZERO));
    }

    @Test
    void rejeitaDecomposicaoDoParZeroZero() {
        assertThrows(IllegalArgumentException.class,
                () -> _05MdcMmc.decomporPorMdc(BigInteger.ZERO, BigInteger.ZERO));
    }
}
