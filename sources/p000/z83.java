package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class z83 implements InterfaceC0451az {

    /* JADX INFO: renamed from: a */
    public final Class f20381a;

    public z83(Class cls) {
        cls.getClass();
        this.f20381a = cls;
    }

    @Override // p000.InterfaceC0451az
    /* JADX INFO: renamed from: c */
    public final Class mo1298c() {
        return this.f20381a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z83) {
            return nz1.m7903b(this.f20381a, ((z83) obj).f20381a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20381a.hashCode();
    }

    public final String toString() {
        return this.f20381a.toString() + " (Kotlin reflection is not available)";
    }
}
