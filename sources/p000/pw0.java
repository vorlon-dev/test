package p000;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pw0 extends rs3 {

    /* JADX INFO: renamed from: e */
    public final HashMap f13723e = new HashMap();

    @Override // p000.rs3
    /* JADX INFO: renamed from: a */
    public final os3 mo9008a(Object obj) {
        return (os3) this.f13723e.get(obj);
    }

    @Override // p000.rs3
    /* JADX INFO: renamed from: b */
    public final Object mo9009b(Object obj) {
        Object objMo9009b = super.mo9009b(obj);
        this.f13723e.remove(obj);
        return objMo9009b;
    }
}
