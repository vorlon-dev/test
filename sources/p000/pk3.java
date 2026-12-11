package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pk3 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f13512c = 0;

    /* JADX INFO: renamed from: a */
    public final rk3 f13513a;

    /* JADX INFO: renamed from: b */
    public final rk3 f13514b;

    public pk3(rk3 rk3Var, rk3 rk3Var2) {
        this.f13513a = rk3Var;
        this.f13514b = rk3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pk3.class != obj.getClass()) {
            return false;
        }
        pk3 pk3Var = (pk3) obj;
        if (this.f13513a.equals(pk3Var.f13513a)) {
            return this.f13514b.equals(pk3Var.f13514b);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f13513a, this.f13514b);
    }

    public final String toString() {
        StringBuilder sbM6343b = j74.m6343b();
        sbM6343b.append(this.f13513a);
        sbM6343b.append('=');
        sbM6343b.append(this.f13514b);
        return j74.m6352k(sbM6343b);
    }
}
