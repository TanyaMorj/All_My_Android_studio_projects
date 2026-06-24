package com.example.prj33.activies;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "notes.db";
    private static final int DATABASE_VERSION = 1;

    // Название таблицы и столбцов
    public static final String TABLE_NOTES = "notes";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_CONTENT = "content";
    public static final String COLUMN_DATE = "date";

    // SQL запрос для создания таблицы
    private static final String CREATE_TABLE_NOTES =
            "CREATE TABLE " + TABLE_NOTES + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NAME + " TEXT NOT NULL, " +
                    COLUMN_CONTENT + " TEXT, " +
                    COLUMN_DATE + " TEXT NOT NULL" +
                    ");";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_NOTES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOTES);
        onCreate(db);
    }

    // Метод для добавления заметки
    public long addNote(Notes note) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, note.getName());
        values.put(COLUMN_CONTENT, note.getContent());
        values.put(COLUMN_DATE, note.getData().toString());

        long id = db.insert(TABLE_NOTES, null, values);
        db.close();
        return id;
    }

    // Метод для получения всех заметок
    public List<Notes> getAllNotes() {
        List<Notes> notesList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NOTES + " ORDER BY " + COLUMN_DATE + " DESC";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Notes note = new Notes(
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTENT)),
                        Time.valueOf(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE)))
                );
                notesList.add(note);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return notesList;
    }

    // Метод для обновления заметки
    public int updateNote(Notes oldNote, Notes newNote) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, newNote.getName());
        values.put(COLUMN_CONTENT, newNote.getContent());
        values.put(COLUMN_DATE, newNote.getData().toString());

        int rowsAffected = db.update(TABLE_NOTES, values,
                COLUMN_NAME + " = ? AND " + COLUMN_CONTENT + " = ? AND " + COLUMN_DATE + " = ?",
                new String[]{oldNote.getName(), oldNote.getContent(), oldNote.getData().toString()});

        db.close();
        return rowsAffected;
    }

    // Метод для удаления заметки
    public void deleteNote(Notes note) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NOTES,
                COLUMN_NAME + " = ? AND " + COLUMN_CONTENT + " = ? AND " + COLUMN_DATE + " = ?",
                new String[]{note.getName(), note.getContent(), note.getData().toString()});
        db.close();
    }

    // Метод для поиска заметок
    public List<Notes> searchNotes(String query) {
        List<Notes> notesList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String searchQuery = "SELECT * FROM " + TABLE_NOTES + " WHERE " +
                COLUMN_NAME + " LIKE ? OR " + COLUMN_CONTENT + " LIKE ?";

        Cursor cursor = db.rawQuery(searchQuery,
                new String[]{"%" + query + "%", "%" + query + "%"});

        if (cursor.moveToFirst()) {
            do {
                Notes note = new Notes(
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTENT)),
                        Time.valueOf(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE)))
                );
                notesList.add(note);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return notesList;
    }
}