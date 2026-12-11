package p000;

import com.music.innertube.models.Button$Companion;

/* JADX INFO: renamed from: pt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2672pt {
    public static final Button$Companion Companion = new Button$Companion();

    /* JADX INFO: renamed from: a */
    public final C2627ot f13659a;

    public /* synthetic */ C2672pt(int i, C2627ot c2627ot) {
        if (1 == (i & 1)) {
            this.f13659a = c2627ot;
        } else {
            u30.m10260U(i, 1, C2537mt.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2672pt) && nz1.m7903b(this.f13659a, ((C2672pt) obj).f13659a);
    }

    public final int hashCode() {
        return this.f13659a.hashCode();
    }

    public final String toString() {
        return "Button(buttonRenderer=" + this.f13659a + ")";
    }
}
