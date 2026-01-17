package com.example.appcontactos;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import coil.Coil;
import coil.request.ImageRequest;

public class DetalleActivity extends AppCompatActivity {

    private EditText etNombre, etTelefono, etEmail, etImagenUrl;
    private Button btnGuardar;
    private ImageView imgDetalle;

    private ContactosDB db;
    private Contacto contactoEditar = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        db = new ContactosDB(this);

        etNombre = findViewById(R.id.etNombre);
        etTelefono = findViewById(R.id.etTelefono);
        etEmail = findViewById(R.id.etEmailDetalle);
        etImagenUrl = findViewById(R.id.etImagenUrl);
        btnGuardar = findViewById(R.id.btnGuardar);
        imgDetalle = findViewById(R.id.imgDetalle);

        if (getIntent().hasExtra("contacto")) {
            contactoEditar = (Contacto) getIntent().getSerializableExtra("contacto");
            rellenarDatos();
        }

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarContacto();
            }
        });

        etImagenUrl.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus) {
                    cargarImagen(etImagenUrl.getText().toString());
                }
            }
        });
    }

    private void rellenarDatos() {
        etNombre.setText(contactoEditar.getNombre());
        etTelefono.setText(contactoEditar.getTelefono());
        etEmail.setText(contactoEditar.getEmail());
        etImagenUrl.setText(contactoEditar.getImagenId());
        cargarImagen(contactoEditar.getImagenId());
        btnGuardar.setText(R.string.btn_update_contact);
    }

    private void cargarImagen(String url) {
        if (url != null && !url.isEmpty()) {
            ImageRequest request = new ImageRequest.Builder(this)
                    .data(url)
                    .target(imgDetalle)
                    .placeholder(R.drawable.ic_launcher_background)
                    .error(R.drawable.ic_launcher_background)
                    .build();
            Coil.imageLoader(this).enqueue(request);
        }
    }

    private void guardarContacto() {
        String nombre = etNombre.getText().toString();
        String telefono = etTelefono.getText().toString();
        String email = etEmail.getText().toString();
        String img = etImagenUrl.getText().toString();

        if (nombre.isEmpty() || telefono.isEmpty()) {
            Toast.makeText(this, "Nombre y Teléfono son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        if (contactoEditar == null) {
            Contacto nuevo = new Contacto(0, nombre, telefono, email, img);
            long id = db.insertar(nuevo);
            nuevo.setId((int) id);
            Toast.makeText(this, "Contacto creado", Toast.LENGTH_SHORT).show();
        } else {
            contactoEditar.setNombre(nombre);
            contactoEditar.setTelefono(telefono);
            contactoEditar.setEmail(email);
            contactoEditar.setImagenId(img);
            db.actualizar(contactoEditar);
            Toast.makeText(this, "Contacto actualizado", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
