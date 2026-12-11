package p000;

/* JADX INFO: renamed from: ax */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0449ax extends C1289cx {

    /* JADX INFO: renamed from: a */
    public final Throwable f1173a;

    public C0449ax(Throwable th) {
        this.f1173a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0449ax) {
            return nz1.m7903b(this.f1173a, ((C0449ax) obj).f1173a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f1173a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p000.C1289cx
    public final String toString() {
        return "Closed(" + this.f1173a + ')';
    }
}
