package com.example.hazi1;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class CustomListViewAdapter extends ArrayAdapter<String> {

    private final Activity context;
    private final String[] codes;
    private final String[] names;
    private final String[] buyPrices;
    private final String[] sellPrices;
    private final Integer[] images;


    // Itt 6 dolgot kell fogadnia: context + 5 tömb
    public CustomListViewAdapter(Activity context,
                                 String[] codes,
                                 String[] names,
                                 String[] buyPrices,
                                 String[] sellPrices,
                                 Integer[] images) {

        super(context, R.layout.list_item, codes);

        this.context = context;
        this.codes = codes;
        this.names = names;
        this.buyPrices = buyPrices;
        this.sellPrices = sellPrices;
        this.images = images;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.list_item, null, true);

        // UI elemek
        TextView txtCode = rowView.findViewById(R.id.txtCode);
        TextView txtName = rowView.findViewById(R.id.txtName);
        TextView txtBuy = rowView.findViewById(R.id.txtBuyPrice);   // Ellenőrizd az ID-t a list_item.xml-ben!
        TextView txtSell = rowView.findViewById(R.id.txtSellPrice); // Ellenőrizd az ID-t a list_item.xml-ben!
        ImageView imgFlag = rowView.findViewById(R.id.imgFlag);

        // Adatok beírása
        txtCode.setText(codes[position]);
        txtName.setText(names[position]);
        txtBuy.setText(buyPrices[position]);
        txtSell.setText(sellPrices[position]);
        imgFlag.setImageResource(images[position]);

        return rowView;
    }
}