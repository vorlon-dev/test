package p000;

import com.music.innertube.models.response.C1063x8ab1245d;

/* JADX INFO: renamed from: t3 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2820t3 {
    public static final C1063x8ab1245d Companion = new C1063x8ab1245d();

    /* JADX INFO: renamed from: a */
    public final wr3 f15818a;

    /* JADX INFO: renamed from: b */
    public final wr3 f15819b;

    /* JADX INFO: renamed from: c */
    public final wr3 f15820c;

    /* JADX INFO: renamed from: d */
    public final je4 f15821d;

    public /* synthetic */ C2820t3(int i, wr3 wr3Var, wr3 wr3Var2, wr3 wr3Var3, je4 je4Var) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, C2776s3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f15818a = wr3Var;
        this.f15819b = wr3Var2;
        this.f15820c = wr3Var3;
        this.f15821d = je4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2820t3)) {
            return false;
        }
        C2820t3 c2820t3 = (C2820t3) obj;
        return nz1.m7903b(this.f15818a, c2820t3.f15818a) && nz1.m7903b(this.f15819b, c2820t3.f15819b) && nz1.m7903b(this.f15820c, c2820t3.f15820c) && nz1.m7903b(this.f15821d, c2820t3.f15821d);
    }

    public final int hashCode() {
        int iHashCode = this.f15818a.hashCode() * 31;
        wr3 wr3Var = this.f15819b;
        int iHashCode2 = (iHashCode + (wr3Var == null ? 0 : wr3Var.hashCode())) * 31;
        wr3 wr3Var2 = this.f15820c;
        return this.f15821d.f8379a.hashCode() + ((iHashCode2 + (wr3Var2 != null ? wr3Var2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ActiveAccountHeaderRenderer(accountName=" + this.f15818a + ", email=" + this.f15819b + ", channelHandle=" + this.f15820c + ", accountPhoto=" + this.f15821d + ")";
    }
}
