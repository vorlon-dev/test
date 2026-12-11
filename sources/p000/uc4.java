package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uc4 implements InterfaceC2596o9 {

    /* JADX INFO: renamed from: b */
    public static final uc4 f16893b = new uc4(null);

    /* JADX INFO: renamed from: a */
    public final String f16894a;

    public /* synthetic */ uc4(String str) {
        this.f16894a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uc4) {
            return im4.m4992k(this.f16894a, ((uc4) obj).f16894a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f16894a});
    }
}
