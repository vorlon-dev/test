package p000;

import com.music.innertube.models.Context$Request$Companion;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class f80 {
    public static final Context$Request$Companion Companion = new Context$Request$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f4875c = {tx3.m10190r(i62.f6985a, new C2686q2(27)), null};

    /* JADX INFO: renamed from: a */
    public final String[] f4876a;

    /* JADX INFO: renamed from: b */
    public final boolean f4877b;

    public /* synthetic */ f80(int i, String[] strArr, boolean z) {
        if ((i & 1) == 0) {
            this.f4876a = new String[0];
        } else {
            this.f4876a = strArr;
        }
        if ((i & 2) == 0) {
            this.f4877b = true;
        } else {
            this.f4877b = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f80)) {
            return false;
        }
        f80 f80Var = (f80) obj;
        return nz1.m7903b(this.f4876a, f80Var.f4876a) && this.f4877b == f80Var.f4877b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4877b) + (Arrays.hashCode(this.f4876a) * 31);
    }

    public final String toString() {
        return "Request(internalExperimentFlags=" + Arrays.toString(this.f4876a) + ", useSsl=" + this.f4877b + ")";
    }

    public f80() {
        this.f4876a = new String[0];
        this.f4877b = true;
    }
}
