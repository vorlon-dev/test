package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.firebase.firestore.local.SQLiteDocumentOverlayCache;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bs3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1715a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1716b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1717c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1718d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f1719e;

    public /* synthetic */ bs3(Object obj, Object obj2, int i, Object obj3, int i2) {
        this.f1715a = i2;
        this.f1717c = obj;
        this.f1718d = obj2;
        this.f1716b = i;
        this.f1719e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1715a;
        Object obj = this.f1719e;
        int i2 = this.f1716b;
        Object obj2 = this.f1718d;
        Object obj3 = this.f1717c;
        switch (i) {
            case 0:
                ((SQLiteDocumentOverlayCache) obj3).lambda$processOverlaysInBackground$5((byte[]) obj2, i2, (Map) obj);
                return;
            default:
                C2527ml c2527ml = (C2527ml) obj3;
                C1393em c1393em = (C1393em) obj2;
                Runnable runnable = (Runnable) obj;
                gs3 gs3Var = (gs3) c2527ml.f10677w;
                int i3 = 1;
                try {
                    try {
                        gs3 gs3Var2 = (gs3) c2527ml.f10675f;
                        Objects.requireNonNull(gs3Var2);
                        gs3Var.m4303L(new ep4(gs3Var2, i3));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) c2527ml.f10673d).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            gs3Var.m4303L(new zh0(c2527ml, i2, 2, c1393em));
                        } else {
                            c2527ml.m7524c(c1393em, i2);
                        }
                        break;
                    } catch (za4 unused) {
                        ((lx4) c2527ml.f10672c).m7334M(c1393em, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }
}
