package p000;

import com.google.protobuf.MessageLite;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class aq3 implements cq3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f1055a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uf2 f1056b;

    public aq3(uf2 uf2Var, Object obj) {
        this.f1056b = uf2Var;
        this.f1055a = obj;
    }

    @Override // p000.cq3
    /* JADX INFO: renamed from: a */
    public final void mo1206a(jq3 jq3Var) {
        j00 j00Var = jq3Var.f8622a;
        ih3 ih3Var = this.f1056b.f16962a.f15525d;
        ih3Var.getClass();
        j00Var.mo3244e(new hh3((MessageLite) this.f1055a, ih3Var.f7219a));
        jq3Var.f8622a.flush();
    }
}
