package com.example.hazi3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Product> productList;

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

        EditText edtName = findViewById(R.id.edtProductName);
        EditText edtPrice = findViewById(R.id.edtProductPrice);
        Button btnAdd = findViewById(R.id.btnAddProduct);
        Button btnCancel = findViewById(R.id.btnCancel);
        Button btnShow = findViewById(R.id.btnShowProducts);
        TextView txtResult = findViewById(R.id.txtResult);

        productList = new ArrayList<>();

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString();
                String priceStr = edtPrice.getText().toString();

                if (!name.isEmpty() && !priceStr.isEmpty()) {
                    try {
                        int price = Integer.parseInt(priceStr);

                        Product newProduct = new Product(name, price);
                        productList.add(newProduct);

                        Toast.makeText(MainActivity.this, "Termék hozzáadva!", Toast.LENGTH_SHORT).show();

                        edtName.setText("");
                        edtPrice.setText("");
                        edtName.requestFocus();

                    } catch (NumberFormatException e) {
                        Toast.makeText(MainActivity.this, "Az árnak számnak kell lennie!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Kérlek tölts ki minden mezőt!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edtName.setText("");
                edtPrice.setText("");
                txtResult.setText(getString(R.string.no_products));
                Toast.makeText(MainActivity.this, "Mezők törölve", Toast.LENGTH_SHORT).show();
            }
        });

        btnShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (productList.isEmpty()) {
                    txtResult.setText("A lista üres.");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (Product p : productList) {
                        sb.append(p.toString()).append("\n");
                    }
                    txtResult.setText(sb.toString());
                }
            }
        });
    }
}