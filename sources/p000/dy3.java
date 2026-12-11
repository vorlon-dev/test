package p000;

import com.google.firebase.sessions.settings.SessionConfigs$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@dx3
public final class dy3 {
    public static final SessionConfigs$Companion Companion = new SessionConfigs$Companion();

    /* JADX INFO: renamed from: a */
    public final Boolean f3970a;

    /* JADX INFO: renamed from: b */
    public final Double f3971b;

    /* JADX INFO: renamed from: c */
    public final Integer f3972c;

    /* JADX INFO: renamed from: d */
    public final Integer f3973d;

    /* JADX INFO: renamed from: e */
    public final Long f3974e;

    public /* synthetic */ dy3(int i, Boolean bool, Double d, Integer num, Integer num2, Long l) {
        if (31 != (i & 31)) {
            u30.m10260U(i, 31, cy3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f3970a = bool;
        this.f3971b = d;
        this.f3972c = num;
        this.f3973d = num2;
        this.f3974e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy3)) {
            return false;
        }
        dy3 dy3Var = (dy3) obj;
        return nz1.m7903b(this.f3970a, dy3Var.f3970a) && nz1.m7903b(this.f3971b, dy3Var.f3971b) && nz1.m7903b(this.f3972c, dy3Var.f3972c) && nz1.m7903b(this.f3973d, dy3Var.f3973d) && nz1.m7903b(this.f3974e, dy3Var.f3974e);
    }

    public final int hashCode() {
        Boolean bool = this.f3970a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d = this.f3971b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.f3972c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f3973d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.f3974e;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.f3970a + ", sessionSamplingRate=" + this.f3971b + ", sessionTimeoutSeconds=" + this.f3972c + ", cacheDurationSeconds=" + this.f3973d + ", cacheUpdatedTimeSeconds=" + this.f3974e + ')';
    }

    public dy3(Boolean bool, Double d, Integer num, Integer num2, Long l) {
        this.f3970a = bool;
        this.f3971b = d;
        this.f3972c = num;
        this.f3973d = num2;
        this.f3974e = l;
    }
}
