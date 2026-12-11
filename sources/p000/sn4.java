package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sn4 implements Comparable {
    public static final rn4 Companion = new rn4();

    /* JADX INFO: renamed from: a */
    public final short f15604a;

    public /* synthetic */ sn4(short s) {
        this.f15604a = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return nz1.m7911j(this.f15604a & 65535, ((sn4) obj).f15604a & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sn4) {
            return this.f15604a == ((sn4) obj).f15604a;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f15604a);
    }

    public final String toString() {
        return String.valueOf(this.f15604a & 65535);
    }
}
