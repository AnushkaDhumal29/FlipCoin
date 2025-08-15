package com.v2v.flipcoin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView coinImage;
    TextView resultText;
    Button flipButton;
    Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        coinImage = findViewById(R.id.coinImage);
        resultText = findViewById(R.id.resultText);
        flipButton = findViewById(R.id.flipButton);
        random = new Random();

        flipButton.setOnClickListener(v -> {
            // First half of the flip: 0° to 90°
            ObjectAnimator halfFlip = ObjectAnimator.ofFloat(coinImage, "rotationY", 0f, 90f);
            halfFlip.setDuration(300);

            // Second half of the flip: 270° to 360°
            ObjectAnimator secondHalf = ObjectAnimator.ofFloat(coinImage, "rotationY", 270f, 360f);
            secondHalf.setDuration(300);

            // When the first half finishes, switch image and start second half
            halfFlip.addListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    int flipResult = random.nextInt(2);
                    if (flipResult == 0) {
                        coinImage.setImageResource(R.drawable.heads);
                        resultText.setText("Heads");
                    } else {
                        coinImage.setImageResource(R.drawable.tails);
                        resultText.setText("Tails");
                    }

                    // Continue second half rotation
                    secondHalf.start();
                }
            });

            // Start animation
            halfFlip.start();
        });
    }
}