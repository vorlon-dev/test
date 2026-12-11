package p000;

import com.music.innertube.models.body.EditPlaylistBody$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class zp0 {
    public static final EditPlaylistBody$Companion Companion = new EditPlaylistBody$Companion();

    /* JADX INFO: renamed from: d */
    public static final w52[] f20670d = {null, null, tx3.m10190r(i62.f6985a, new v90(10))};

    /* JADX INFO: renamed from: a */
    public final n80 f20671a;

    /* JADX INFO: renamed from: b */
    public final String f20672b;

    /* JADX INFO: renamed from: c */
    public final List f20673c;

    public /* synthetic */ zp0(int i, n80 n80Var, String str, List list) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, yp0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f20671a = n80Var;
        this.f20672b = str;
        this.f20673c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zp0)) {
            return false;
        }
        zp0 zp0Var = (zp0) obj;
        return nz1.m7903b(this.f20671a, zp0Var.f20671a) && nz1.m7903b(this.f20672b, zp0Var.f20672b) && nz1.m7903b(this.f20673c, zp0Var.f20673c);
    }

    public final int hashCode() {
        return this.f20673c.hashCode() + ba0.m1367f(this.f20671a.hashCode() * 31, 31, this.f20672b);
    }

    public final String toString() {
        return "EditPlaylistBody(context=" + this.f20671a + ", playlistId=" + this.f20672b + ", actions=" + this.f20673c + ")";
    }
}
