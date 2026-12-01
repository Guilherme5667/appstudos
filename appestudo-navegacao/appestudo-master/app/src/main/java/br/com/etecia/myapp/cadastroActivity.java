package br.com.etecia.myapp;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class cadastroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.cadastro_layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Salvar -> mostra o resumo do estudo
        findViewById(R.id.btnCadastrarestudo).setOnClickListener(v -> {
            Toast.makeText(this, "Estudo salvo!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, resumoActivity.class));
        });

        // Limpar -> apaga o texto de todos os campos da tela
        findViewById(R.id.btnlimpar).setOnClickListener(v -> limparCampos(findViewById(R.id.main)));

        // Botão "Voltar menu" -> volta para o menu
        findViewById(R.id.btnvoltarMenu).setOnClickListener(v -> {
            Intent intent = new Intent(this, menuActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }

    private void limparCampos(View view) {
        if (view instanceof android.widget.EditText) {
            ((android.widget.EditText) view).setText("");
        } else if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup group = (android.view.ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                limparCampos(group.getChildAt(i));
            }
        }
    }
}
