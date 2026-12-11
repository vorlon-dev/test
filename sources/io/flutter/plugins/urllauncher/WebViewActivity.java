package io.flutter.plugins.urllauncher;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Map;
import p000.nr0;
import p000.nz1;
import p000.si0;
import p000.tg2;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebViewActivity extends Activity {
    public static final String ACTION_CLOSE = "close action";
    public static final Companion Companion = new Companion(null);
    public static final String ENABLE_DOM_EXTRA = "enableDomStorage";
    public static final String ENABLE_JS_EXTRA = "enableJavaScript";
    public static final String URL_EXTRA = "url";
    private WebView webview;
    private final BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: io.flutter.plugins.urllauncher.WebViewActivity$broadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            intent.getClass();
            if (nz1.m7903b(intent.getAction(), WebViewActivity.ACTION_CLOSE)) {
                this.this$0.finish();
            }
        }
    };
    private final WebViewClient webViewClient = new WebViewClient() { // from class: io.flutter.plugins.urllauncher.WebViewActivity$webViewClient$1
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            webView.getClass();
            webResourceRequest.getClass();
            webView.loadUrl(webResourceRequest.getUrl().toString());
            return false;
        }
    };
    private final IntentFilter closeIntentFilter = new IntentFilter(ACTION_CLOSE);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class FlutterWebChromeClient extends WebChromeClient {
        public FlutterWebChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            message.getClass();
            final WebViewActivity webViewActivity = WebViewActivity.this;
            WebViewClient webViewClient = new WebViewClient() { // from class: io.flutter.plugins.urllauncher.WebViewActivity$FlutterWebChromeClient$onCreateWindow$webViewClient$1
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                    webView2.getClass();
                    webResourceRequest.getClass();
                    WebView webView3 = webViewActivity.webview;
                    if (webView3 != null) {
                        webView3.loadUrl(webResourceRequest.getUrl().toString());
                        return true;
                    }
                    nz1.m7896L("webview");
                    throw null;
                }
            };
            WebView webView2 = WebViewActivity.this.webview;
            if (webView2 == null) {
                nz1.m7896L("webview");
                throw null;
            }
            WebView webView3 = new WebView(webView2.getContext());
            webView3.setWebViewClient(webViewClient);
            Object obj = message.obj;
            obj.getClass();
            ((WebView.WebViewTransport) obj).setWebView(webView3);
            message.sendToTarget();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.webview = webView;
        setContentView(webView);
        String stringExtra = getIntent().getStringExtra(URL_EXTRA);
        if (stringExtra == null) {
            stringExtra = "about:blank";
        }
        boolean booleanExtra = getIntent().getBooleanExtra(ENABLE_JS_EXTRA, false);
        boolean booleanExtra2 = getIntent().getBooleanExtra(ENABLE_DOM_EXTRA, false);
        Map<String, String> mapExtractHeaders = Companion.extractHeaders(getIntent().getBundleExtra("com.android.browser.headers"));
        WebView webView2 = this.webview;
        if (webView2 == null) {
            nz1.m7896L("webview");
            throw null;
        }
        webView2.loadUrl(stringExtra, mapExtractHeaders);
        WebView webView3 = this.webview;
        if (webView3 == null) {
            nz1.m7896L("webview");
            throw null;
        }
        WebSettings settings = webView3.getSettings();
        settings.setJavaScriptEnabled(booleanExtra);
        settings.setDomStorageEnabled(booleanExtra2);
        WebView webView4 = this.webview;
        if (webView4 == null) {
            nz1.m7896L("webview");
            throw null;
        }
        webView4.setWebViewClient(this.webViewClient);
        WebView webView5 = this.webview;
        if (webView5 == null) {
            nz1.m7896L("webview");
            throw null;
        }
        webView5.getSettings().setSupportMultipleWindows(true);
        WebView webView6 = this.webview;
        if (webView6 == null) {
            nz1.m7896L("webview");
            throw null;
        }
        webView6.setWebChromeClient(new FlutterWebChromeClient());
        ym4.m11668A(this, this.broadcastReceiver, this.closeIntentFilter);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.broadcastReceiver);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            WebView webView = this.webview;
            if (webView == null) {
                nz1.m7896L("webview");
                throw null;
            }
            if (webView.canGoBack()) {
                WebView webView2 = this.webview;
                if (webView2 != null) {
                    webView2.goBack();
                    return true;
                }
                nz1.m7896L("webview");
                throw null;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final Intent createIntent(Context context, String str, boolean z, boolean z2, Bundle bundle) {
            context.getClass();
            str.getClass();
            bundle.getClass();
            Intent intentPutExtra = new Intent(context, (Class<?>) WebViewActivity.class).putExtra(WebViewActivity.URL_EXTRA, str).putExtra(WebViewActivity.ENABLE_JS_EXTRA, z).putExtra(WebViewActivity.ENABLE_DOM_EXTRA, z2).putExtra("com.android.browser.headers", bundle);
            intentPutExtra.getClass();
            return intentPutExtra;
        }

        public final Map<String, String> extractHeaders(Bundle bundle) {
            if (bundle == null) {
                return nr0.f11321a;
            }
            tg2 tg2Var = new tg2();
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (string != null) {
                    str.getClass();
                }
            }
            return tg2Var.m10025b();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getENABLE_DOM_EXTRA$io_flutter_plugins_urllauncher_url_launcher_android_release$annotations */
        public static /* synthetic */ void m5389xbdb1c59c() {
        }

        /* JADX INFO: renamed from: getENABLE_JS_EXTRA$io_flutter_plugins_urllauncher_url_launcher_android_release$annotations */
        public static /* synthetic */ void m5390x50a4570f() {
        }

        /* JADX INFO: renamed from: getURL_EXTRA$io_flutter_plugins_urllauncher_url_launcher_android_release$annotations */
        public static /* synthetic */ void m5391xe7265cd9() {
        }
    }
}
