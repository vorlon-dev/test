package com.google.android.play.core.integrity;

import android.content.Context;
import p000.C0522cg;
import p000.r55;
import p000.s15;
import p000.u15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.s */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0609s {

    /* JADX INFO: renamed from: a */
    private final C0609s f2619a = this;

    /* JADX INFO: renamed from: b */
    private final u15 f2620b;

    /* JADX INFO: renamed from: c */
    private final u15 f2621c;

    /* JADX INFO: renamed from: d */
    private final u15 f2622d;

    /* JADX INFO: renamed from: e */
    private final u15 f2623e;

    /* JADX INFO: renamed from: f */
    private final u15 f2624f;

    public C0609s(Context context, C0608r c0608r) {
        if (context == null) {
            C0522cg.m1954n("instance cannot be null");
            throw null;
        }
        r55 r55Var = new r55(context, 28);
        this.f2620b = r55Var;
        s15 s15VarM9716b = s15.m9716b(C0544ac.f2510a);
        this.f2621c = s15VarM9716b;
        C0562au c0562au = new C0562au(r55Var, C0600l.f2612a);
        this.f2622d = c0562au;
        s15 s15VarM9716b2 = s15.m9716b(new C0553al(r55Var, s15VarM9716b, c0562au, C0600l.f2612a));
        this.f2623e = s15VarM9716b2;
        this.f2624f = s15.m9716b(new C0543ab(s15VarM9716b2));
    }

    /* JADX INFO: renamed from: a */
    public final IntegrityManager m2188a() {
        return (IntegrityManager) this.f2624f.mo2137a();
    }
}
