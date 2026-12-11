package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i02 {
    public static final h02 Companion = new h02();

    /* JADX INFO: renamed from: a */
    public final Boolean f6888a;

    public i02(Boolean bool) {
        this.f6888a = bool;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(i02.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return rl5.m9587b(this.f6888a, ((i02) obj).f6888a);
    }

    public final int hashCode() {
        return rl5.m9588c(this.f6888a) + (i02.class.hashCode() * 31);
    }

    public final String toString() {
        return "IsEnabledMessage(enabled=" + this.f6888a + ")";
    }
}
