package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mb3 {

    /* JADX INFO: renamed from: a */
    public final C0447av f10465a;

    /* JADX INFO: renamed from: b */
    public final fl2 f10466b;

    /* JADX INFO: renamed from: c */
    public final sl2 f10467c;

    public mb3(sl2 sl2Var, fl2 fl2Var, C0447av c0447av) {
        jd1.m6448t(sl2Var, Constants.METHOD);
        this.f10467c = sl2Var;
        jd1.m6448t(fl2Var, "headers");
        this.f10466b = fl2Var;
        jd1.m6448t(c0447av, "callOptions");
        this.f10465a = c0447av;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mb3.class == obj.getClass()) {
            mb3 mb3Var = (mb3) obj;
            if (tx3.m10184l(this.f10465a, mb3Var.f10465a) && tx3.m10184l(this.f10466b, mb3Var.f10466b) && tx3.m10184l(this.f10467c, mb3Var.f10467c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10465a, this.f10466b, this.f10467c});
    }

    public final String toString() {
        return "[method=" + this.f10467c + " headers=" + this.f10466b + " callOptions=" + this.f10465a + "]";
    }
}
