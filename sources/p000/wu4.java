package p000;

import android.webkit.ValueCallback;
import androidx.webkit.PrerenderOperationCallback;
import androidx.webkit.internal.WebViewProviderAdapter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wu4 implements ValueCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18558a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18559b;

    public /* synthetic */ wu4(Object obj, int i) {
        this.f18558a = i;
        this.f18559b = obj;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i = this.f18558a;
        Object obj2 = this.f18559b;
        switch (i) {
            case 0:
                ((PrerenderOperationCallback) obj2).onPrerenderActivated();
                break;
            case 1:
                WebViewProviderAdapter.lambda$prerenderUrlAsync$3((PrerenderOperationCallback) obj2, (Throwable) obj);
                break;
            case 2:
                ((PrerenderOperationCallback) obj2).onPrerenderActivated();
                break;
            case 3:
                WebViewProviderAdapter.lambda$prerenderUrlAsync$1((PrerenderOperationCallback) obj2, (Throwable) obj);
                break;
            default:
                ju4 ju4Var = (ju4) obj2;
                String str = (String) obj;
                ju4.C2384a c2384a = ju4.Companion;
                ju4Var.getClass();
                if (str == null || o74.m7986g1(str) || str.equals("null")) {
                    qd2.m9189d("calculateHeightAndShowWebViewAfterNewActivity: empty/null page metadata from WebView; skipping height update");
                } else {
                    try {
                        xd4.m11264f(true, new qu4(ju4Var, ju4Var.m6595g(ju4Var.f8717b, new JSONObject(str)), null));
                    } catch (JSONException e) {
                        String strConcat = "calculateHeightAndShowWebViewAfterNewActivity: could not parse page metadata; snippet=".concat(ju4.m6591c(str));
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.WARN, strConcat, e);
                        return;
                    }
                }
                break;
        }
    }
}
