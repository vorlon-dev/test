package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ch0 implements uk1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f2249a;

    /* JADX INFO: renamed from: b */
    public final Object f2250b;

    /* JADX INFO: renamed from: c */
    public d13 f2251c;

    public ch0(ck1 ck1Var) {
        ck1Var.getClass();
        this.f2249a = ck1Var;
        this.f2250b = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final d13 m1955a() {
        if (this.f2251c == null) {
            synchronized (this.f2250b) {
                try {
                    if (this.f2251c == null) {
                        h83 h83Var = new h83();
                        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f2249a).f3046e;
                        context.getClass();
                        this.f2251c = new d13(h83Var, context, 0, 4, null);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d13 d13Var = this.f2251c;
        d13Var.getClass();
        return d13Var;
    }
}
