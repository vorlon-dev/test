package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class of3 extends t63 {

    /* JADX INFO: renamed from: a */
    public final Object f11791a;

    public of3(Object obj) {
        this.f11791a = obj;
    }

    @Override // p000.t63
    /* JADX INFO: renamed from: a */
    public final Object mo4753a() {
        return this.f11791a;
    }

    @Override // p000.t63
    /* JADX INFO: renamed from: b */
    public final boolean mo4754b() {
        return true;
    }

    @Override // p000.t63
    /* JADX INFO: renamed from: c */
    public final Object mo4755c() {
        return this.f11791a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof of3) {
            return this.f11791a.equals(((of3) obj).f11791a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11791a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f11791a + ")";
    }
}
