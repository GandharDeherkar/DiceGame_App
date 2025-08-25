package com.v2v.dice;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView dice1, dice2;
    TextView resultText;
    Button rollButton;

    int[] diceImages = {
            R.drawable.dice1,
            R.drawable.dice2,
            R.drawable.dice3,
            R.drawable.dice4,
            R.drawable.dice5,
            R.drawable.dice6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dice1 = findViewById(R.id.dice1);
        dice2 = findViewById(R.id.dice2);
        resultText = findViewById(R.id.resultText);
        rollButton = findViewById(R.id.rollButton);

        rollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rollDice();
            }
        });
    }

    private void rollDice() {
        Random rand = new Random();
        int roll1 = rand.nextInt(6);
        int roll2 = rand.nextInt(6);

        dice1.setImageResource(diceImages[roll1]);
        dice2.setImageResource(diceImages[roll2]);

        if (roll1 > roll2) {
            resultText.setText("Player 1 Wins!");
        } else if (roll2 > roll1) {
            resultText.setText("Player 2 Wins!");
        } else {
            resultText.setText("It's a Draw!");
        }
    }
}