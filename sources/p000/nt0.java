package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nt0 {

    /* JADX INFO: renamed from: a */
    public final String f11352a;

    /* JADX INFO: renamed from: b */
    public final long f11353b;

    /* JADX INFO: renamed from: c */
    public final Map f11354c;

    public nt0(String str, long j, Map map) {
        map.getClass();
        this.f11352a = str;
        this.f11353b = j;
        this.f11354c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nt0)) {
            return false;
        }
        nt0 nt0Var = (nt0) obj;
        return this.f11352a.equals(nt0Var.f11352a) && this.f11353b == nt0Var.f11353b && nz1.m7903b(this.f11354c, nt0Var.f11354c);
    }

    public final int hashCode() {
        return this.f11354c.hashCode() + ((Long.hashCode(this.f11353b) + (this.f11352a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "EventMetadata(sessionId=" + this.f11352a + ", timestamp=" + this.f11353b + ", additionalCustomKeys=" + this.f11354c + ')';
    }
}
