package com.example.sesion51guerrerocm_bd;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public EditText codigo,descripcion,ubicacion,existencia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        codigo = findViewById(R.id.txtNombre);
        descripcion = findViewById(R.id.txtPuesto);
        ubicacion = findViewById(R.id.txtDiasTrab);
        existencia = findViewById(R.id.txtSueldo);

    }

    //metodo alta de registro en tabla articulo

    public void altaProductos(View view){
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "administracion", null, 1);
        SQLiteDatabase bd = admin.getWritableDatabase();//objetos de base de datos se reescribible

        //para guardar valor de variables del formulario
        String Codigo = codigo.getText().toString();
        String Descripcion = descripcion.getText().toString();
        String Ubicacion = ubicacion.getText().toString();
        String Existencia = existencia.getText().toString();


        //se crea contenedor para almacenar los valores
        ContentValues registro = new ContentValues();
        //se integran variables de java con valores y campos de la tabla articulo
        registro.put("Nombre: ", Codigo);
        registro.put("Puesto: ", Descripcion);
        registro.put("Dias trabajados: ", Ubicacion);
        registro.put("Sueldo diario", Existencia);
        //se inserta registro en tabla articulo
        bd.insert("articulo", null, registro);
        // Se cierra BD
        bd.close();
        //Se limpian los campos de texto
        codigo.setText(null);
        descripcion.setText(null);
        ubicacion.setText(null);
        existencia.setText(null);

        //Imprimir datos de registro exitoso en ventana emergente tipo TOAST
        Toast.makeText(this, "Exito al ingresar el registro\n\nNombre: "+Codigo+"\n\nPuesto :"+Descripcion+"\n\nDias trabajados :"+Ubicacion+"\n\nSueldo diario: "+Existencia,Toast.LENGTH_LONG).show();
    }//termina metodo altaProducto()


}