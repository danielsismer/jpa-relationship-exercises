package com.weg.net.musicaplaylist.domain.exception;

public class PlaylistNotFound extends RuntimeException{
    public PlaylistNotFound(){
        super("Playlist não encontrada!!!");
    }
}
