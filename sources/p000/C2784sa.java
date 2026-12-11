package p000;

import android.window.OnBackInvokedCallback;
import io.flutter.embedding.android.FlutterActivity;

/* JADX INFO: renamed from: sa */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2784sa implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15288a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15289b;

    public /* synthetic */ C2784sa(Object obj, int i) {
        this.f15288a = i;
        this.f15289b = obj;
    }

    public final void onBackInvoked() {
        int i = this.f15288a;
        Object obj = this.f15289b;
        switch (i) {
            case 0:
                ((LayoutInflaterFactory2C3039ya) obj).m11553E();
                break;
            case 1:
                ((FlutterActivity) obj).onBackPressed();
                break;
            case 2:
                ((l91) obj).invoke();
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
