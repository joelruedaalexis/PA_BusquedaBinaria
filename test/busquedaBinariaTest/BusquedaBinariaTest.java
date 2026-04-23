package busquedaBinariaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import busquedaBinaria.BusquedaBinaria;

class BusquedaBinariaTest {

	int vecUno[];

	@BeforeEach
	void setUp() throws Exception {
		vecUno = new int[] { 1, 3, 5, 7, 9, 10, 11};
		vecUno = new int[] { 1, 3, 5, 7, 9 };
	}

	@Test
	void elementoSeEncuentraEnLaPosicionDelMedioEnVecUno() {
		System.out.printf("%d",5/2);
		int medio = vecUno.length / 2;
		int elemMedio = vecUno[medio];
		assertEquals(medio, BusquedaBinaria.busquedaBinaria(elemMedio, vecUno));
	}
	@Test
	void elementoSeEncuentraEnLaPosicionCuatroEnVecUno() {
		int esperado = 4;
		int elem = 9;
		assertEquals(esperado, BusquedaBinaria.busquedaBinaria(elem, vecUno));
	}

	@Test
	void elementoNoSeEncuentraEnEnVecUno() {
		int esperado = -1;
		int elem = 10;
		elem = 6;
		assertEquals(esperado, BusquedaBinaria.busquedaBinaria(elem, vecUno));
	}
	

}
