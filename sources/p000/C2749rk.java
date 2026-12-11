package p000;

/* JADX INFO: renamed from: rk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2749rk extends pc0 {

    /* JADX INFO: renamed from: a */
    public final String f14830a;

    public C2749rk(String str) {
        this.f14830a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pc0)) {
            return false;
        }
        return this.f14830a.equals(((C2749rk) ((pc0) obj)).f14830a);
    }

    public final int hashCode() {
        return this.f14830a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return vc4.m10665r(new StringBuilder("Log{content="), this.f14830a, "}");
    }
}
