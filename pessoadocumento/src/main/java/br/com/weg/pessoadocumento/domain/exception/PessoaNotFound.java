package br.com.weg.pessoadocumento.domain.exception;

public class PessoaNotFound extends RuntimeException{
    public PessoaNotFound(){
        super("Pessoa não encontrada!");
    }
}
