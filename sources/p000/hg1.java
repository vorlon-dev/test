package p000;

import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hg1 extends i61 {

    /* JADX INFO: renamed from: e */
    public final rl5 f6598e;

    /* JADX INFO: renamed from: f */
    public final n92 f6599f;

    public hg1(rl5 rl5Var, n92 n92Var) {
        jd1.m6448t(rl5Var, "delegate");
        this.f6598e = rl5Var;
        jd1.m6448t(n92Var, "healthListener");
        this.f6599f = n92Var;
    }

    @Override // p000.i61
    /* JADX INFO: renamed from: W */
    public final rl5 mo4517W() {
        return this.f6598e;
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: l */
    public final C3045yf mo3078l() {
        C3045yf c3045yfMo3078l = this.f6598e.mo3078l();
        c3045yfMo3078l.getClass();
        Boolean bool = Boolean.TRUE;
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(o92.f11671d, bool);
        for (Map.Entry entry : c3045yfMo3078l.f19636a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((C2956wf) entry.getKey(), entry.getValue());
            }
        }
        return new C3045yf(identityHashMap);
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: x */
    public final void mo3083x(n92 n92Var) {
        this.f6598e.mo3083x(new gg1(0, this, n92Var));
    }
}
