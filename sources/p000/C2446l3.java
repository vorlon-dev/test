package p000;

import com.music.innertube.models.body.AccountMenuBody$Companion;

/* JADX INFO: renamed from: l3 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2446l3 {
    public static final AccountMenuBody$Companion Companion = new AccountMenuBody$Companion();

    /* JADX INFO: renamed from: a */
    public final n80 f9625a;

    /* JADX INFO: renamed from: b */
    public final String f9626b;

    /* JADX INFO: renamed from: c */
    public final String f9627c;

    public /* synthetic */ C2446l3(int i, n80 n80Var, String str, String str2) {
        if (1 != (i & 1)) {
            u30.m10260U(i, 1, C2399k3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f9625a = n80Var;
        if ((i & 2) == 0) {
            this.f9626b = "DEVICE_THEME_SELECTED";
        } else {
            this.f9626b = str;
        }
        if ((i & 4) == 0) {
            this.f9627c = "USER_INTERFACE_THEME_DARK";
        } else {
            this.f9627c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2446l3)) {
            return false;
        }
        C2446l3 c2446l3 = (C2446l3) obj;
        return nz1.m7903b(this.f9625a, c2446l3.f9625a) && nz1.m7903b(this.f9626b, c2446l3.f9626b) && nz1.m7903b(this.f9627c, c2446l3.f9627c);
    }

    public final int hashCode() {
        return this.f9627c.hashCode() + ba0.m1367f(this.f9625a.hashCode() * 31, 31, this.f9626b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccountMenuBody(context=");
        sb.append(this.f9625a);
        sb.append(", deviceTheme=");
        sb.append(this.f9626b);
        sb.append(", userInterfaceTheme=");
        return vc4.m10665r(sb, this.f9627c, ")");
    }
}
