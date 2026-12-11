package p000;

import com.music.innertube.models.body.CreatePlaylistBody$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class id0 {
    public static final CreatePlaylistBody$Companion Companion = new CreatePlaylistBody$Companion();

    /* JADX INFO: renamed from: e */
    public static final w52[] f7138e = {null, null, null, tx3.m10190r(i62.f6985a, new v90(7))};

    /* JADX INFO: renamed from: a */
    public final n80 f7139a;

    /* JADX INFO: renamed from: b */
    public final String f7140b;

    /* JADX INFO: renamed from: c */
    public final String f7141c;

    /* JADX INFO: renamed from: d */
    public final List f7142d;

    public /* synthetic */ id0(int i, n80 n80Var, String str, String str2, List list) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, hd0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f7139a = n80Var;
        this.f7140b = str;
        if ((i & 4) == 0) {
            this.f7141c = "PRIVATE";
        } else {
            this.f7141c = str2;
        }
        if ((i & 8) == 0) {
            this.f7142d = null;
        } else {
            this.f7142d = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id0)) {
            return false;
        }
        id0 id0Var = (id0) obj;
        return nz1.m7903b(this.f7139a, id0Var.f7139a) && nz1.m7903b(this.f7140b, id0Var.f7140b) && nz1.m7903b(this.f7141c, id0Var.f7141c) && nz1.m7903b(this.f7142d, id0Var.f7142d);
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(ba0.m1367f(this.f7139a.hashCode() * 31, 31, this.f7140b), 31, this.f7141c);
        List list = this.f7142d;
        return iM1367f + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "CreatePlaylistBody(context=" + this.f7139a + ", title=" + this.f7140b + ", privacyStatus=" + this.f7141c + ", videoIds=" + this.f7142d + ")";
    }
}
