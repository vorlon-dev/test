package p000;

import android.os.Build;

/* JADX INFO: renamed from: bm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0484bm {

    /* JADX INFO: renamed from: a */
    public final int f1627a;

    /* JADX INFO: renamed from: b */
    public final int f1628b;

    /* JADX INFO: renamed from: c */
    public final long f1629c;

    /* JADX INFO: renamed from: d */
    public final long f1630d;

    /* JADX INFO: renamed from: e */
    public final boolean f1631e;

    /* JADX INFO: renamed from: f */
    public final int f1632f;

    public C0484bm(int i, int i2, long j, long j2, boolean z, int i3) {
        String str = Build.MODEL;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.PRODUCT;
        this.f1627a = i;
        if (str == null) {
            C0522cg.m1954n("Null model");
            throw null;
        }
        this.f1628b = i2;
        this.f1629c = j;
        this.f1630d = j2;
        this.f1631e = z;
        this.f1632f = i3;
        if (str2 == null) {
            C0522cg.m1954n("Null manufacturer");
            throw null;
        }
        if (str3 != null) {
            return;
        }
        C0522cg.m1954n("Null modelClass");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0484bm)) {
            return false;
        }
        C0484bm c0484bm = (C0484bm) obj;
        if (this.f1627a != c0484bm.f1627a) {
            return false;
        }
        String str = Build.MODEL;
        if (!str.equals(str) || this.f1628b != c0484bm.f1628b || this.f1629c != c0484bm.f1629c || this.f1630d != c0484bm.f1630d || this.f1631e != c0484bm.f1631e || this.f1632f != c0484bm.f1632f) {
            return false;
        }
        String str2 = Build.MANUFACTURER;
        if (!str2.equals(str2)) {
            return false;
        }
        String str3 = Build.PRODUCT;
        return str3.equals(str3);
    }

    public final int hashCode() {
        int iHashCode = (((((this.f1627a ^ 1000003) * 1000003) ^ Build.MODEL.hashCode()) * 1000003) ^ this.f1628b) * 1000003;
        long j = this.f1629c;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f1630d;
        return ((((this.f1632f ^ ((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f1631e ? 1231 : 1237)) * 1000003)) * 1000003) ^ Build.MANUFACTURER.hashCode()) * 1000003) ^ Build.PRODUCT.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceData{arch=");
        sb.append(this.f1627a);
        sb.append(", model=");
        sb.append(Build.MODEL);
        sb.append(", availableProcessors=");
        sb.append(this.f1628b);
        sb.append(", totalRam=");
        sb.append(this.f1629c);
        sb.append(", diskSpace=");
        sb.append(this.f1630d);
        sb.append(", isEmulator=");
        sb.append(this.f1631e);
        sb.append(", state=");
        sb.append(this.f1632f);
        sb.append(", manufacturer=");
        sb.append(Build.MANUFACTURER);
        sb.append(", modelClass=");
        return vc4.m10665r(sb, Build.PRODUCT, "}");
    }
}
