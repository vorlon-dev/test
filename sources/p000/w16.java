package p000;

import android.content.Intent;
import android.os.SystemClock;
import com.google.android.gms.measurement.internal.C0538b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w16 extends xj5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f18026e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f18027f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w16(Object obj, nv5 nv5Var, int i) {
        super(nv5Var);
        this.f18026e = i;
        this.f18027f = obj;
    }

    @Override // p000.xj5
    /* JADX INFO: renamed from: a */
    public final void mo3971a() {
        int i = this.f18026e;
        Object obj = this.f18027f;
        switch (i) {
            case 0:
                d26 d26Var = (d26) obj;
                f26 f26Var = d26Var.f3411d;
                f26Var.mo1242N();
                gu5 gu5Var = (gu5) f26Var.f19021a;
                gu5Var.f6175z.getClass();
                d26Var.m2864a(SystemClock.elapsedRealtime(), false, false);
                dn5 dn5Var = gu5Var.f6147C;
                gu5.m4320j(dn5Var);
                gu5Var.f6175z.getClass();
                dn5Var.m3136R(SystemClock.elapsedRealtime());
                break;
            case 1:
                t26 t26Var = (t26) obj;
                t26Var.m9931T();
                cs5 cs5Var = ((gu5) t26Var.f19021a).f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3244C.m12035a("Starting upload from DelayedRunnable");
                t26Var.f17438b.m2112q();
                break;
            default:
                C0538b c0538b = (C0538b) obj;
                c0538b.mo2084c().mo1242N();
                String str = (String) c0538b.f2463F.pollFirst();
                if (str != null) {
                    c0538b.mo2088e().getClass();
                    c0538b.f2481X = SystemClock.elapsedRealtime();
                    c0538b.mo2082b().f3244C.m12036b(str, "Sending trigger URI notification to app");
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intent.setPackage(str);
                    C0538b.m2057S(c0538b.f2458A.f6165a, intent);
                }
                c0538b.m2065H();
                break;
        }
    }
}
