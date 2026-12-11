package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j52 implements Comparable {
    public static final i52 Companion = new i52();

    /* JADX INFO: renamed from: b */
    public static final j52 f8187b = new j52();

    /* JADX INFO: renamed from: a */
    public final int f8188a = 132106;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        j52 j52Var = (j52) obj;
        j52Var.getClass();
        return this.f8188a - j52Var.f8188a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        j52 j52Var = obj instanceof j52 ? (j52) obj : null;
        return j52Var != null && this.f8188a == j52Var.f8188a;
    }

    public final int hashCode() {
        return this.f8188a;
    }

    public final String toString() {
        return "2.4.10";
    }
}
