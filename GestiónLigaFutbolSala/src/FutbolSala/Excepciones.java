package FutbolSala;

public class Excepciones{
	
	
static class NombreInvalidoException extends RuntimeException {
	public NombreInvalidoException(String mensaje) {
		super(mensaje);
	}
}

static class EdadInvalidoException extends RuntimeException {
	public EdadInvalidoException(String mensaje) {
		super(mensaje);
	}
}

static class DorsalInvalidoException extends RuntimeException {
	public DorsalInvalidoException(String mensaje) {
		super(mensaje);
	}
}

static class DorsalRepetidoException extends RuntimeException {
	public DorsalRepetidoException(String mensaje) {
		super(mensaje);
	}
}

static class JugadorNoEncontradoException extends RuntimeException {
	public JugadorNoEncontradoException(String mensaje) {
		super(mensaje);
	}
}

static class EquipoNoEncontradoException extends RuntimeException {
	public EquipoNoEncontradoException(String mensaje) {
		super(mensaje);
	}
}

static class GolesInvalidoException extends RuntimeException {
	public GolesInvalidoException(String mensaje) {
		super(mensaje);
	}
}

static class ParadasInvalidoException extends RuntimeException {
	public ParadasInvalidoException(String mensaje) {
		super(mensaje);
	}
}

static class JugadorEliminadoNoEncontradoException extends RuntimeException {
	public JugadorEliminadoNoEncontradoException(String mensaje) {
		super(mensaje);
	}
}

static class EquipoVacio extends RuntimeException {
	public EquipoVacio(String mensaje) {
		super(mensaje);
	}
}

static class JugadorYaEnEquipoException extends RuntimeException {
	public JugadorYaEnEquipoException(String mensaje) {
		super(mensaje);
	}
}

}