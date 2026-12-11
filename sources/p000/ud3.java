package p000;

import com.music.innertube.models.PlaylistPanelRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ud3 {
    public static final PlaylistPanelRenderer$Companion Companion = new PlaylistPanelRenderer$Companion();

    /* JADX INFO: renamed from: i */
    public static final w52[] f16913i;

    /* JADX INFO: renamed from: a */
    public final String f16914a;

    /* JADX INFO: renamed from: b */
    public final wr3 f16915b;

    /* JADX INFO: renamed from: c */
    public final wr3 f16916c;

    /* JADX INFO: renamed from: d */
    public final List f16917d;

    /* JADX INFO: renamed from: e */
    public final Boolean f16918e;

    /* JADX INFO: renamed from: f */
    public final Integer f16919f;

    /* JADX INFO: renamed from: g */
    public final String f16920g;

    /* JADX INFO: renamed from: h */
    public final List f16921h;

    static {
        dn2 dn2Var = new dn2(26);
        i62 i62Var = i62.f6985a;
        f16913i = new w52[]{null, null, null, tx3.m10190r(i62Var, dn2Var), null, null, null, tx3.m10190r(i62Var, new dn2(27))};
    }

    public /* synthetic */ ud3(int i, String str, wr3 wr3Var, wr3 wr3Var2, List list, Boolean bool, Integer num, String str2, List list2) {
        if (255 != (i & 255)) {
            u30.m10260U(i, 255, rd3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f16914a = str;
        this.f16915b = wr3Var;
        this.f16916c = wr3Var2;
        this.f16917d = list;
        this.f16918e = bool;
        this.f16919f = num;
        this.f16920g = str2;
        this.f16921h = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ud3)) {
            return false;
        }
        ud3 ud3Var = (ud3) obj;
        return nz1.m7903b(this.f16914a, ud3Var.f16914a) && nz1.m7903b(this.f16915b, ud3Var.f16915b) && nz1.m7903b(this.f16916c, ud3Var.f16916c) && nz1.m7903b(this.f16917d, ud3Var.f16917d) && nz1.m7903b(this.f16918e, ud3Var.f16918e) && nz1.m7903b(this.f16919f, ud3Var.f16919f) && nz1.m7903b(this.f16920g, ud3Var.f16920g) && nz1.m7903b(this.f16921h, ud3Var.f16921h);
    }

    public final int hashCode() {
        String str = this.f16914a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        wr3 wr3Var = this.f16915b;
        int iHashCode2 = (iHashCode + (wr3Var == null ? 0 : wr3Var.hashCode())) * 31;
        wr3 wr3Var2 = this.f16916c;
        int iM7627c = n32.m7627c(this.f16917d, (iHashCode2 + (wr3Var2 == null ? 0 : wr3Var2.hashCode())) * 31, 31);
        Boolean bool = this.f16918e;
        int iHashCode3 = (iM7627c + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.f16919f;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f16920g;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f16921h;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "PlaylistPanelRenderer(title=" + this.f16914a + ", titleText=" + this.f16915b + ", shortBylineText=" + this.f16916c + ", contents=" + this.f16917d + ", isInfinite=" + this.f16918e + ", numItemsToShow=" + this.f16919f + ", playlistId=" + this.f16920g + ", continuations=" + this.f16921h + ")";
    }
}
