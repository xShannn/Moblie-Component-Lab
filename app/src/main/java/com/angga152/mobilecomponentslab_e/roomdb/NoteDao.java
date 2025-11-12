package com.angga152.mobilecomponentslab_e.roomdb;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Insert;
import java.util.List;

@Dao // Error hilang di sini
public interface NoteDao {
    @Query("SELECT * FROM Note")
    List<Note> getAll();

    @Insert
    void insert(Note n);
}

