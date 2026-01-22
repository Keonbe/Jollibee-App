package com.example.jollibeeapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DataHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "JollibeeOrder.db";
    public static final String TABLE_NAME = "user_table";
    public static final String COL_1 = "ID";
    public static final String COL_2 = "Username";
    public static final String COL_3 = "CustomerName";
    public static final String COL_4 = "Password";
    public static final String COL_5 = "DateTimeOfPurchase";
    public static final String COL_6 = "TotalAmountPurchase";

    // Define Table
    private String MyDataBase()
    {
        String dbDefinition;
        dbDefinition = "CREATE TABLE " + TABLE_NAME + " " +
                "(ID integer PRIMARY KEY AUTOINCREMENT, " +
                "Username Text UNIQUE, " +
                "CustomerName Text, " +
                "Password Text, " +
                "DateTimeOfPurchase Text, " +
                "TotalAmountPurchase Real)";
        return dbDefinition;
    }

    // Constructor
    public DataHelper(Context context) {
        super(context, DATABASE_NAME, null, 2);
    }

    // Create Table
    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase){
        sqLiteDatabase.execSQL(MyDataBase());
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1){
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(sqLiteDatabase);
    }

    //Save new Record
    public boolean SaveNewUser(String customerName, String username, String password)
    {
        SQLiteDatabase saveCmd = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_3, customerName);
        contentValues.put(COL_2, username);
        contentValues.put(COL_4, password);
        long result = saveCmd.insert(TABLE_NAME, null, contentValues);
        if(result == -1)
            return false;
        else
            return true;
    }

    //Save Transaction
    public boolean savePurchase(String username, double totalAmount)
    {
        SQLiteDatabase saveCmd = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        String currentDateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

        contentValues.put(COL_5, currentDateTime);
        contentValues.put(COL_6, totalAmount);

        int rowsAffected = saveCmd.update(TABLE_NAME, contentValues, COL_2 + " = ?", new String[]{username});
        if(rowsAffected > 0)
            return true;
        else
            return false;
    }

    // Record Check
    public boolean isUsernameExist(String username)
    {
        boolean found = false;
        SQLiteDatabase readRecId = this.getReadableDatabase();
        Cursor resultSet;
        resultSet = readRecId.rawQuery("Select * from " + TABLE_NAME + " Where Username = ?", new String[] {username});
        while (resultSet.moveToNext())
        {
            found = true;
            break;
        }
        resultSet.close();
        return found;
    }

    // Validate Login
    public boolean validateLogin(String username, String password)
    {
        boolean isValid = false;
        SQLiteDatabase readRecId = this.getReadableDatabase();
        Cursor resultSet;
        resultSet = readRecId.rawQuery("Select * from " + TABLE_NAME + " Where Username = ? AND Password = ?", new String[] {username, password});
        while (resultSet.moveToNext())
        {
            isValid = true;
            break;
        }
        resultSet.close();
        return isValid;
    }

    // Get Customer Name
    public String getCustomerName(String username)
    {
        String fullName = "";
        SQLiteDatabase readRecId = this.getReadableDatabase();
        Cursor resultSet;
        resultSet = readRecId.rawQuery("Select CustomerName from " + TABLE_NAME + " Where Username = ?", new String[] {username});
        while (resultSet.moveToNext())
        {
            fullName = resultSet.getString(0);
            break;
        }
        resultSet.close();
        return fullName;
    }
}