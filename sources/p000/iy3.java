package p000;

import com.google.firebase.sessions.SessionDetails$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@dx3
public final class iy3 {
    public static final SessionDetails$Companion Companion = new SessionDetails$Companion();

    /* JADX INFO: renamed from: a */
    public final String f7633a;

    /* JADX INFO: renamed from: b */
    public final String f7634b;

    /* JADX INFO: renamed from: c */
    public final int f7635c;

    /* JADX INFO: renamed from: d */
    public final long f7636d;

    public /* synthetic */ iy3(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, hy3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f7633a = str;
        this.f7634b = str2;
        this.f7635c = i2;
        this.f7636d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy3)) {
            return false;
        }
        iy3 iy3Var = (iy3) obj;
        return nz1.m7903b(this.f7633a, iy3Var.f7633a) && nz1.m7903b(this.f7634b, iy3Var.f7634b) && this.f7635c == iy3Var.f7635c && this.f7636d == iy3Var.f7636d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7636d) + ((Integer.hashCode(this.f7635c) + ba0.m1367f(this.f7633a.hashCode() * 31, 31, this.f7634b)) * 31);
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.f7633a + ", firstSessionId=" + this.f7634b + ", sessionIndex=" + this.f7635c + ", sessionStartTimestampUs=" + this.f7636d + ')';
    }

    public iy3(String str, String str2, int i, long j) {
        this.f7633a = str;
        this.f7634b = str2;
        this.f7635c = i;
        this.f7636d = j;
    }
}
