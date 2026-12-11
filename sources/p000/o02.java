package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o02 extends gk4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ x91 f11504b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o02(Iterator it, x91 x91Var) {
        super(it);
        this.f11504b = x91Var;
    }

    @Override // p000.gk4
    /* JADX INFO: renamed from: a */
    public final Object mo1876a(Object obj) {
        return this.f11504b.apply(obj);
    }
}
