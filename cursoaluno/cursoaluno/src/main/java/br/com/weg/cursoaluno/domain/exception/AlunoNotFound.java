package br.com.weg.cursoaluno.domain.exception;

public class AlunoNotFound extends RuntimeException{
    public AlunoNotFound(){
        super("ALuno não encontrado!!!");
    }
}
