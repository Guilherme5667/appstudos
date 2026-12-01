package br.com.etecia.myapp;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class menuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.menu_layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btncadastrar).setOnClickListener(v ->
                startActivity(new Intent(this, cadastroActivity.class)));
        findViewById(R.id.btnconsultar).setOnClickListener(v ->
                startActivity(new Intent(this, consultarActivity.class)));
        findViewById(R.id.btnperfil).setOnClickListener(v ->
                startActivity(new Intent(this, perfilActivity.class)));
        findViewById(R.id.btnestatistica).setOnClickListener(v ->
                startActivity(new Intent(this, estatisticaActivity.class)));
        findViewById(R.id.btnajuda).setOnClickListener(v ->
                startActivity(new Intent(this, ajudaActivity.class)));
        findViewById(R.id.btnsobre).setOnClickListener(v ->
                startActivity(new Intent(this, sobreActivity.class)));
        // SAIR fecha o app
        findViewById(R.id.btnSair).setOnClickListener(v -> finishAffinity());
    }
}