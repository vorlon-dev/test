package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m35 {

    /* JADX INFO: renamed from: a */
    public final C2910v9 f10333a;

    /* JADX INFO: renamed from: b */
    public final sw0 f10334b;

    public /* synthetic */ m35(C2910v9 c2910v9, sw0 sw0Var) {
        this.f10333a = c2910v9;
        this.f10334b = sw0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m35)) {
            return false;
        }
        m35 m35Var = (m35) obj;
        return im4.m4992k(this.f10333a, m35Var.f10333a) && im4.m4992k(this.f10334b, m35Var.f10334b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10333a, this.f10334b});
    }

    public final String toString() {
        se3 se3Var = new se3(this);
        se3Var.m9815d(this.f10333a, Constants.KEY);
        se3Var.m9815d(this.f10334b, "feature");
        return se3Var.toString();
    }
}
