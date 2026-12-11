package p000;

/* JADX INFO: renamed from: j9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2357j9 implements InterfaceC2513m9 {

    /* JADX INFO: renamed from: a */
    public final long f8277a;

    public C2357j9(long j) {
        this.f8277a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2357j9) && this.f8277a == ((C2357j9) obj).f8277a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8277a);
    }

    public final String toString() {
        return "ForegroundAnr(durationMs=" + this.f8277a + ')';
    }
}
