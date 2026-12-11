package p000;

import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.C2426a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h22 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final h22 f6299a = new h22();

    /* JADX INFO: renamed from: b */
    public static final g22 f6300b = g22.f5521b;

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        pd6.m8864f(nh0Var);
        return new C2426a((List) new C0020ae(v22.f17429a, 0).m10215e(nh0Var));
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f6300b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        C2426a c2426a = (C2426a) obj;
        c2426a.getClass();
        pd6.m8862e(tr0Var);
        v22 v22Var = v22.f17429a;
        ww3 descriptor = v22Var.getDescriptor();
        descriptor.getClass();
        C2787sd c2787sd = new C2787sd(descriptor, 1);
        int size = c2426a.size();
        q50 q50VarMo10107c = ((y64) tr0Var).mo10107c(c2787sd);
        Iterator<AbstractC2427b> it = c2426a.iterator();
        for (int i = 0; i < size; i++) {
            ((y64) q50VarMo10107c).m11501y(c2787sd, i, v22Var, it.next());
        }
        q50VarMo10107c.mo9036b(c2787sd);
    }
}
