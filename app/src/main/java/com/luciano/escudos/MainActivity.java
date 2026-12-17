package com.luciano.escudos;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView t = new TextView(this);
        t.setTextSize(18);
        t.setPadding(48, 48, 48, 48);
        t.setText("Escudos Android - Lote 1\n\n" + Escudos.demonstracao());
        ScrollView s = new ScrollView(this);
        s.addView(t);
        setContentView(s);
    }
}
