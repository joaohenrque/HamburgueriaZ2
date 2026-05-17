package com.example.hamburgueriaz; // Ajuste para o nome do seu pacote

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // Variáveis globais
    private int quantidade = 1;
    private final int PRECO_BASE = 20;

    // Componentes da Interface
    private EditText editNomeCliente;
    private CheckBox checkBacon, checkQueijo, checkOnionRings;
    private TextView textQuantidade, textResumo, textPrecoTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vinculando as views do XML com o Java
        editNomeCliente = findViewById(R.id.editNomeCliente);
        checkBacon = findViewById(R.id.checkBacon);
        checkQueijo = findViewById(R.id.checkQueijo);
        checkOnionRings = findViewById(R.id.checkOnionRings);
        textQuantidade = findViewById(R.id.textQuantidade);
        textResumo = findViewById(R.id.textResumo);
        textPrecoTotal = findViewById(R.id.textPrecoTotal);

        Button btnAdicionar = findViewById(R.id.btnAdicionar);
        Button btnSubtrair = findViewById(R.id.btnSubtrair);
        Button btnEnviarPedido = findViewById(R.id.btnEnviarPedido);

        // Ações dos botões (Etapa 5)
        btnAdicionar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                somar();
            }
        });

        btnSubtrair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                subtrair();
            }
        });

        // Ação do botão enviar (Etapa 6 e 7)
        btnEnviarPedido.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                enviarPedido();
            }
        });
    }

    // Etapa 5: Implementando as funções somar e subtrair
    private void somar() {
        quantidade++;
        textQuantidade.setText(String.valueOf(quantidade));
    }

    private void subtrair() {
        // Validação para não permitir quantidades negativas ou zero
        if (quantidade > 1) {
            quantidade--;
            textQuantidade.setText(String.valueOf(quantidade));
        } else {
            Toast.makeText(this, "A quantidade mínima é 1", Toast.LENGTH_SHORT).show();
        }
    }

    // Etapa 6: Função auxiliar para somar o valor total
    private int calcularTotal() {
        int valorAdicionais = 0;

        if (checkBacon.isChecked()) {
            valorAdicionais += 2;
        }
        if (checkQueijo.isChecked()) {
            valorAdicionais += 2;
        }
        if (checkOnionRings.isChecked()) {
            valorAdicionais += 3;
        }

        return (PRECO_BASE + valorAdicionais) * quantidade;
    }

    // Etapa 6: Gerar resumo e Etapa 7: Enviar por e-mail (Intent)
    private void enviarPedido() {
        String nome = editNomeCliente.getText().toString();

        if (nome.isEmpty()) {
            Toast.makeText(this, "Por favor, digite seu nome", Toast.LENGTH_SHORT).show();
            return;
        }

        String temBacon = checkBacon.isChecked() ? "Sim" : "Não";
        String temQueijo = checkQueijo.isChecked() ? "Sim" : "Não";
        String temOnion = checkOnionRings.isChecked() ? "Sim" : "Não";

        int precoFinal = calcularTotal();

        // Construindo a mensagem do resumo conforme especificado
        String mensagemResumo = nome + "\n" +
                "Tem Bacon? " + temBacon + "\n" +
                "Tem Queijo? " + temQueijo + "\n" +
                "Tem Onion Rings? " + temOnion + "\n" +
                "Quantidade: " + quantidade + "\n" +
                "Preço final: R$ " + precoFinal;

        // Atualizando a tela
        textResumo.setText(mensagemResumo);
        textPrecoTotal.setText("Preço final: R$ " + precoFinal);

        // Etapa 7: Intent para enviar e-mail
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:pedido@hamburgueriaz.com")); // Garante que apenas apps de email respondam
        intent.putExtra(Intent.EXTRA_SUBJECT, "Pedido de " + nome);
        intent.putExtra(Intent.EXTRA_TEXT, mensagemResumo);

        // Verifica se há algum app que possa lidar com o Intent antes de iniciar
        try {
            // Tenta abrir o aplicativo de e-mail diretamente
            startActivity(intent);
        } catch (android.content.ActivityNotFoundException ex) {
            // Se der erro (não tiver app de e-mail), ele avisa o usuário sem travar o app
            Toast.makeText(this, "Nenhum aplicativo de e-mail encontrado.", Toast.LENGTH_SHORT).show();
        }
    }
}