package p000;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oq3 extends pd6 {

    /* JADX INFO: renamed from: k */
    public final pd6 f12849k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ pq3 f12850l;

    public oq3(pq3 pq3Var, pd6 pd6Var) {
        this.f12850l = pq3Var;
        this.f12849k = pd6Var;
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: D */
    public final void mo8559D(j64 j64Var) {
        this.f12849k.mo8559D(j64Var);
        this.f12850l.f13590Y.execute(new vl2(this, 8));
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: E */
    public final void mo8560E(kr2 kr2Var) {
        C3045yf c3045yf = kr2Var.f9417b;
        C2956wf c2956wf = pq3.f13587Z;
        if (c3045yf.f19636a.get(c2956wf) != null) {
            C0522cg.m1953m("RetryingNameResolver can only be used once to wrap a NameResolver");
            return;
        }
        List list = Collections.EMPTY_LIST;
        C3045yf c3045yf2 = C3045yf.f19635b;
        List list2 = kr2Var.f9416a;
        jr2 jr2Var = kr2Var.f9418c;
        c3045yf.getClass();
        nq3 nq3Var = new nq3(this.f12850l);
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(c2956wf, nq3Var);
        for (Map.Entry entry : c3045yf.f19636a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((C2956wf) entry.getKey(), entry.getValue());
            }
        }
        this.f12849k.mo8560E(new kr2(list2, new C3045yf(identityHashMap), jr2Var));
    }
}
