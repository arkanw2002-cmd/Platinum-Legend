package com.azzadin.platinumlegend;
import android.app.Activity;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
public class MainActivity extends Activity {
  private WebView game;
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    requestWindowFeature(Window.FEATURE_NO_TITLE);
    getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
    game=new WebView(this);
    game.setBackgroundColor(0xff080b12);
    WebSettings s=game.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setDefaultTextEncodingName("UTF-8");
    game.setWebViewClient(new WebViewClient()); setContentView(game); game.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onBackPressed(){ if(game!=null) game.evaluateJavascript("backToMenu()",null); else super.onBackPressed(); }
  @Override protected void onDestroy(){if(game!=null)game.destroy();super.onDestroy();}
}
