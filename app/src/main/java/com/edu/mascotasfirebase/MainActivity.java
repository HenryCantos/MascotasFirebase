package com.edu.mascotasfirebase;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.edu.mascotasfirebase.databinding.ActivityMainBinding;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Inicialización de View Binding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 2. CORRECCIÓN: Apuntar con la URL exacta de tu consola Firebase
        FirebaseDatabase database = FirebaseDatabase.getInstance("https://mascotasfirebase-ec655-default-rtdb.firebaseio.com/");
        reference = database.getReference("Mascotas");

        // 3. Evento clic del botón Grabar
        binding.btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = binding.etName.getText().toString().trim();
                String ageStr = binding.etAge.getText().toString().trim();

                // Validación de campos obligatorios
                if (name.isEmpty() || ageStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Por favor complete los campos", Toast.LENGTH_SHORT).show();
                    return;
                }

                int ageInMonths = Integer.parseInt(ageStr);
                String category = "";

                // Regla lógica solicitada por el examen
                if (ageInMonths <= 6) {
                    category = "cachorro";
                } else if (ageInMonths >= 7 && ageInMonths <= 24) {
                    category = "adulto";
                } else {
                    category = "senior";
                }

                // Estructura Map para subir campos ordenados a Firebase
                Map<String, Object> petData = new HashMap<>();
                petData.put("nombre", name);
                petData.put("edad_meses", ageInMonths);
                petData.put("etapa", category);

                // Crear ID único aleatorio con .push() y guardar datos
                reference.push().setValue(petData);

                // Limpiar el formulario
                binding.etName.setText("");
                binding.etAge.setText("");

                // Confirmación visual
                Toast.makeText(MainActivity.this, "Guardado con éxito como " + category, Toast.LENGTH_LONG).show();
            }
        });
    }
}