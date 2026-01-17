package com.example.appcontactos;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ContactosDB db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new ContactosDB(this);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DetalleActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        List<Contacto> lista = db.leerTodos();
        ContactoAdapter adapter = new ContactoAdapter(this, lista);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_exportar) {
            exportarJSON();
            return true;
        } else if (id == R.id.menu_cerrar_sesion) {
            cerrarSesion();
            return true;
        } else if (id == R.id.menu_eliminar_todos) {
            db.eliminarTodos();
            onResume();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void cerrarSesion() {
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        finish();
    }

    private void exportarJSON() {
        List<Contacto> lista = db.leerTodos();
        Gson gson = new Gson();
        String json = gson.toJson(lista);

        File carpeta = getExternalFilesDir(null);
        File fichero = new File(carpeta, "contactos.json");

        try (FileOutputStream fos = new FileOutputStream(fichero)) {
            fos.write(json.getBytes());
            Toast.makeText(this, "Exportado a: " + fichero.getAbsolutePath(), Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            e.getMessage();
            Toast.makeText(this, "Error al exportar", Toast.LENGTH_SHORT).show();
        }
    }
}