package p000;

import androidx.webkit.internal.WebNavigationClientAdapter;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewPageBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gu4 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6142a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WebViewPageBoundaryInterface f6143b;

    public /* synthetic */ gu4(WebViewPageBoundaryInterface webViewPageBoundaryInterface, int i) {
        this.f6142a = i;
        this.f6143b = webViewPageBoundaryInterface;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f6142a;
        WebViewPageBoundaryInterface webViewPageBoundaryInterface = this.f6143b;
        switch (i) {
            case 0:
                return WebNavigationClientAdapter.lambda$onFirstContentfulPaint$6(webViewPageBoundaryInterface);
            case 1:
                return WebNavigationClientAdapter.lambda$onPageDeleted$3(webViewPageBoundaryInterface);
            case 2:
                return WebNavigationClientAdapter.lambda$onPageLoadEventFired$4(webViewPageBoundaryInterface);
            default:
                return WebNavigationClientAdapter.lambda$onPageDOMContentLoadedEventFired$5(webViewPageBoundaryInterface);
        }
    }
}
