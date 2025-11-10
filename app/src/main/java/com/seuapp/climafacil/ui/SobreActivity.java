package com.seuapp.climafacil.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.seuapp.climafacil.R;

public class SobreActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sobre);

        ImageView img = findViewById(R.id.imgFoto);
        TextView nome = findViewById(R.id.txtNome);
        TextView ra = findViewById(R.id.txtRA);
        TextView curso = findViewById(R.id.txtCurso);

        nome.setText("Kelvin");
        ra.setText("RA: 09044097");
        curso.setText("Curso: ADS");
    }
}
