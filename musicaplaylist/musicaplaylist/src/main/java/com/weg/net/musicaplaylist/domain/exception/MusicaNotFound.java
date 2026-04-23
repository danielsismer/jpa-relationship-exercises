package com.weg.net.musicaplaylist.domain.exception;

public class MusicaNotFound extends RuntimeException{
    public MusicaNotFound(){
        super("Música não encontrada!!!");
    }
}
