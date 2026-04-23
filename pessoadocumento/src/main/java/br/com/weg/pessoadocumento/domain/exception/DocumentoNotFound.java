package br.com.weg.pessoadocumento.domain.exception;

public class DocumentoNotFound extends RuntimeException {
    public DocumentoNotFound() {
        super("Documento não encontrado");
    }
}
