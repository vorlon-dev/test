package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class an4 implements Comparable {
    public static final zm4 Companion = new zm4();

    /* JADX INFO: renamed from: a */
    public final byte f446a;

    public /* synthetic */ an4(byte b) {
        this.f446a = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return nz1.m7911j(this.f446a & 255, ((an4) obj).f446a & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof an4) {
            return this.f446a == ((an4) obj).f446a;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f446a);
    }

    public final String toString() {
        return String.valueOf(this.f446a & 255);
    }
}
