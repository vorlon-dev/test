package p000;

/* JADX INFO: renamed from: mk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2526mk extends jc0 {

    /* JADX INFO: renamed from: a */
    public final long f10661a;

    /* JADX INFO: renamed from: b */
    public final String f10662b;

    /* JADX INFO: renamed from: c */
    public final String f10663c;

    /* JADX INFO: renamed from: d */
    public final long f10664d;

    /* JADX INFO: renamed from: e */
    public final int f10665e;

    public C2526mk(long j, String str, String str2, long j2, int i) {
        this.f10661a = j;
        this.f10662b = str;
        this.f10663c = str2;
        this.f10664d = j2;
        this.f10665e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jc0) {
            C2526mk c2526mk = (C2526mk) ((jc0) obj);
            if (this.f10661a == c2526mk.f10661a && this.f10662b.equals(c2526mk.f10662b)) {
                String str = c2526mk.f10663c;
                String str2 = this.f10663c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.f10664d == c2526mk.f10664d && this.f10665e == c2526mk.f10665e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f10661a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f10662b.hashCode()) * 1000003;
        String str = this.f10663c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j2 = this.f10664d;
        return this.f10665e ^ ((iHashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Frame{pc=");
        sb.append(this.f10661a);
        sb.append(", symbol=");
        sb.append(this.f10662b);
        sb.append(", file=");
        sb.append(this.f10663c);
        sb.append(", offset=");
        sb.append(this.f10664d);
        sb.append(", importance=");
        return n32.m7630f(this.f10665e, "}", sb);
    }
}
