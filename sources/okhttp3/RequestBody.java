package okhttp3;

import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import okhttp3.internal._UtilCommonKt;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.C1545hu;
import p000.C2542my;
import p000.InterfaceC3105zs;
import p000.da3;
import p000.h44;
import p000.kl3;
import p000.mz0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class RequestBody {
    public static final Companion Companion = new Companion();
    public static final RequestBody EMPTY;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static RequestBody$Companion$toRequestBody$3 m8237a(String str, MediaType mediaType) {
            str.getClass();
            Charset charset = C2542my.f10865b;
            if (mediaType != null) {
                Charset charsetM8227a = MediaType.m8227a(mediaType);
                if (charsetM8227a == null) {
                    String str2 = mediaType + "; charset=utf-8";
                    MediaType.Companion.getClass();
                    try {
                        mediaType = MediaType.Companion.m8228a(str2);
                    } catch (IllegalArgumentException unused) {
                        mediaType = null;
                    }
                } else {
                    charset = charsetM8227a;
                }
            }
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            return m8238b(mediaType, bytes, 0, bytes.length);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [okhttp3.RequestBody$Companion$toRequestBody$3] */
        /* JADX INFO: renamed from: b */
        public static RequestBody$Companion$toRequestBody$3 m8238b(final MediaType mediaType, final byte[] bArr, final int i, final int i2) {
            bArr.getClass();
            _UtilCommonKt.m8256a(bArr.length, i, i2);
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$3
                @Override // okhttp3.RequestBody
                public final long contentLength() {
                    return i2;
                }

                @Override // okhttp3.RequestBody
                public final MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public final void writeTo(InterfaceC3105zs interfaceC3105zs) {
                    kl3 kl3Var = (kl3) interfaceC3105zs;
                    byte[] bArr2 = bArr;
                    bArr2.getClass();
                    if (kl3Var.f9334c) {
                        C0522cg.m1953m("closed");
                    } else {
                        kl3Var.f9333b.write(bArr2, i, i2);
                        kl3Var.m6859b();
                    }
                }
            };
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ RequestBody$Companion$toRequestBody$3 m8239c(MediaType mediaType, byte[] bArr, int i, int i2) {
            if ((i2 & 1) != 0) {
                mediaType = null;
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return m8238b(mediaType, bArr, i, bArr.length);
        }
    }

    static {
        C1545hu c1545hu = C1545hu.f6799d;
        c1545hu.getClass();
        EMPTY = new RequestBody$Companion$toRequestBody$1(null, c1545hu);
    }

    public static final RequestBody create(final da3 da3Var, final mz0 mz0Var, final MediaType mediaType) {
        Companion.getClass();
        da3Var.getClass();
        mz0Var.getClass();
        return new RequestBody() { // from class: okhttp3.RequestBody$Companion$asRequestBody$2
            @Override // okhttp3.RequestBody
            public final long contentLength() {
                Long l = (Long) mz0Var.m7596Q(da3Var).f5615e;
                if (l != null) {
                    return l.longValue();
                }
                return -1L;
            }

            @Override // okhttp3.RequestBody
            public final MediaType contentType() {
                return mediaType;
            }

            @Override // okhttp3.RequestBody
            public final void writeTo(InterfaceC3105zs interfaceC3105zs) throws IOException {
                h44 h44VarMo3273V = mz0Var.mo3273V(da3Var);
                try {
                    ((kl3) interfaceC3105zs).mo6861h(h44VarMo3273V);
                    h44VarMo3273V.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC3062yw.m11776e(h44VarMo3273V, th);
                        throw th2;
                    }
                }
            }
        };
    }

    public long contentLength() {
        return -1L;
    }

    public abstract MediaType contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return this instanceof RequestBody$Companion$toRequestBody$2;
    }

    public abstract void writeTo(InterfaceC3105zs interfaceC3105zs);

    public static final RequestBody create(final FileDescriptor fileDescriptor, final MediaType mediaType) {
        Companion.getClass();
        fileDescriptor.getClass();
        return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$2
            @Override // okhttp3.RequestBody
            public final MediaType contentType() {
                return mediaType;
            }

            @Override // okhttp3.RequestBody
            public final void writeTo(InterfaceC3105zs interfaceC3105zs) throws IOException {
                FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
                try {
                    ((kl3) interfaceC3105zs).f9333b.mo6861h(ym4.m11674G(fileInputStream));
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC3062yw.m11776e(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        };
    }

    public static final RequestBody create(String str, MediaType mediaType) {
        Companion.getClass();
        return Companion.m8237a(str, mediaType);
    }

    public static final RequestBody create(MediaType mediaType, C1545hu c1545hu) {
        Companion.getClass();
        c1545hu.getClass();
        return new RequestBody$Companion$toRequestBody$1(mediaType, c1545hu);
    }

    public static final RequestBody create(MediaType mediaType, File file) {
        Companion.getClass();
        file.getClass();
        return new RequestBody$Companion$asRequestBody$1(mediaType, file);
    }

    public static final RequestBody create(MediaType mediaType, String str) {
        Companion.getClass();
        str.getClass();
        return Companion.m8237a(str, mediaType);
    }

    public static final RequestBody create(MediaType mediaType, byte[] bArr) {
        Companion.getClass();
        bArr.getClass();
        return Companion.m8238b(mediaType, bArr, 0, bArr.length);
    }

    public static final RequestBody create(MediaType mediaType, byte[] bArr, int i) {
        Companion.getClass();
        bArr.getClass();
        return Companion.m8238b(mediaType, bArr, i, bArr.length);
    }

    public static final RequestBody create(byte[] bArr) {
        Companion.getClass();
        bArr.getClass();
        return Companion.m8239c(null, bArr, 0, 7);
    }

    public static final RequestBody create(byte[] bArr, MediaType mediaType) {
        Companion.getClass();
        bArr.getClass();
        return Companion.m8239c(mediaType, bArr, 0, 6);
    }

    public static final RequestBody create(byte[] bArr, MediaType mediaType, int i) {
        Companion.getClass();
        bArr.getClass();
        return Companion.m8239c(mediaType, bArr, i, 4);
    }

    public static final RequestBody create(byte[] bArr, MediaType mediaType, int i, int i2) {
        Companion.getClass();
        return Companion.m8238b(mediaType, bArr, i, i2);
    }

    public static final RequestBody create(C1545hu c1545hu, MediaType mediaType) {
        Companion.getClass();
        c1545hu.getClass();
        return new RequestBody$Companion$toRequestBody$1(mediaType, c1545hu);
    }

    public static final RequestBody create(File file, MediaType mediaType) {
        Companion.getClass();
        file.getClass();
        return new RequestBody$Companion$asRequestBody$1(mediaType, file);
    }

    public static final RequestBody create(MediaType mediaType, byte[] bArr, int i, int i2) {
        Companion.getClass();
        bArr.getClass();
        return Companion.m8238b(mediaType, bArr, i, i2);
    }
}
