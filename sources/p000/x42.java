package p000;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x42 {

    /* JADX INFO: renamed from: a */
    public static final x42 f18708a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ x42[] f18709b;

    static {
        x42 x42Var = new x42("INVARIANT", 0);
        f18708a = x42Var;
        f18709b = new x42[]{x42Var, new x42(HlsMediaPlaylist.Interstitial.SNAP_TYPE_IN, 1), new x42(HlsMediaPlaylist.Interstitial.SNAP_TYPE_OUT, 2)};
    }

    public static x42 valueOf(String str) {
        return (x42) Enum.valueOf(x42.class, str);
    }

    public static x42[] values() {
        return (x42[]) f18709b.clone();
    }
}
