package br.com.weg.cursoaluno.domain.exception;

public class CursoNotFound extends RuntimeException {
    public CursoNotFound() {
        super("Curso não encontrado!!!");
    }
}
