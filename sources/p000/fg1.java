package p000;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.webkit.ProxyConfig;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fg1 {

    /* JADX INFO: renamed from: a */
    public static final dg1 f4993a;

    /* JADX INFO: renamed from: b */
    public static final dg1 f4994b;

    /* JADX INFO: renamed from: c */
    public static final dg1 f4995c;

    /* JADX INFO: renamed from: d */
    public static final dg1 f4996d;

    /* JADX INFO: renamed from: e */
    public static final dg1 f4997e;

    /* JADX INFO: renamed from: f */
    public static final dg1 f4998f;

    static {
        C1545hu c1545hu = dg1.f3656g;
        f4993a = new dg1(c1545hu, ProxyConfig.MATCH_HTTPS);
        f4994b = new dg1(c1545hu, ProxyConfig.MATCH_HTTP);
        C1545hu c1545hu2 = dg1.f3654e;
        f4995c = new dg1(c1545hu2, HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST);
        f4996d = new dg1(c1545hu2, "GET");
        f4997e = new dg1(kf1.f9166i.f2351a, "application/grpc");
        f4998f = new dg1("te", "trailers");
    }
}
