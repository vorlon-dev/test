package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nq4 extends x44 {

    /* JADX INFO: renamed from: a */
    public final Object f11307a;

    /* JADX INFO: renamed from: b */
    public final int f11308b;

    /* JADX INFO: renamed from: c */
    public final xp0 f11309c;

    public nq4(Object obj, int i, xp0 xp0Var) {
        obj.getClass();
        if (i == 0) {
            throw null;
        }
        this.f11307a = obj;
        this.f11308b = i;
        this.f11309c = xp0Var;
    }

    @Override // p000.x44
    /* JADX INFO: renamed from: a */
    public final Object mo6604a() {
        return this.f11307a;
    }

    @Override // p000.x44
    /* JADX INFO: renamed from: b */
    public final x44 mo6605b(String str, n91 n91Var) {
        Object obj = this.f11307a;
        return ((Boolean) n91Var.invoke(obj)).booleanValue() ? this : new jw0(obj, str, this.f11309c, this.f11308b);
    }
}
