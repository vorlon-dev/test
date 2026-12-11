package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: pg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2659pg implements InterfaceC2596o9 {

    /* JADX INFO: renamed from: c */
    public static final C2659pg f13413c;

    /* JADX INFO: renamed from: a */
    public final boolean f13414a;

    /* JADX INFO: renamed from: b */
    public final String f13415b;

    static {
        kx4 kx4Var = new kx4();
        kx4Var.f9527a = Boolean.FALSE;
        f13413c = new C2659pg(kx4Var);
    }

    public C2659pg(kx4 kx4Var) {
        this.f13414a = ((Boolean) kx4Var.f9527a).booleanValue();
        this.f13415b = (String) kx4Var.f9528b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2659pg)) {
            return false;
        }
        C2659pg c2659pg = (C2659pg) obj;
        return im4.m4992k(null, null) && this.f13414a == c2659pg.f13414a && im4.m4992k(this.f13415b, c2659pg.f13415b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f13414a), this.f13415b});
    }
}
