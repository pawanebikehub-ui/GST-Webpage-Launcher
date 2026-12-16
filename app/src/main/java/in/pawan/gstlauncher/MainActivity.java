
package in.pawan.gstlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.SslErrorHandler;
import android.net.http.SslError;
import android.webkit.WebResourceRequest;
import android.util.Log;
import android.widget.Toast;

public class MainActivity extends Activity {

    private WebView webView;

    private static final String GST_URL =
        "https://services.gst.gov.in/services/searchtp";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setLoadsImagesAutomatically(true);

        webView.setWebChromeClient(new WebChromeClient());

        webView.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(
                WebView view, WebResourceRequest request) {
                return false;
            }

            @Override
            public void onReceivedSslError(
                WebView view,
                SslErrorHandler handler,
                SslError error) {

                handler.cancel();

                String details =
                    "SSL Error: " + error.toString()
                    + " Code: " + error.getPrimaryError()
                    + " URL: " + error.getUrl();

                Log.e("GST_SSL", details);

                Toast.makeText(
                    MainActivity.this,
                    "GST SSL Error Code: "
                        + error.getPrimaryError(),
                    Toast.LENGTH_LONG
                ).show();
            }
        });

        webView.loadUrl(GST_URL);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}
