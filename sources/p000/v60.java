package p000;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.LinkedHashSet;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class v60 implements kk1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f17483a;

    /* JADX INFO: renamed from: v60$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2907a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        public boolean f17484a;

        /* JADX INFO: renamed from: b */
        public final l91 f17485b;

        /* JADX INFO: renamed from: c */
        public final LinkedHashSet f17486c;

        public C2907a(boolean z, l91 l91Var) {
            l91Var.getClass();
            this.f17484a = z;
            this.f17485b = l91Var;
            this.f17486c = new LinkedHashSet();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            boolean z;
            network.getClass();
            synchronized (this) {
                this.f17486c.add(network);
                z = this.f17484a;
                this.f17484a = true;
            }
            if (z) {
                return;
            }
            this.f17485b.invoke();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            network.getClass();
            synchronized (this) {
                try {
                    this.f17486c.remove(network);
                    if (this.f17486c.isEmpty()) {
                        this.f17484a = false;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public v60(ck1 ck1Var) {
        ck1Var.getClass();
        this.f17483a = ck1Var;
    }
}
