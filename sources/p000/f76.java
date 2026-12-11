package p000;

import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f76 extends um5 {

    /* JADX INFO: renamed from: a */
    public final int f4874a;

    public f76(int i) {
        this.f4874a = i;
    }

    /* JADX INFO: renamed from: b */
    public static f76 m3568b(int i) throws InvalidAlgorithmParameterException {
        if (i == 16 || i == 32) {
            return new f76(i);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i << 3)));
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return false;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f76) && ((f76) obj).f4874a == this.f4874a;
    }

    public final int hashCode() {
        return Objects.hash(f76.class, Integer.valueOf(this.f4874a));
    }

    public final String toString() {
        return vc4.m10662o(this.f4874a, "AesCmac PRF Parameters (", "-byte key)");
    }
}
