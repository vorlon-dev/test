package p000;

import com.music.innertube.models.Continuation$NextContinuationData$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class x80 {
    public static final Continuation$NextContinuationData$Companion Companion = new Continuation$NextContinuationData$Companion();

    /* JADX INFO: renamed from: a */
    public final String f18787a;

    public /* synthetic */ x80(int i, String str) {
        if (1 == (i & 1)) {
            this.f18787a = str;
        } else {
            u30.m10260U(i, 1, w80.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x80) && nz1.m7903b(this.f18787a, ((x80) obj).f18787a);
    }

    public final int hashCode() {
        return this.f18787a.hashCode();
    }

    public final String toString() {
        return n32.m7633i("NextContinuationData(continuation=", this.f18787a, ")");
    }
}
