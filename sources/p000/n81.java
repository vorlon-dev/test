package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n81 extends ok4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f11024a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f11025b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f11026c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f11027d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ p81 f11028e;

    public n81(p81 p81Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f11028e = p81Var;
        this.f11024a = obj;
        this.f11025b = arrayList;
        this.f11026c = obj2;
        this.f11027d = arrayList2;
    }

    @Override // p000.ok4, p000.mk4
    /* JADX INFO: renamed from: a */
    public final void mo4343a(nk4 nk4Var) {
        p81 p81Var = this.f11028e;
        Object obj = this.f11024a;
        if (obj != null) {
            p81Var.m8788t(obj, this.f11025b, null);
        }
        Object obj2 = this.f11026c;
        if (obj2 != null) {
            p81Var.m8788t(obj2, this.f11027d, null);
        }
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: c */
    public final void mo4340c(nk4 nk4Var) {
        nk4Var.m7786w(this);
    }
}
