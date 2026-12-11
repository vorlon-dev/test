package p000;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d26 {

    /* JADX INFO: renamed from: a */
    public long f3408a;

    /* JADX INFO: renamed from: b */
    public long f3409b;

    /* JADX INFO: renamed from: c */
    public final w16 f3410c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ f26 f3411d;

    public d26(f26 f26Var) {
        this.f3411d = f26Var;
        gu5 gu5Var = (gu5) f26Var.f19021a;
        this.f3410c = new w16(this, gu5Var, 0);
        gu5Var.f6175z.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f3408a = jElapsedRealtime;
        this.f3409b = jElapsedRealtime;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2864a(long j, boolean z, boolean z2) {
        f26 f26Var = this.f3411d;
        f26Var.mo1242N();
        f26Var.m11056P();
        gu5 gu5Var = (gu5) f26Var.f19021a;
        boolean zM4325f = gu5Var.m4325f();
        cs5 cs5Var = gu5Var.f6170f;
        if (zM4325f) {
            bt5 bt5Var = gu5Var.f6169e;
            gu5.m4321k(bt5Var);
            ws5 ws5Var = bt5Var.f1734E;
            gu5Var.f6175z.getClass();
            ws5Var.m11091b(System.currentTimeMillis());
        }
        long j2 = j - this.f3408a;
        if (!z && j2 < 1000) {
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12036b(Long.valueOf(j2), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z2) {
            j2 = j - this.f3409b;
            this.f3409b = j;
        }
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12036b(Long.valueOf(j2), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        boolean z3 = !gu5Var.f6168d.m3634d0();
        zy5 zy5Var = gu5Var.f6145A;
        gu5.m4322l(zy5Var);
        j46.m6249L0(zy5Var.m12122S(z3), bundle, true);
        if (!z2) {
            zx5 zx5Var = gu5Var.f6146B;
            gu5.m4322l(zx5Var);
            zx5Var.m12098V(TtmlNode.TEXT_EMPHASIS_AUTO, "_e", bundle);
        }
        this.f3408a = j;
        w16 w16Var = this.f3410c;
        w16Var.m11326c();
        w16Var.m11325b(((Long) tq5.f16430p0.m9898a(null)).longValue());
        return true;
    }
}
