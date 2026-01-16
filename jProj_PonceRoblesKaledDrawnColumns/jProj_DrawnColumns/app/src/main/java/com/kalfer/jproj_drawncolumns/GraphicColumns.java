package com.kalfer.jproj_drawncolumns;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GraphicColumns extends AppCompatActivity {
    private int alto1, alto2, alto3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_graphic_columns);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.relativeLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        RelativeLayout relativeLayout = findViewById(R.id.relativeLayout);
        Bundle bundle = getIntent().getExtras();
        alto1 = Integer.parseInt(bundle.getString("valor1"));
        alto2 = Integer.parseInt(bundle.getString("valor2"));
        alto3 = Integer.parseInt(bundle.getString("valor3"));
        Lienzo fondo = new Lienzo(this, alto1, alto2, alto3);
        relativeLayout.addView(fondo);
    }
    class Lienzo extends View {
        int h1, h2, h3;

        public Lienzo(Context context, int h1, int h2, int h3) {
            super(context);
            this.h1 = h1;
            this.h2 = h2;
            this.h3 = h3;
        }

        @Override
        protected void onDraw(Canvas canvas) {
            // Fondo blanco
            canvas.drawRGB(255, 255, 255);

            // Configuración de la pintura
            Paint paint = new Paint();

            // Altura base (y = 600)
            int y = 600;

            // Dibujar las columnas
            paint.setARGB(255, 255, 0, 0); // Rojo
            canvas.drawRect(10, y - h1, 160, y, paint); // Columna 1

            paint.setARGB(127, 0, 255, 0); // Verde
            canvas.drawRect(180, y - h2, 330, y, paint); // Columna 2

            paint.setARGB(240, 248, 255, 0); // Amarillo
            canvas.drawRect(350, y - h3, 500, y, paint); // Columna 3

            // Configuración de la pintura para la leyenda
            paint.setColor(Color.BLACK);
            paint.setTextSize(40);

            // Coordenadas del rectángulo de la leyenda
            int legendRectLeft = canvas.getWidth() - 410;
            int legendRectTop = canvas.getHeight() - 1150;
            int legendRectRight = canvas.getWidth() - 50;
            int legendRectBottom = canvas.getHeight() - 900;

            // Dibujar el rectángulo de la leyenda
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(Color.LTGRAY);
            canvas.drawRect(legendRectLeft, legendRectTop, legendRectRight, legendRectBottom, paint);

            // Dibujar los círculos y las leyendas
            paint.setStyle(Paint.Style.FILL);

            // Coordenadas para el primer círculo y texto
            int circleX = legendRectLeft + 50;
            int circleY = legendRectTop + 60;
            int textX = circleX + 60;

            // Círculo y leyenda para valor1
            paint.setColor(Color.RED);
            canvas.drawCircle(circleX, circleY, 20, paint);
            paint.setColor(Color.BLACK);
            canvas.drawText("Valor 1: " + h1, textX, circleY + 15, paint);

            // Círculo y leyenda para valor2
            paint.setColor(Color.GREEN);
            canvas.drawCircle(circleX, circleY + 70, 20, paint);
            paint.setColor(Color.BLACK);
            canvas.drawText("Valor 2: " + h2, textX, circleY + 85, paint);

            // Círculo y leyenda para valor3
            paint.setColor(Color.YELLOW);
            canvas.drawCircle(circleX, circleY + 140, 20, paint);
            paint.setColor(Color.BLACK);
            canvas.drawText("Valor 3: " + h3, textX, circleY + 155, paint);
        }

    }
}