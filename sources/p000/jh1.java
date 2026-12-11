package p000;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.webkit.ProxyConfig;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class jh1 {

    /* JADX INFO: renamed from: a */
    public static final C1545hu f8453a;

    /* JADX INFO: renamed from: b */
    public static final dg1[] f8454b;

    /* JADX INFO: renamed from: c */
    public static final Map f8455c;

    static {
        C1545hu.Companion.getClass();
        f8453a = C1331du.m3192c(ServerSentEventKt.COLON);
        dg1 dg1Var = new dg1(dg1.f3657h, "");
        C1545hu c1545hu = dg1.f3654e;
        dg1 dg1Var2 = new dg1(c1545hu, "GET");
        dg1 dg1Var3 = new dg1(c1545hu, HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST);
        C1545hu c1545hu2 = dg1.f3655f;
        dg1 dg1Var4 = new dg1(c1545hu2, "/");
        dg1 dg1Var5 = new dg1(c1545hu2, "/index.html");
        C1545hu c1545hu3 = dg1.f3656g;
        dg1 dg1Var6 = new dg1(c1545hu3, ProxyConfig.MATCH_HTTP);
        dg1 dg1Var7 = new dg1(c1545hu3, ProxyConfig.MATCH_HTTPS);
        C1545hu c1545hu4 = dg1.f3653d;
        dg1[] dg1VarArr = {dg1Var, dg1Var2, dg1Var3, dg1Var4, dg1Var5, dg1Var6, dg1Var7, new dg1(c1545hu4, "200"), new dg1(c1545hu4, "204"), new dg1(c1545hu4, "206"), new dg1(c1545hu4, "304"), new dg1(c1545hu4, "400"), new dg1(c1545hu4, "404"), new dg1(c1545hu4, "500"), new dg1("accept-charset", ""), new dg1("accept-encoding", "gzip, deflate"), new dg1("accept-language", ""), new dg1("accept-ranges", ""), new dg1("accept", ""), new dg1("access-control-allow-origin", ""), new dg1("age", ""), new dg1("allow", ""), new dg1("authorization", ""), new dg1("cache-control", ""), new dg1("content-disposition", ""), new dg1("content-encoding", ""), new dg1("content-language", ""), new dg1("content-length", ""), new dg1("content-location", ""), new dg1("content-range", ""), new dg1("content-type", ""), new dg1("cookie", ""), new dg1("date", ""), new dg1("etag", ""), new dg1("expect", ""), new dg1("expires", ""), new dg1("from", ""), new dg1(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, ""), new dg1("if-match", ""), new dg1("if-modified-since", ""), new dg1("if-none-match", ""), new dg1("if-range", ""), new dg1("if-unmodified-since", ""), new dg1("last-modified", ""), new dg1("link", ""), new dg1("location", ""), new dg1("max-forwards", ""), new dg1("proxy-authenticate", ""), new dg1("proxy-authorization", ""), new dg1(SessionDescription.ATTR_RANGE, ""), new dg1("referer", ""), new dg1("refresh", ""), new dg1("retry-after", ""), new dg1("server", ""), new dg1("set-cookie", ""), new dg1("strict-transport-security", ""), new dg1("transfer-encoding", ""), new dg1("user-agent", ""), new dg1("vary", ""), new dg1("via", ""), new dg1("www-authenticate", "")};
        f8454b = dg1VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(dg1VarArr[i].f3658a)) {
                linkedHashMap.put(dg1VarArr[i].f3658a, Integer.valueOf(i));
            }
        }
        f8455c = Collections.unmodifiableMap(linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    public static void m6503a(C1545hu c1545hu) throws IOException {
        int iMo3213d = c1545hu.mo3213d();
        for (int i = 0; i < iMo3213d; i++) {
            byte bMo3217i = c1545hu.mo3217i(i);
            if (bMo3217i >= 65 && bMo3217i <= 90) {
                gu0.m4318i("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c1545hu.m4565s()));
                return;
            }
        }
    }
}
