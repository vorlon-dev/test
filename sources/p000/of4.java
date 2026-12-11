package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class of4 {
    public static final nf4 Companion = new nf4();

    /* JADX INFO: renamed from: a */
    public final Boolean f11792a;

    public of4(Boolean bool) {
        this.f11792a = bool;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(of4.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return rl5.m9587b(this.f11792a, ((of4) obj).f11792a);
    }

    public final int hashCode() {
        return rl5.m9588c(this.f11792a) + (of4.class.hashCode() * 31);
    }

    public final String toString() {
        return "ToggleMessage(enable=" + this.f11792a + ")";
    }
}
