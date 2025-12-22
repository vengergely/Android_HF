package com.example.hazi1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    String[] codeArray = {
            "EUR", "USD", "GBP", "AUD",
            "CAD", "CHF", "DKK", "HUF"
    };

    String[] nameArray = {
            "Euro", "Dolar american", "Lira sterlina", "Dolar australian",
            "Dolar canadian", "Franc elvetian", "Coroana daneza", "Forint maghiar"
    };

    String[] buyArray = {
            "4,4100 RON", "3,9750 RON", "6,1250 RON", "2,9600 RON",
            "3,0950 RON", "4,2300 RON", "0,5850 RON", "0,0136 RON"
    };

    String[] sellArray = {
            "4,5500 RON", "4,1450 RON", "6,3550 RON", "3,0600 RON",
            "3,2650 RON", "4,3300 RON", "0,6150 RON", "0,0146 RON"
    };

    Integer[] imageArray = {
            R.drawable.eur, // EUR helyett
            R.drawable.usd, // USD helyett
            R.drawable.gbp, // GBP helyett
            R.drawable.aud, // AUD helyett
            R.drawable.cad, // CAD helyett
            R.drawable.chf, // CHF helyett
            R.drawable.dkk, // DKK helyett
            R.drawable.huf  // HUF helyett
    };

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

        ListView lista = findViewById(R.id.myListView);

        CustomListViewAdapter adapter = new CustomListViewAdapter(
                this,
                codeArray,
                nameArray,
                buyArray,
                sellArray,
                imageArray
        );

        // 3. Adapter összekötése a listával
        lista.setAdapter(adapter);

        // 4. FELADAT: Kattintásra Toast (Pénznem + Vételi ár)
        lista.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Kiválasztjuk az adott sor adatait
                String selectedName = nameArray[position];
                String selectedBuyPrice = buyArray[position];

                // Kiírás
                Toast.makeText(
                        MainActivity.this,
                        "Pénznem: " + selectedName + "\nVételi ár: " + selectedBuyPrice,
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}