package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oy1 {

    /* JADX INFO: renamed from: a */
    public final String f13000a;

    /* JADX INFO: renamed from: b */
    public final ny1 f13001b;

    /* JADX INFO: renamed from: c */
    public final long f13002c;

    /* JADX INFO: renamed from: d */
    public final ry1 f13003d;

    public oy1(String str, ny1 ny1Var, long j, iz1 iz1Var) {
        this.f13000a = str;
        this.f13001b = ny1Var;
        this.f13002c = j;
        this.f13003d = iz1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oy1)) {
            return false;
        }
        oy1 oy1Var = (oy1) obj;
        return tx3.m10184l(this.f13000a, oy1Var.f13000a) && tx3.m10184l(this.f13001b, oy1Var.f13001b) && this.f13002c == oy1Var.f13002c && tx3.m10184l(null, null) && tx3.m10184l(this.f13003d, oy1Var.f13003d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13000a, this.f13001b, Long.valueOf(this.f13002c), null, this.f13003d});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f13000a, "description");
        u11VarM9565A.m10230b(this.f13001b, "severity");
        u11VarM9565A.m10229a(this.f13002c, "timestampNanos");
        u11VarM9565A.m10230b(null, "channelRef");
        u11VarM9565A.m10230b(this.f13003d, "subchannelRef");
        return u11VarM9565A.toString();
    }
}
