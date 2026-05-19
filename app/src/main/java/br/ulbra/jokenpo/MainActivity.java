package br.ulbra.jokenpo;

import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageButton btPapel, btPedra, btTesoura;

    Button btReiniciar;

    TextView txPontuacao, txRes;

    ImageView imgBot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        txPontuacao = findViewById(R.id.txtPontuacao);
        imgBot = findViewById(R.id.imgBot);
        txRes = findViewById(R.id.txtRes);
        txPontuacao = findViewById(R.id.txtPontuacao);

        btPapel = findViewById(R.id.btnPapel);
        btPedra = findViewById(R.id.btnPedra);
        btTesoura = findViewById(R.id.btnTesoura);
        btReiniciar = findViewById(R.id.btnReiniciar);



        btTesoura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                opcaoSelecionado("tesoura");
            }
        });
        btPapel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                opcaoSelecionado("papel");

            }
        });
        btPedra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                opcaoSelecionado("pedra");

            }
        });
        btReiniciar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reiniciarJogo();
            }
        });
    }
    private int pontuacaoJogador = 0;
    private int pontuacaoBot = 0;

    public void opcaoSelecionado(String opcaoSelecionada) {
        String opcoes[] = {"pedra", "papel", "tesoura"};
        String opcaoApp = opcoes[new Random().nextInt(3)];

        switch (opcaoApp) {
            case "pedra":
                imgBot.setImageResource(R.drawable.cobblestone);
                break;
            case "papel":
                imgBot.setImageResource(R.drawable.paper);
                break;
            case "tesoura":
                imgBot.setImageResource(R.drawable.shears);
                break;
        }
//Bot ganhou
        if ((opcaoApp.equals("tesoura") && opcaoSelecionada.equals("papel")) ||
                (opcaoApp.equals("papel") && opcaoSelecionada.equals("pedra")) ||
                (opcaoApp.equals("pedra") && opcaoSelecionada.equals("tesoura"))) {
            txRes.setText("Você PERDEU... :(");

            pontuacaoBot++;

//Player ganhou
        } else if ((opcaoSelecionada.equals("tesoura") && opcaoApp.equals("papel")) ||
                (opcaoSelecionada.equals("papel") && opcaoApp.equals("pedra")) ||
                (opcaoSelecionada.equals("pedra") && opcaoApp.equals("tesoura"))) {
            txRes.setText("Você GANHOU... ;D");
            pontuacaoJogador++;

        } else {
            txRes.setText("Vocês EMPATARAM... :|");
        }

        atualizarPlacar();
    }

    public void atualizarPlacar() {
        txPontuacao.setText("Jogador: " + pontuacaoJogador + "\n APP: " + pontuacaoBot);
    }

    public void reiniciarJogo() {
        pontuacaoJogador = 0;
        pontuacaoBot = 0;
        atualizarPlacar();
        imgBot.setImageResource(R.drawable.img);//Reinicia a imagem
    }
}

