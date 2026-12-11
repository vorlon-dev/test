package p000;

import androidx.webkit.ProxyConfig;
import io.ktor.http.ContentType;
import io.ktor.http.auth.HttpAuthHeader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qi2 {

    /* JADX INFO: renamed from: f */
    public static final kr1 f14168f;

    /* JADX INFO: renamed from: g */
    public static final C2768rx f14169g;

    /* JADX INFO: renamed from: h */
    public static final HashMap f14170h;

    /* JADX INFO: renamed from: i */
    public static final qi2 f14171i;

    /* JADX INFO: renamed from: j */
    public static final r55 f14172j;

    /* JADX INFO: renamed from: a */
    public final String f14173a;

    /* JADX INFO: renamed from: b */
    public final String f14174b;

    /* JADX INFO: renamed from: c */
    public final kr1 f14175c;

    /* JADX INFO: renamed from: d */
    public String f14176d;

    /* JADX INFO: renamed from: e */
    public int f14177e;

    static {
        String strM11792w = AbstractC3062yw.m11792w(StandardCharsets.UTF_8.name());
        jr1 jr1Var = new jr1();
        jr1Var.m6574b(HttpAuthHeader.Parameters.Charset, strM11792w);
        f14168f = jr1Var.m6573a();
        C2812sx c2812sx = C2812sx.f15733d;
        C2812sx c2812sx2 = C2812sx.f15734e;
        c2812sx2.getClass();
        C3064yx c3064yx = new C3064yx(c2812sx2);
        c2812sx.getClass();
        f14169g = new C2768rx(new C2768rx(new C2768rx(c2812sx, c3064yx), new C2936vx(' ', 1)), AbstractC0450ay.m1287b("()<>@,;:\\\"/[]?=").mo1289d());
        AbstractC0450ay.m1287b("\"\\\r").mo1289d().getClass();
        AbstractC0450ay.m1287b(" \t\r\n");
        f14170h = new HashMap();
        m9218a(ProxyConfig.MATCH_ALL_SCHEMES, ProxyConfig.MATCH_ALL_SCHEMES);
        m9218a("text", ProxyConfig.MATCH_ALL_SCHEMES);
        m9218a("image", ProxyConfig.MATCH_ALL_SCHEMES);
        m9218a("audio", ProxyConfig.MATCH_ALL_SCHEMES);
        m9218a("video", ProxyConfig.MATCH_ALL_SCHEMES);
        m9218a("application", ProxyConfig.MATCH_ALL_SCHEMES);
        m9218a(ContentType.Font.TYPE, ProxyConfig.MATCH_ALL_SCHEMES);
        m9219b("text", "cache-manifest");
        m9219b("text", "css");
        m9219b("text", "csv");
        m9219b("text", "html");
        m9219b("text", "calendar");
        m9219b("text", "markdown");
        m9219b("text", "plain");
        m9219b("text", "javascript");
        m9219b("text", "tab-separated-values");
        m9219b("text", "vcard");
        m9219b("text", "vnd.wap.wml");
        m9219b("text", "xml");
        m9219b("text", "vtt");
        m9218a("image", "bmp");
        m9218a("image", "x-canon-crw");
        m9218a("image", "gif");
        m9218a("image", "vnd.microsoft.icon");
        m9218a("image", "jpeg");
        m9218a("image", "png");
        m9218a("image", "vnd.adobe.photoshop");
        m9219b("image", "svg+xml");
        m9218a("image", "tiff");
        m9218a("image", "webp");
        m9218a("image", "heif");
        m9218a("image", "jp2");
        m9218a("audio", "mp4");
        m9218a("audio", "mpeg");
        m9218a("audio", "ogg");
        m9218a("audio", "webm");
        m9218a("audio", "l16");
        m9218a("audio", "l24");
        m9218a("audio", "basic");
        m9218a("audio", "aac");
        m9218a("audio", "vorbis");
        m9218a("audio", "x-ms-wma");
        m9218a("audio", "x-ms-wax");
        m9218a("audio", "vnd.rn-realaudio");
        m9218a("audio", "vnd.wave");
        m9218a("video", "mp4");
        m9218a("video", "mpeg");
        m9218a("video", "ogg");
        m9218a("video", "quicktime");
        m9218a("video", "webm");
        m9218a("video", "x-ms-wmv");
        m9218a("video", "x-flv");
        m9218a("video", "3gpp");
        m9218a("video", "3gpp2");
        m9219b("application", "xml");
        m9219b("application", "atom+xml");
        m9218a("application", "x-bzip2");
        m9219b("application", "dart");
        m9218a("application", "vnd.apple.pkpass");
        m9218a("application", "vnd.ms-fontobject");
        m9218a("application", "epub+zip");
        m9218a("application", "x-www-form-urlencoded");
        m9218a("application", "pkcs12");
        m9218a("application", "binary");
        m9218a("application", "geo+json");
        m9218a("application", "x-gzip");
        m9218a("application", "hal+json");
        m9219b("application", "javascript");
        m9218a("application", "jose");
        m9218a("application", "jose+json");
        f14171i = m9219b("application", "json");
        m9218a("application", "jwt");
        m9219b("application", "manifest+json");
        m9218a("application", "vnd.google-earth.kml+xml");
        m9218a("application", "vnd.google-earth.kmz");
        m9218a("application", "mbox");
        m9218a("application", "x-apple-aspen-config");
        m9218a("application", "vnd.ms-excel");
        m9218a("application", "vnd.ms-outlook");
        m9218a("application", "vnd.ms-powerpoint");
        m9218a("application", "msword");
        m9218a("application", "dash+xml");
        m9218a("application", "wasm");
        m9218a("application", "x-nacl");
        m9218a("application", "x-pnacl");
        m9218a("application", "octet-stream");
        m9218a("application", "ogg");
        m9218a("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
        m9218a("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
        m9218a("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        m9218a("application", "vnd.oasis.opendocument.graphics");
        m9218a("application", "vnd.oasis.opendocument.presentation");
        m9218a("application", "vnd.oasis.opendocument.spreadsheet");
        m9218a("application", "vnd.oasis.opendocument.text");
        m9219b("application", "opensearchdescription+xml");
        m9218a("application", "pdf");
        m9218a("application", "postscript");
        m9218a("application", "protobuf");
        m9219b("application", "rdf+xml");
        m9219b("application", "rtf");
        m9218a("application", "font-sfnt");
        m9218a("application", "x-shockwave-flash");
        m9218a("application", "vnd.sketchup.skp");
        m9219b("application", "soap+xml");
        m9218a("application", "x-tar");
        m9218a("application", "font-woff");
        m9218a("application", "font-woff2");
        m9219b("application", "xhtml+xml");
        m9219b("application", "xrd+xml");
        m9218a("application", "zip");
        m9218a(ContentType.Font.TYPE, "collection");
        m9218a(ContentType.Font.TYPE, "otf");
        m9218a(ContentType.Font.TYPE, "sfnt");
        m9218a(ContentType.Font.TYPE, "ttf");
        m9218a(ContentType.Font.TYPE, "woff");
        m9218a(ContentType.Font.TYPE, "woff2");
        f14172j = new r55(new d22("; "), 16);
    }

    public qi2(String str, String str2, kr1 kr1Var) {
        this.f14173a = str;
        this.f14174b = str2;
        this.f14175c = kr1Var;
    }

    /* JADX INFO: renamed from: a */
    public static void m9218a(String str, String str2) {
        qi2 qi2Var = new qi2(str, str2, kr0.f9413v);
        f14170h.put(qi2Var, qi2Var);
    }

    /* JADX INFO: renamed from: b */
    public static qi2 m9219b(String str, String str2) {
        qi2 qi2Var = new qi2(str, str2, f14168f);
        f14170h.put(qi2Var, qi2Var);
        StandardCharsets.UTF_8.getClass();
        return qi2Var;
    }

    /* JADX INFO: renamed from: c */
    public final ih2 m9220c() {
        return new ih2(this.f14175c.mo6904a(), new kl5(new C2486lt(20), 18));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qi2)) {
            return false;
        }
        qi2 qi2Var = (qi2) obj;
        return this.f14173a.equals(qi2Var.f14173a) && this.f14174b.equals(qi2Var.f14174b) && m9220c().equals(qi2Var.m9220c());
    }

    public final int hashCode() {
        int i = this.f14177e;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(new Object[]{this.f14173a, this.f14174b, m9220c()});
        this.f14177e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String str = this.f14176d;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f14173a);
        sb.append('/');
        sb.append(this.f14174b);
        kr1 kr1Var = this.f14175c;
        if (!kr1Var.isEmpty()) {
            sb.append("; ");
            Collection collectionEntries = new wn2(kr1Var, new kl5(new C2486lt(19), 18)).entries();
            r55 r55Var = f14172j;
            r55Var.getClass();
            try {
                r55Var.m9458h(sb, collectionEntries.iterator());
            } catch (IOException e) {
                C0522cg.m1948h(e);
                return null;
            }
        }
        String string = sb.toString();
        this.f14176d = string;
        return string;
    }
}
