package p000;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lr5 extends go5 {

    /* JADX INFO: renamed from: a */
    public final qo5 f10151a;

    /* JADX INFO: renamed from: b */
    public final int f10152b;

    public lr5(qo5 qo5Var, int i) {
        this.f10151a = qo5Var;
        this.f10152b = i;
    }

    /* JADX INFO: renamed from: b */
    public static lr5 m7295b(qo5 qo5Var, int i) throws GeneralSecurityException {
        if (i >= 8 && i <= 12) {
            return new lr5(qo5Var, i);
        }
        nl5.m7797e("Salt size must be between 8 and 12 bytes");
        return null;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f10151a != qo5.f14282A;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lr5)) {
            return false;
        }
        lr5 lr5Var = (lr5) obj;
        return lr5Var.f10151a == this.f10151a && lr5Var.f10152b == this.f10152b;
    }

    public final int hashCode() {
        return Objects.hash(lr5.class, this.f10151a, Integer.valueOf(this.f10152b));
    }

    public final String toString() {
        return "X-AES-GCM Parameters (variant: " + String.valueOf(this.f10151a) + "salt_size_bytes: " + this.f10152b + ")";
    }
}
