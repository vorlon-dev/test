package okhttp3.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import io.ktor.sse.ServerSentEventKt;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.internal.http2.Header;
import p000.C0522cg;
import p000.C2542my;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.a73;
import p000.ba0;
import p000.h44;
import p000.mr0;
import p000.nz1;
import p000.o74;
import p000.xh2;
import p008j$.util.DesugarTimeZone;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class _UtilJvmKt {

    /* JADX INFO: renamed from: a */
    public static final TimeZone f12194a;

    /* JADX INFO: renamed from: b */
    public static final String f12195b;

    static {
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        timeZone.getClass();
        f12194a = timeZone;
        f12195b = o74.m7996q1(o74.m7995p1(OkHttpClient.class.getName(), "okhttp3."), "Client");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m8273a(HttpUrl httpUrl, HttpUrl httpUrl2) {
        httpUrl.getClass();
        httpUrl2.getClass();
        return nz1.m7903b(httpUrl.f12027d, httpUrl2.f12027d) && httpUrl.f12028e == httpUrl2.f12028e && nz1.m7903b(httpUrl.f12024a, httpUrl2.f12024a);
    }

    /* JADX INFO: renamed from: b */
    public static final int m8274b(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (j < 0) {
            xh2.m11305k("timeout".concat(" < 0"));
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            C0522cg.m1951k("timeout".concat(" too large"));
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        C0522cg.m1951k("timeout".concat(" too small"));
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static final void m8275c(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!nz1.m7903b(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m8276d(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    /* JADX INFO: renamed from: e */
    public static final long m8277e(Response response) {
        String strM8203a = response.f12154f.m8203a(RtspHeaders.CONTENT_LENGTH);
        if (strM8203a == null) {
            return -1L;
        }
        byte[] bArr = _UtilCommonKt.f12192a;
        try {
            return Long.parseLong(strM8203a);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final Charset m8278f(InterfaceC0444at interfaceC0444at, Charset charset) {
        interfaceC0444at.getClass();
        charset.getClass();
        int iMo1221P = interfaceC0444at.mo1221P(_UtilCommonKt.f12193b);
        if (iMo1221P == -1) {
            return charset;
        }
        if (iMo1221P == 0) {
            return C2542my.f10865b;
        }
        if (iMo1221P == 1) {
            return C2542my.f10866c;
        }
        if (iMo1221P == 2) {
            C2542my c2542my = C2542my.f10864a;
            Charset charset2 = C2542my.f10869f;
            if (charset2 != null) {
                return charset2;
            }
            Charset charsetForName = Charset.forName("UTF-32LE");
            charsetForName.getClass();
            C2542my.f10869f = charsetForName;
            return charsetForName;
        }
        if (iMo1221P == 3) {
            return C2542my.f10867d;
        }
        if (iMo1221P != 4) {
            a73.m199j();
            return null;
        }
        C2542my c2542my2 = C2542my.f10864a;
        Charset charset3 = C2542my.f10870g;
        if (charset3 != null) {
            return charset3;
        }
        Charset charsetForName2 = Charset.forName("UTF-32BE");
        charsetForName2.getClass();
        C2542my.f10870g = charsetForName2;
        return charsetForName2;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m8279g(h44 h44Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jMo6316c = h44Var.mo4418c().mo6318e() ? h44Var.mo4418c().mo6316c() - jNanoTime : Long.MAX_VALUE;
        h44Var.mo4418c().mo6317d(Math.min(jMo6316c, timeUnit.toNanos(i)) + jNanoTime);
        try {
            C2714qs c2714qs = new C2714qs();
            while (h44Var.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, c2714qs) != -1) {
                c2714qs.m9343i();
            }
            if (jMo6316c == Long.MAX_VALUE) {
                h44Var.mo4418c().mo6314a();
                return true;
            }
            h44Var.mo4418c().mo6317d(jNanoTime + jMo6316c);
            return true;
        } catch (InterruptedIOException unused) {
            if (jMo6316c == Long.MAX_VALUE) {
                h44Var.mo4418c().mo6314a();
                return false;
            }
            h44Var.mo4418c().mo6317d(jNanoTime + jMo6316c);
            return false;
        } catch (Throwable th) {
            if (jMo6316c == Long.MAX_VALUE) {
                h44Var.mo4418c().mo6314a();
            } else {
                h44Var.mo4418c().mo6317d(jNanoTime + jMo6316c);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final Headers m8280h(List list) {
        Headers.Builder builder = new Headers.Builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Header header = (Header) it.next();
            _HeadersCommonKt.m8251a(builder, header.f12493a.m4565s(), header.f12494b.m4565s());
        }
        return builder.m8210b();
    }

    /* JADX INFO: renamed from: i */
    public static final String m8281i(HttpUrl httpUrl, boolean z) {
        httpUrl.getClass();
        int i = httpUrl.f12028e;
        String strM1371j = httpUrl.f12027d;
        if (o74.m7975V0(strM1371j, ServerSentEventKt.COLON, false)) {
            strM1371j = ba0.m1371j(']', "[", strM1371j);
        }
        if (!z) {
            HttpUrl.Companion companion = HttpUrl.Companion;
            String str = httpUrl.f12024a;
            companion.getClass();
            if (i == HttpUrl.Companion.m8225b(str)) {
                return strM1371j;
            }
        }
        return strM1371j + ':' + i;
    }

    /* JADX INFO: renamed from: j */
    public static final List m8282j(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return mr0.f10746a;
        }
        if (list.size() == 1) {
            List listSingletonList = Collections.singletonList(list.get(0));
            listSingletonList.getClass();
            return listSingletonList;
        }
        Object[] array = list.toArray();
        array.getClass();
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(listAsList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: k */
    public static final List m8283k(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return mr0.f10746a;
        }
        if (objArr.length == 1) {
            List listSingletonList = Collections.singletonList(objArr[0]);
            listSingletonList.getClass();
            return listSingletonList;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        objArr2.getClass();
        List listAsList = Arrays.asList(objArr2);
        listAsList.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(listAsList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }
}
