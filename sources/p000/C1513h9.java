package p000;

/* JADX INFO: renamed from: h9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1513h9 implements InterfaceC2513m9 {

    /* JADX INFO: renamed from: a */
    public final long f6430a;

    public C1513h9(long j) {
        this.f6430a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1513h9) && this.f6430a == ((C1513h9) obj).f6430a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6430a);
    }

    public final String toString() {
        return "BackgroundWarning(durationMs=" + this.f6430a + ')';
    }
}
