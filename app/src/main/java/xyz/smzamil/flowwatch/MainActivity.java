package xyz.smzamil.flowwatch;
import android.app.Activity; import android.content.Intent; import android.net.Uri; import android.os.Bundle;
import android.webkit.*; import android.graphics.Color;
public class MainActivity extends Activity {
  WebView w;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    w = new WebView(this); w.setBackgroundColor(Color.parseColor("#0b0f1a")); setContentView(w);
    WebSettings s = w.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
    w.setWebViewClient(new WebViewClient() {
      @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
        Uri u = r.getUrl(); if ("file".equals(u.getScheme())) return false;
        startActivity(new Intent(Intent.ACTION_VIEW, u)); return true; } });
    w.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onBackPressed() { w.evaluateJavascript("window.goBack&&window.goBack()", v -> { if ("false".equals(v)) super.onBackPressed(); }); }
}
