package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.Charset;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import p000.C1545hu;
import p000.C2542my;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.dc0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ResponseBody implements Closeable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public static final ResponseBody$Companion$asResponseBody$1 f12174a;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class BomAwareReader extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i, int i2) throws IOException {
            cArr.getClass();
            throw new IOException("Stream closed");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [okhttp3.ResponseBody$Companion$asResponseBody$1] */
    static {
        C1545hu c1545hu = C1545hu.f6799d;
        c1545hu.getClass();
        final C2714qs c2714qs = new C2714qs();
        c2714qs.m9336b0(c1545hu);
        final long length = c1545hu.f6800a.length;
        f12174a = new ResponseBody() { // from class: okhttp3.ResponseBody$Companion$asResponseBody$1
            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: b */
            public final long mo8168b() {
                return length;
            }

            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: i */
            public final MediaType mo8169i() {
                return null;
            }

            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: o */
            public final InterfaceC0444at mo8170o() {
                return c2714qs;
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo8168b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        _UtilCommonKt.m8257b(mo8170o());
    }

    /* JADX INFO: renamed from: i */
    public abstract MediaType mo8169i();

    /* JADX INFO: renamed from: o */
    public abstract InterfaceC0444at mo8170o();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX INFO: renamed from: p */
    public final String m8245p() {
        Charset charsetM8227a;
        InterfaceC0444at interfaceC0444atMo8170o = mo8170o();
        String th = null;
        try {
            MediaType mediaTypeMo8169i = mo8169i();
            if (mediaTypeMo8169i == null || (charsetM8227a = MediaType.m8227a(mediaTypeMo8169i)) == null) {
                charsetM8227a = C2542my.f10865b;
            }
            String strMo1220I = interfaceC0444atMo8170o.mo1220I(_UtilJvmKt.m8278f(interfaceC0444atMo8170o, charsetM8227a));
            try {
                interfaceC0444atMo8170o.close();
            } catch (Throwable th2) {
                th = th2;
            }
            String str = th;
            th = strMo1220I;
            th = str;
        } catch (Throwable th3) {
            th = th3;
            if (interfaceC0444atMo8170o != null) {
                try {
                    interfaceC0444atMo8170o.close();
                } catch (Throwable th4) {
                    dc0.m2966G(th, th4);
                }
            }
        }
        if (th == 0) {
            return th;
        }
        throw th;
    }
}
