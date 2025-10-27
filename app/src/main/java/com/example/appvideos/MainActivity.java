package com.example.appvideos;

import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
//Importamos librerias de videos descargados
import android.net.Uri;
import android.view.View;
import android.widget.MediaController;
import android.widget.VideoView;
// Importar librerías de Video Web
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Configuración del VideoView para reproducir un video local
        VideoView videoView = findViewById(R.id.videoView); // Obtiene la referencia al VideoView en el layout
        // Construye la URI del video en la carpeta raw
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.gufi_yuandme;
        // Convierte la cadena en una URI válida
        Uri uri = Uri.parse(videoPath);
        // Establece el video en el VideoView usando la URI
        videoView.setVideoURI(uri);
        // Agregar controles de reproducción al VideoView
        MediaController mediaController = new MediaController(this);
        // Crea un controlador de medios
        videoView.setMediaController(mediaController);
        // Asigna el controlador de medios al VideoView
        mediaController.setAnchorView(videoView);
        // Inicia la reproducción del video
        videoView.start();

        // Configuración del WebView para cargar un video de YouTube
        WebView webView = findViewById(R.id.webView);
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        String videoUrl = "https://www.youtube.com/embed/Rt3FbFnjkMg";
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl(videoUrl);

        //Configura el boton para reproducir un sonido cuendo se presiona
        findViewById(R.id.reproducir).setOnClickListener(new View.OnClickListener(){
            @NonNull
            @Override
            public void onClick(View v){
                MediaPlayer mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.sonido);
                mediaPlayer.start();
                //Listener para liberar los recursos de MediaPlayer cuando el sonido termina
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mp){
                        mp.release();
                    }
                });
            }
        });
    }
}