package com.example.amm2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText surfaceMaison;
    private EditText nbPieces;
    private CheckBox piscineCheck;
    private TextView txtResultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        surfaceMaison = findViewById(R.id.surfaceMaison);
        nbPieces = findViewById(R.id.nbPieces);
        piscineCheck = findViewById(R.id.piscineCheck);
        txtResultat = findViewById(R.id.txtResultat);
        Button btnCalcul = findViewById(R.id.btnCalcul);

        btnCalcul.setOnClickListener(v -> calculerImpot());
    }

    private void calculerImpot() {

        double surface = Double.parseDouble(surfaceMaison.getText().toString());
        int pieces = Integer.parseInt(nbPieces.getText().toString());
        boolean piscine = piscineCheck.isChecked();

        double impotBase = surface * 2.5;
        double supplementPieces = pieces * 75;
        double supplementPiscine = piscine ? 150 : 0;
        double total = impotBase + supplementPieces + supplementPiscine;

        txtResultat.setText("Impôt total : " + total + " DH");
    }
}