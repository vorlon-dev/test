package p000;

import android.graphics.Point;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class or3 {

    /* JADX INFO: renamed from: a */
    public final int f12867a;

    /* JADX INFO: renamed from: b */
    public final int f12868b;

    /* JADX INFO: renamed from: c */
    public final Point f12869c;

    public or3(int i, int i2, Point point) {
        int i3 = point.x;
        int i4 = point.y;
        this.f12867a = i;
        this.f12868b = i2;
        this.f12869c = new Point(i3, i4);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof or3) {
            or3 or3Var = (or3) obj;
            if (this.f12867a == or3Var.f12867a && this.f12868b == or3Var.f12868b && this.f12869c.equals(or3Var.f12869c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f12869c.hashCode() + (((this.f12867a * 31) + this.f12868b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("RoundedCornerCompat{position=");
        int i = this.f12867a;
        if (i == 0) {
            str = "TopLeft";
        } else if (i == 1) {
            str = "TopRight";
        } else if (i != 2) {
            str = i != 3 ? "Invalid" : "BottomLeft";
        } else {
            str = "BottomRight";
        }
        sb.append(str);
        sb.append(", radius=");
        sb.append(this.f12868b);
        sb.append(", center=");
        sb.append(this.f12869c);
        sb.append('}');
        return sb.toString();
    }
}
