package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class px5 {

    /* JADX INFO: renamed from: a */
    public final Context f13750a;

    /* JADX INFO: renamed from: b */
    public final x94 f13751b;

    public px5(Context context, x94 x94Var) {
        this.f13750a = context;
        this.f13751b = x94Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof px5)) {
            return false;
        }
        px5 px5Var = (px5) obj;
        if (!this.f13750a.equals(px5Var.f13750a)) {
            return false;
        }
        x94 x94Var = px5Var.f13751b;
        x94 x94Var2 = this.f13751b;
        if (x94Var2 == null) {
            return x94Var == null;
        }
        return x94Var2.equals(x94Var);
    }

    public final int hashCode() {
        int iHashCode = this.f13750a.hashCode() ^ 1000003;
        x94 x94Var = this.f13751b;
        return (x94Var == null ? 0 : x94Var.hashCode()) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.f13750a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f13751b);
        StringBuilder sb = new StringBuilder(length + 45 + strValueOf.length() + 1);
        ba0.m1356B(sb, "FlagsContext{context=", string, ", hermeticFileOverrides=", strValueOf);
        sb.append("}");
        return sb.toString();
    }
}
