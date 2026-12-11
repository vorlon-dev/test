package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ox0 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qx0 f12987a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f12988b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f12989c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f12990d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox0(qx0 qx0Var, List<String> list, boolean z, List<String> list2) {
        super(0);
        this.f12987a = qx0Var;
        this.f12988b = list;
        this.f12989c = z;
        this.f12990d = list2;
    }

    @Override // p000.l91
    public final Object invoke() {
        return this.f12987a.m9410a(this.f12989c, false, this.f12988b, this.f12990d);
    }
}
