package p000;

import com.music.innertube.models.Thumbnail$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class be4 {
    public static final Thumbnail$Companion Companion = new Thumbnail$Companion();

    /* JADX INFO: renamed from: a */
    public final String f1488a;

    /* JADX INFO: renamed from: b */
    public final Integer f1489b;

    /* JADX INFO: renamed from: c */
    public final Integer f1490c;

    public /* synthetic */ be4(int i, String str, Integer num, Integer num2) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, ae4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f1488a = str;
        this.f1489b = num;
        this.f1490c = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be4)) {
            return false;
        }
        be4 be4Var = (be4) obj;
        return nz1.m7903b(this.f1488a, be4Var.f1488a) && nz1.m7903b(this.f1489b, be4Var.f1489b) && nz1.m7903b(this.f1490c, be4Var.f1490c);
    }

    public final int hashCode() {
        int iHashCode = this.f1488a.hashCode() * 31;
        Integer num = this.f1489b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f1490c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Thumbnail(url=" + this.f1488a + ", width=" + this.f1489b + ", height=" + this.f1490c + ")";
    }
}
