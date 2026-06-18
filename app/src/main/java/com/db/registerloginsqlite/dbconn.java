package com.db.registerloginsqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;
import org.mindrot.jbcrypt.BCrypt;

public class dbconn extends SQLiteOpenHelper {
private static final String dbname="RegDB";
    public dbconn(@Nullable Context context) {
        super(context, dbname, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("Create Table IF NOT EXISTS users(uid INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT UNIQUE, password TEXT)");
    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }

    public boolean insertUSER(String name,String password){
        SQLiteDatabase db=this.getWritableDatabase();
        ContentValues cv=new ContentValues();
        cv.put("name",name);
        cv.put("password",BCrypt.hashpw(password,BCrypt.gensalt()));
        long n=db.insert("users",null,cv);
        return n!=-1;
    }
    public boolean checkUsername(String name){
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor cu=db.rawQuery("SELECT * FROM users WHERE name=?",new String[] {name});
        if(cu.getCount()>0)return true;
        else return false;
    }
    public boolean checkuser(String name,String password){
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor cursor=db.rawQuery("Select password FROM users where name=?",
                new String[] {name}
                );
        if(cursor.moveToFirst()) {
            String pass = cursor.getString(0);
            cursor.close();
            return BCrypt.checkpw(password,pass);
        }
        cursor.close();
        return false;
    }

    public String getName(int uid){
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor cu=db.rawQuery("SELECT * FROM users WHERE uid=?",new String[]{String.valueOf(uid)});
        String name=null;
        if(cu.moveToFirst()){
        name = cu.getString(1);}
        cu.close();
        return name;
    }

    public int getId(String name,String password){
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor cursor=db.rawQuery("Select * FROM users where name=?",
                new String[] {name}
        );

        int id=0;
        if(cursor.moveToFirst()){

            id=cursor.getInt(0);}
        cursor.close();
        return id;
    }
}
