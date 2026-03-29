package com.example.pz17valovpr23101;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    DBHelper dbHelper;
    EditText etName;
    EditText etType;
    EditText etMass;
    EditText etTemp;
    EditText etID;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        dbHelper = new DBHelper(this);
        etName = findViewById(R.id.etName);
        etType = findViewById(R.id.etType);
        etMass = findViewById(R.id.etMass);
        etTemp = findViewById(R.id.etTemp);
        etID = findViewById(R.id.etID);
    }
    public void funcBtn1(View view){
        ContentValues cv = new ContentValues();
        String name = etName.getText().toString();
        String type = etType.getText().toString();
        float mass;
        int temp;
        try {
            mass = Float.parseFloat(etMass.getText().toString());
            temp = Integer.parseInt(etTemp.getText().toString());
        }
        catch (Exception exception) {
            Toast.makeText(this, "Невозможно преобразовать текст", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        cv.put("name", name);
        cv.put("type", type);
        cv.put("mass", mass);
        cv.put("temperature", temp);


        long rowID = db.insert("stars", null, cv);
        Toast.makeText(this, "row inserted, ID = "+ rowID, Toast.LENGTH_SHORT).show();

        dbHelper.close();
    }
    public void funcBtn2(View view){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        // Log.d(LOG_TAG, "--- Rows in mytable: ---");
        // делаем запрос всех данных из таблицы mytable, получаем Cursor
        Cursor c = db.query("stars", null, null, null, null, null, null);

        // ставим позицию курсора на первую строку выборки
        // если в выборке нет строк, вернется false
        if(c.moveToFirst()) {
            // определяем номера столбцов по имени в выборке
            int idColIndex = c.getColumnIndex("id");
            int nameColIndex = c.getColumnIndex("name");
            int typeColIndex = c.getColumnIndex("type");
            int massColIndex = c.getColumnIndex("mass");
            int tempColIndex = c.getColumnIndex("temperature");

            do{
                // получаем значения по номерам столбцов и пишем все в лог
                Log.d("LOG_TAG",
                        "ID = "+ c.getInt(idColIndex) +
                                ", name = "+ c.getString(nameColIndex) +
                                ", type = "+ c.getString(typeColIndex) +
                                ", mass = "+ c.getString(massColIndex) +
                                ", temp = "+ c.getString(tempColIndex));
            } while(c.moveToNext());
        } else
            Log.d("LOG_TAG", "0 rows");
        c.close();
        dbHelper.close();
    }
    public void funcBtn3(View view){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        Log.d("LOG_TAG", "--- Clear mytable: ---");
        // удаляемвсезаписи
        int clearCount = db.delete("stars", null, null);
        Log.d("LOG_TAG", "deleted rows count = "+ clearCount);
        dbHelper.close();
    }
    public void funcBtn4(View view){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        String name = etName.getText().toString();
        String type = etType.getText().toString();
        String id = etID.getText().toString();
        float mass;
        int temp;
        try {
            mass = Float.parseFloat(etMass.getText().toString());
            temp = Integer.parseInt(etTemp.getText().toString());
        }
        catch (Exception exception) {
            Toast.makeText(this, "Невозможно преобразовать текст", Toast.LENGTH_SHORT).show();
            return;
        }
        cv.put("name", name);
        cv.put("type", type);
        cv.put("mass", mass);
        cv.put("temperature", temp);
        db.update("stars", cv, "id = ?",
                new String[] { id });

        dbHelper.close();
    }
    public void funcBtn5(View view){
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        String id = etID.getText().toString();
        db.delete("stars", "id = "+ id, null);

        dbHelper.close();
    }
}