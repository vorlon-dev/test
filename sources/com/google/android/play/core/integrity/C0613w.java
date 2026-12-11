package com.google.android.play.core.integrity;

import android.content.Context;
import p000.C0522cg;
import p000.r55;
import p000.s15;
import p000.u15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.w */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0613w implements InterfaceC0564aw {

    /* JADX INFO: renamed from: a */
    private final C0613w f2626a = this;

    /* JADX INFO: renamed from: b */
    private final u15 f2627b;

    /* JADX INFO: renamed from: c */
    private final u15 f2628c;

    /* JADX INFO: renamed from: d */
    private final u15 f2629d;

    /* JADX INFO: renamed from: e */
    private final u15 f2630e;

    /* JADX INFO: renamed from: f */
    private final u15 f2631f;

    /* JADX INFO: renamed from: g */
    private final u15 f2632g;

    public C0613w(Context context, C0612v c0612v) {
        if (context == null) {
            C0522cg.m1954n("instance cannot be null");
            throw null;
        }
        r55 r55Var = new r55(context, 28);
        this.f2627b = r55Var;
        s15 s15VarM9716b = s15.m9716b(C0570bb.f2563a);
        this.f2628c = s15VarM9716b;
        C0562au c0562au = new C0562au(r55Var, C0604n.f2617a);
        this.f2629d = c0562au;
        s15 s15VarM9716b2 = s15.m9716b(new C0584bp(r55Var, s15VarM9716b, c0562au, C0604n.f2617a));
        this.f2630e = s15VarM9716b2;
        s15 s15VarM9716b3 = s15.m9716b(new C0589bu(s15VarM9716b2));
        this.f2631f = s15VarM9716b3;
        this.f2632g = s15.m9716b(new C0569ba(s15VarM9716b2, s15VarM9716b3));
    }

    @Override // com.google.android.play.core.integrity.InterfaceC0564aw
    /* JADX INFO: renamed from: a */
    public final StandardIntegrityManager mo2156a() {
        return (StandardIntegrityManager) this.f2632g.mo2137a();
    }
}
