package p000;

import com.music.innertube.models.MusicEditablePlaylistDetailHeaderRenderer$EditHeader$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class vo2 {
    public static final MusicEditablePlaylistDetailHeaderRenderer$EditHeader$Companion Companion = new MusicEditablePlaylistDetailHeaderRenderer$EditHeader$Companion();

    /* JADX INFO: renamed from: a */
    public final ip2 f17789a;

    public /* synthetic */ vo2(int i, ip2 ip2Var) {
        if (1 == (i & 1)) {
            this.f17789a = ip2Var;
        } else {
            u30.m10260U(i, 1, uo2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vo2) && nz1.m7903b(this.f17789a, ((vo2) obj).f17789a);
    }

    public final int hashCode() {
        ip2 ip2Var = this.f17789a;
        if (ip2Var == null) {
            return 0;
        }
        return ip2Var.hashCode();
    }

    public final String toString() {
        return "EditHeader(musicPlaylistEditHeaderRenderer=" + this.f17789a + ")";
    }
}
