package p000;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class eb0 {

    /* JADX INFO: renamed from: a */
    public final long f4212a;

    /* JADX INFO: renamed from: b */
    public final int f4213b;

    /* JADX INFO: renamed from: c */
    public final long f4214c;

    /* JADX INFO: renamed from: d */
    public final long f4215d;

    /* JADX INFO: renamed from: e */
    public final String f4216e;

    public /* synthetic */ eb0(long j, int i, long j2, long j3, String str, int i2, si0 si0Var) {
        this((i2 & 1) != 0 ? 259200000L : j, (i2 & 2) != 0 ? 50 : i, (i2 & 4) != 0 ? PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE : j2, (i2 & 8) != 0 ? PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED : j3, (i2 & 16) != 0 ? ".otlp" : str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb0)) {
            return false;
        }
        eb0 eb0Var = (eb0) obj;
        return this.f4212a == eb0Var.f4212a && this.f4213b == eb0Var.f4213b && this.f4214c == eb0Var.f4214c && this.f4215d == eb0Var.f4215d && nz1.m7903b(this.f4216e, eb0Var.f4216e);
    }

    public final int hashCode() {
        return this.f4216e.hashCode() + ((Long.hashCode(this.f4215d) + ((Long.hashCode(this.f4214c) + ((Integer.hashCode(this.f4213b) + (Long.hashCode(this.f4212a) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrashRetentionPolicy(maxReadAgeMillis=");
        sb.append(this.f4212a);
        sb.append(", maxRecordCount=");
        sb.append(this.f4213b);
        sb.append(", maxTotalBytes=");
        sb.append(this.f4214c);
        sb.append(", maxRecordBytes=");
        sb.append(this.f4215d);
        sb.append(", ownedSuffix=");
        return ba0.m1379r(sb, this.f4216e, ')');
    }

    public eb0(long j, int i, long j2, long j3, String str) {
        str.getClass();
        this.f4212a = j;
        this.f4213b = i;
        this.f4214c = j2;
        this.f4215d = j3;
        this.f4216e = str;
    }

    public eb0() {
        this(0L, 0, 0L, 0L, null, 31, null);
    }
}
