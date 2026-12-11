package p000;

import com.music.innertube.models.Icon$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class dq1 {
    public static final Icon$Companion Companion = new Icon$Companion();

    /* JADX INFO: renamed from: a */
    public final String f3861a;

    public /* synthetic */ dq1(int i, String str) {
        if (1 == (i & 1)) {
            this.f3861a = str;
        } else {
            u30.m10260U(i, 1, cq1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dq1) && nz1.m7903b(this.f3861a, ((dq1) obj).f3861a);
    }

    public final int hashCode() {
        return this.f3861a.hashCode();
    }

    public final String toString() {
        return n32.m7633i("Icon(iconType=", this.f3861a, ")");
    }
}
