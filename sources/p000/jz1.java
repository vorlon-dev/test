package p000;

import io.flutter.plugins.firebase.auth.Constants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jz1 {

    /* JADX INFO: renamed from: a */
    public final String f8808a;

    public jz1(String str) {
        this.f8808a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jz1) {
            return im4.m4992k(this.f8808a, ((jz1) obj).f8808a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8808a});
    }

    public final String toString() {
        se3 se3Var = new se3(this);
        se3Var.m9815d(this.f8808a, Constants.TOKEN);
        return se3Var.toString();
    }
}
