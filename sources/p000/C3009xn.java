package p000;

import java.util.Objects;

/* JADX INFO: renamed from: xn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3009xn implements InterfaceC2967wn {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC3053yn f19071a;

    public C3009xn(AbstractC3053yn abstractC3053yn) {
        Objects.requireNonNull(abstractC3053yn);
        this.f19071a = abstractC3053yn;
    }

    @Override // p000.InterfaceC2967wn
    /* JADX INFO: renamed from: a */
    public final void mo7648a(n60 n60Var) {
        boolean zM7672j = n60Var.m7672j();
        AbstractC3053yn abstractC3053yn = this.f19071a;
        if (zM7672j) {
            abstractC3053yn.m11716k(null, abstractC3053yn.mo8035l());
            return;
        }
        InterfaceC2925vn interfaceC2925vn = abstractC3053yn.f19873u;
        if (interfaceC2925vn != null) {
            interfaceC2925vn.mo4283b(n60Var);
        }
    }
}
