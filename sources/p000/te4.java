package p000;

import com.google.firebase.sessions.Time$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@dx3
public final class te4 {
    public static final Time$Companion Companion = new Time$Companion();

    /* JADX INFO: renamed from: a */
    public final long f16062a;

    /* JADX INFO: renamed from: b */
    public final long f16063b;

    /* JADX INFO: renamed from: c */
    public final long f16064c;

    public /* synthetic */ te4(long j, long j2, long j3, int i) {
        if (1 != (i & 1)) {
            u30.m10260U(i, 1, re4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f16062a = j;
        this.f16063b = (i & 2) == 0 ? j * 1000 : j2;
        if ((i & 4) == 0) {
            this.f16064c = j / 1000;
        } else {
            this.f16064c = j3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof te4) && this.f16062a == ((te4) obj).f16062a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f16062a);
    }

    public final String toString() {
        return "Time(ms=" + this.f16062a + ')';
    }

    public te4(long j) {
        this.f16062a = j;
        this.f16063b = j * 1000;
        this.f16064c = j / 1000;
    }
}
