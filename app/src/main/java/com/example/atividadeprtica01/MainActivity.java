package com.example.atividadeprtica01;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText edtPessoas;
    private TextView txtResultado;
    private EditText edtMesa;
    private Button btnCalcular;

    private RadioGroup radioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtPessoas = findViewById(R.id.edtPessoas);
        edtMesa = findViewById(R.id.edtMesa);
        txtResultado = findViewById(R.id.txtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);
        radioGroup = findViewById(R.id.radioGroup);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = radioGroup.getCheckedRadioButtonId();
                RadioButton radioButton = findViewById(id);
                String taxa = radioButton.getText().toString();
                String qtdPessoas = edtPessoas.getText().toString();
                String mesa = edtMesa.getText().toString();
                int qtdPessoasInt = Integer.parseInt(qtdPessoas);
                double qtdMesaDouble = Double.parseDouble(mesa);
                double total = 0.0;
                if (taxa.equals("10"))
                    total = qtdMesaDouble * 1.10 / qtdPessoasInt;
                else  if (taxa.equals("15"))
                    total = qtdMesaDouble * 1.15 / qtdPessoasInt;
                else
                    total = qtdMesaDouble * 1.20 / qtdPessoasInt;
                StringBuilder total_final = new StringBuilder("Valor total por pessoa: ");
                total_final.append(String.format("%.2f", total));
                txtResultado.setText(total_final.toString());

            }
        });
    }
}