package p000;

import androidx.webkit.internal.WebNavigationClientAdapter;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewNavigationBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hu4 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6810a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WebViewNavigationBoundaryInterface f6811b;

    public /* synthetic */ hu4(WebViewNavigationBoundaryInterface webViewNavigationBoundaryInterface, int i) {
        this.f6810a = i;
        this.f6811b = webViewNavigationBoundaryInterface;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f6810a;
        WebViewNavigationBoundaryInterface webViewNavigationBoundaryInterface = this.f6811b;
        switch (i) {
            case 0:
                return WebNavigationClientAdapter.lambda$onNavigationStarted$0(webViewNavigationBoundaryInterface);
            case 1:
                return WebNavigationClientAdapter.lambda$onNavigationRedirected$1(webViewNavigationBoundaryInterface);
            default:
                return WebNavigationClientAdapter.lambda$onNavigationCompleted$2(webViewNavigationBoundaryInterface);
        }
    }
}
