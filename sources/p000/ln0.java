package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ln0 {

    /* JADX INFO: renamed from: a */
    public final String f10090a;

    /* JADX INFO: renamed from: b */
    public final int f10091b;

    /* JADX INFO: renamed from: c */
    public final int f10092c;

    public ln0(String str, int i, int i2) {
        this.f10090a = str;
        this.f10091b = i;
        this.f10092c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ln0)) {
            return false;
        }
        ln0 ln0Var = (ln0) obj;
        return this.f10090a.equals(ln0Var.f10090a) && this.f10091b == ln0Var.f10091b && this.f10092c == ln0Var.f10092c;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f10091b);
        Integer numValueOf2 = Integer.valueOf(this.f10092c);
        Float fValueOf = Float.valueOf(1.0f);
        return Objects.hash(this.f10090a, numValueOf, numValueOf2, fValueOf, 0, 0, 0, fValueOf);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisplayShapeCompat{ spec=");
        sb.append(Integer.valueOf(this.f10090a.hashCode()));
        sb.append(" displayWidth=");
        sb.append(this.f10091b);
        sb.append(" displayHeight=");
        return n32.m7630f(this.f10092c, " physicalPixelDisplaySizeRatio=1.0 rotation=0 offsetX=0 offsetY=0 scale=1.0}", sb);
    }
}
