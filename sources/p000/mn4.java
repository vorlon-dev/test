package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mn4 implements Comparable {
    public static final ln4 Companion = new ln4();

    /* JADX INFO: renamed from: a */
    public final long f10711a;

    public /* synthetic */ mn4(long j) {
        this.f10711a = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return nz1.m7912k(this.f10711a ^ Long.MIN_VALUE, ((mn4) obj).f10711a ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mn4) {
            return this.f10711a == ((mn4) obj).f10711a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f10711a);
    }

    public final String toString() {
        long j = this.f10711a;
        if (j >= 0) {
            AbstractC2606oe.m8084g(10);
            String string = Long.toString(j, 10);
            string.getClass();
            return string;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        AbstractC2606oe.m8084g(10);
        String string2 = Long.toString(j2, 10);
        string2.getClass();
        AbstractC2606oe.m8084g(10);
        String string3 = Long.toString(j3, 10);
        string3.getClass();
        return string2.concat(string3);
    }
}
