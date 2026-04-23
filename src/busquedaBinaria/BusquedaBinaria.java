package busquedaBinaria;

public class BusquedaBinaria {
//	void *bsearch(const void *elem, 
//				const void *vec, 
//				size_t ce, 
//				size_t tam, 
//				int (*cmp)(const void *, const void *))
	public static int busquedaBinaria(int elem, int[] vec) {
		return busquedaBinaria(elem, vec, 0, vec.length);
	}

	private static int busquedaBinaria(int elem, int[] vec, int desde, int hasta) {
		if (desde>hasta)
			return -1;
		int medio = (desde + hasta ) / 2;
		int elemMedio = vec[medio];
		int cmp = elem - elemMedio;
		if (cmp < 0)
			return busquedaBinaria(elem, vec, desde, medio - 1);// esta a la izq
		if (cmp > 0)
			return busquedaBinaria(elem, vec, medio + 1, hasta);// der
		return medio;
	}
}
