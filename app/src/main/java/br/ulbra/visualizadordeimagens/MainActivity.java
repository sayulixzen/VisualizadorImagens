package br.ulbra.visualizadordeimagens;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    ImageView imgFoto;
    Button btnFoto1, btnFoto2;
    TextView txtFoto;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imgFoto = findViewById(R.id.imgFoto);
        btnFoto1 = findViewById(R.id.btnFoto1);
        btnFoto2 = findViewById(R.id.btnFoto2);
        txtFoto = findViewById(R.id.txtFoto);

        btnFoto1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgFoto.setImageResource(R.drawable.thebeatles);
                txtFoto.setText("Foto 1");
            }
        });
        btnFoto2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgFoto.setImageResource(R.drawable.thebeatles2);
                txtFoto.setText("Foto 2");
            }
        });
    }
}