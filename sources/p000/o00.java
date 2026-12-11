package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class o00 {

    /* JADX INFO: renamed from: a */
    public String f11499a;

    /* JADX INFO: renamed from: b */
    public C3045yf f11500b;

    /* JADX INFO: renamed from: c */
    public dj1 f11501c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof o00)) {
            return false;
        }
        o00 o00Var = (o00) obj;
        return this.f11499a.equals(o00Var.f11499a) && this.f11500b.equals(o00Var.f11500b) && tx3.m10184l(null, null) && tx3.m10184l(this.f11501c, o00Var.f11501c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11499a, this.f11500b, null, this.f11501c});
    }
}
