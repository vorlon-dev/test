package p000;

import com.music.innertube.models.comment.C1051xce4dda0f;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class i20 {
    public static final C1051xce4dda0f Companion = new C1051xce4dda0f();

    /* JADX INFO: renamed from: a */
    public final String f6921a;

    public /* synthetic */ i20(int i, String str) {
        if ((i & 1) == 0) {
            this.f6921a = null;
        } else {
            this.f6921a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i20) && nz1.m7903b(this.f6921a, ((i20) obj).f6921a);
    }

    public final int hashCode() {
        String str = this.f6921a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("Content(content=", this.f6921a, ")");
    }
}
