package p000;

import com.music.innertube.models.body.GetTranscriptBody$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class jc1 {
    public static final GetTranscriptBody$Companion Companion = new GetTranscriptBody$Companion();

    /* JADX INFO: renamed from: a */
    public final n80 f8329a;

    /* JADX INFO: renamed from: b */
    public final String f8330b;

    public /* synthetic */ jc1(int i, n80 n80Var, String str) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, ic1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f8329a = n80Var;
        this.f8330b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jc1)) {
            return false;
        }
        jc1 jc1Var = (jc1) obj;
        return nz1.m7903b(this.f8329a, jc1Var.f8329a) && nz1.m7903b(this.f8330b, jc1Var.f8330b);
    }

    public final int hashCode() {
        return this.f8330b.hashCode() + (this.f8329a.hashCode() * 31);
    }

    public final String toString() {
        return "GetTranscriptBody(context=" + this.f8329a + ", params=" + this.f8330b + ")";
    }
}
