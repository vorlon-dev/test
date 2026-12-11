package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l22 implements m13 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9619a;

    public /* synthetic */ l22(int i) {
        this.f9619a = i;
    }

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        switch (this.f9619a) {
            case 0:
                throw new xr0("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                n13 n13Var = (n13) obj2;
                n13Var.mo7612a(ph3.f13446g, entry.getKey());
                n13Var.mo7612a(ph3.f13447h, entry.getValue());
                return;
            default:
                throw new xr0("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
