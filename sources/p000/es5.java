package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class es5 {

    /* JADX INFO: renamed from: a */
    public final String f4563a;

    /* JADX INFO: renamed from: b */
    public final String f4564b;

    /* JADX INFO: renamed from: c */
    public final long f4565c;

    /* JADX INFO: renamed from: d */
    public final long f4566d;

    /* JADX INFO: renamed from: e */
    public final Bundle f4567e;

    public es5(long j, long j2, Bundle bundle, String str, String str2) {
        this.f4563a = str;
        this.f4564b = str2;
        this.f4567e = bundle;
        this.f4565c = j;
        this.f4566d = j2;
    }

    /* JADX INFO: renamed from: a */
    public static es5 m3444a(rk5 rk5Var) {
        String str = rk5Var.f14853a;
        String str2 = rk5Var.f14855c;
        return new es5(rk5Var.f14856d, rk5Var.f14857e, rk5Var.f14854b.m8914l(), str, str2);
    }

    /* JADX INFO: renamed from: b */
    public final rk5 m3445b() {
        pk5 pk5Var = new pk5(new Bundle(this.f4567e));
        return new rk5(this.f4563a, pk5Var, this.f4564b, this.f4565c, this.f4566d);
    }

    public final String toString() {
        String string = this.f4567e.toString();
        String str = this.f4564b;
        int length = String.valueOf(str).length();
        String str2 = this.f4563a;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        ba0.m1356B(sb, "origin=", str, ",name=", str2);
        return vc4.m10665r(sb, ",params=", string);
    }
}
