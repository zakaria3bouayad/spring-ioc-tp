package com.example.metier;

import com.example.dao.IDao;
import org.junit.Test;
import static org.junit.Assert.*;

public class MetierImplTest {
    @Test
    public void testCalcul() {
        IDao dao = () -> 10.0; // Implémentation fictive pour le test

        MetierImpl metier = new MetierImpl();
        metier.setDao(dao);

        double result = metier.calcul();
        assertEquals(20.0, result, 0.001);
    }
}