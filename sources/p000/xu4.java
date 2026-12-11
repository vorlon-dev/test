package p000;

import android.webkit.WebView;
import androidx.webkit.WebViewRenderProcess;
import androidx.webkit.WebViewRenderProcessClient;
import androidx.webkit.internal.WebViewRenderProcessImpl;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xu4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19199a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WebViewRenderProcessClient f19200b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ WebView f19201c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ WebViewRenderProcess f19202d;

    public /* synthetic */ xu4(WebViewRenderProcessClient webViewRenderProcessClient, WebView webView, WebViewRenderProcessImpl webViewRenderProcessImpl, int i) {
        this.f19199a = i;
        this.f19200b = webViewRenderProcessClient;
        this.f19201c = webView;
        this.f19202d = webViewRenderProcessImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19199a) {
            case 0:
                this.f19200b.onRenderProcessResponsive(this.f19201c, this.f19202d);
                break;
            default:
                this.f19200b.onRenderProcessUnresponsive(this.f19201c, this.f19202d);
                break;
        }
    }
}
