package p000;

/* JADX INFO: renamed from: k9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2405k9 implements InterfaceC2513m9 {

    /* JADX INFO: renamed from: a */
    public final long f9021a;

    /* JADX INFO: renamed from: b */
    public final long f9022b;

    public C2405k9(long j, long j2) {
        this.f9021a = j;
        this.f9022b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2405k9)) {
            return false;
        }
        C2405k9 c2405k9 = (C2405k9) obj;
        return this.f9021a == c2405k9.f9021a && this.f9022b == c2405k9.f9022b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9022b) + (Long.hashCode(this.f9021a) * 31);
    }

    public final String toString() {
        return "FrozenProcess(actualSleepMs=" + this.f9021a + ", expectedSleepMs=" + this.f9022b + ')';
    }
}
