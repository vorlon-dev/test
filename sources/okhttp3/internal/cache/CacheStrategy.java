package okhttp3.internal.cache;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.util.Date;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CacheStrategy {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final Request f12203a;

    /* JADX INFO: renamed from: b */
    public final Response f12204b;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX WARN: Code duplicated, block: B:24:0x0034  */
        /* JADX INFO: renamed from: a */
        public static boolean m8286a(Request request, Response response) {
            response.getClass();
            request.getClass();
            int i = response.f12152d;
            if (i != 200 && i != 410 && i != 414 && i != 501 && i != 203 && i != 204) {
                if (i == 307) {
                    if (Response.m8240i(RtspHeaders.EXPIRES, response) == null && response.m8241b().f11944c == -1 && !response.m8241b().f11947f && !response.m8241b().f11946e) {
                        return false;
                    }
                } else if (i != 308 && i != 404 && i != 405) {
                    switch (i) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            if (Response.m8240i(RtspHeaders.EXPIRES, response) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            if (response.m8241b().f11943b) {
                return false;
            }
            CacheControl cacheControlM8179a = request.f12125f;
            if (cacheControlM8179a == null) {
                CacheControl.Companion companion = CacheControl.Companion;
                Headers headers = request.f12122c;
                companion.getClass();
                cacheControlM8179a = CacheControl.Companion.m8179a(headers);
                request.f12125f = cacheControlM8179a;
            }
            return !cacheControlM8179a.f11943b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Factory {

        /* JADX INFO: renamed from: a */
        public Date f12205a;

        /* JADX INFO: renamed from: b */
        public String f12206b;

        /* JADX INFO: renamed from: c */
        public Date f12207c;

        /* JADX INFO: renamed from: d */
        public String f12208d;

        /* JADX INFO: renamed from: e */
        public Date f12209e;

        /* JADX INFO: renamed from: f */
        public long f12210f;

        /* JADX INFO: renamed from: g */
        public long f12211g;

        /* JADX INFO: renamed from: h */
        public String f12212h;

        /* JADX INFO: renamed from: i */
        public int f12213i;
    }

    public CacheStrategy(Request request, Response response) {
        this.f12203a = request;
        this.f12204b = response;
    }
}
