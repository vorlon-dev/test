package p000;

import com.google.firebase.sessions.ProcessData$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@dx3
public final class zf3 {
    public static final ProcessData$Companion Companion = new ProcessData$Companion();

    /* JADX INFO: renamed from: a */
    public final int f20483a;

    /* JADX INFO: renamed from: b */
    public final String f20484b;

    public /* synthetic */ zf3(int i, int i2, String str) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, yf3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f20483a = i2;
        this.f20484b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zf3)) {
            return false;
        }
        zf3 zf3Var = (zf3) obj;
        return this.f20483a == zf3Var.f20483a && nz1.m7903b(this.f20484b, zf3Var.f20484b);
    }

    public final int hashCode() {
        return this.f20484b.hashCode() + (Integer.hashCode(this.f20483a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProcessData(pid=");
        sb.append(this.f20483a);
        sb.append(", uuid=");
        return ba0.m1379r(sb, this.f20484b, ')');
    }

    public zf3(int i, String str) {
        str.getClass();
        this.f20483a = i;
        this.f20484b = str;
    }
}
