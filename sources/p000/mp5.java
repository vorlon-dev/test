package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mp5 extends go5 {

    /* JADX INFO: renamed from: a */
    public final int f10731a;

    /* JADX INFO: renamed from: b */
    public final po5 f10732b;

    public mp5(int i, po5 po5Var) {
        this.f10731a = i;
        this.f10732b = po5Var;
    }

    /* JADX INFO: renamed from: b */
    public static bm0 m7544b() {
        bm0 bm0Var = new bm0(24, false);
        bm0Var.f1636b = null;
        bm0Var.f1637c = po5.f13575w;
        return bm0Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f10732b != po5.f13575w;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mp5)) {
            return false;
        }
        mp5 mp5Var = (mp5) obj;
        return mp5Var.f10731a == this.f10731a && mp5Var.f10732b == this.f10732b;
    }

    public final int hashCode() {
        return Objects.hash(mp5.class, Integer.valueOf(this.f10731a), this.f10732b);
    }

    public final String toString() {
        return "AesGcmSiv Parameters (variant: " + String.valueOf(this.f10732b) + ", " + this.f10731a + "-byte key)";
    }
}
