package p000;

import com.music.innertube.models.C1025xc6ee1ee6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class lz4 {
    public static final C1025xc6ee1ee6 Companion = new C1025xc6ee1ee6();

    /* JADX INFO: renamed from: c */
    public static final w52[] f10280c = {tx3.m10190r(i62.f6985a, new lr4(3)), null};

    /* JADX INFO: renamed from: a */
    public final List f10281a;

    /* JADX INFO: renamed from: b */
    public final String f10282b;

    public /* synthetic */ lz4(String str, int i, List list) {
        if ((i & 1) == 0) {
            this.f10281a = null;
        } else {
            this.f10281a = list;
        }
        if ((i & 2) == 0) {
            this.f10282b = null;
        } else {
            this.f10282b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz4)) {
            return false;
        }
        lz4 lz4Var = (lz4) obj;
        return nz1.m7903b(this.f10281a, lz4Var.f10281a) && nz1.m7903b(this.f10282b, lz4Var.f10282b);
    }

    public final int hashCode() {
        List list = this.f10281a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.f10282b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ItemSectionRenderer(contents=" + this.f10281a + ", sectionIdentifier=" + this.f10282b + ")";
    }
}
