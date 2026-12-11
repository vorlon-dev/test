package p000;

import com.music.innertube.models.MusicPlaylistShelfRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class kp2 {
    public static final MusicPlaylistShelfRenderer$Companion Companion = new MusicPlaylistShelfRenderer$Companion();

    /* JADX INFO: renamed from: e */
    public static final w52[] f9388e;

    /* JADX INFO: renamed from: a */
    public final String f9389a;

    /* JADX INFO: renamed from: b */
    public final List f9390b;

    /* JADX INFO: renamed from: c */
    public final Integer f9391c;

    /* JADX INFO: renamed from: d */
    public final List f9392d;

    static {
        dn2 dn2Var = new dn2(6);
        i62 i62Var = i62.f6985a;
        f9388e = new w52[]{null, tx3.m10190r(i62Var, dn2Var), null, tx3.m10190r(i62Var, new dn2(7))};
    }

    public /* synthetic */ kp2(int i, String str, List list, Integer num, List list2) {
        if (1 != (i & 1)) {
            u30.m10260U(i, 1, jp2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f9389a = str;
        if ((i & 2) == 0) {
            this.f9390b = mr0.f10746a;
        } else {
            this.f9390b = list;
        }
        if ((i & 4) == 0) {
            this.f9391c = null;
        } else {
            this.f9391c = num;
        }
        if ((i & 8) == 0) {
            this.f9392d = null;
        } else {
            this.f9392d = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kp2)) {
            return false;
        }
        kp2 kp2Var = (kp2) obj;
        return nz1.m7903b(this.f9389a, kp2Var.f9389a) && nz1.m7903b(this.f9390b, kp2Var.f9390b) && nz1.m7903b(this.f9391c, kp2Var.f9391c) && nz1.m7903b(this.f9392d, kp2Var.f9392d);
    }

    public final int hashCode() {
        String str = this.f9389a;
        int iM7627c = n32.m7627c(this.f9390b, (str == null ? 0 : str.hashCode()) * 31, 31);
        Integer num = this.f9391c;
        int iHashCode = (iM7627c + (num == null ? 0 : num.hashCode())) * 31;
        List list = this.f9392d;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "MusicPlaylistShelfRenderer(playlistId=" + this.f9389a + ", contents=" + this.f9390b + ", collapsedItemCount=" + this.f9391c + ", continuations=" + this.f9392d + ")";
    }
}
