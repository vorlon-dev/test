package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class la0 extends AbstractC2939w {

    /* JADX INFO: renamed from: b */
    public static final jg1 f9752b = new jg1(12);

    /* JADX INFO: renamed from: a */
    public final String f9753a;

    public la0(String str) {
        super(f9752b);
        this.f9753a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof la0) && nz1.m7903b(this.f9753a, ((la0) obj).f9753a);
    }

    public final int hashCode() {
        return this.f9753a.hashCode();
    }

    public final String toString() {
        return ba0.m1379r(new StringBuilder("CoroutineName("), this.f9753a, ')');
    }
}
