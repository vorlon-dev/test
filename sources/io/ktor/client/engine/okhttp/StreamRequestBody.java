package io.ktor.client.engine.okhttp;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.jvm.javaio.BlockingKt;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import p000.C2363jf;
import p000.InterfaceC3105zs;
import p000.dc0;
import p000.l91;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class StreamRequestBody extends RequestBody {
    private final l91 block;
    private final Long contentLength;

    public StreamRequestBody(Long l, l91 l91Var) {
        l91Var.getClass();
        this.contentLength = l;
        this.block = l91Var;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        Long l = this.contentLength;
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return null;
    }

    @Override // okhttp3.RequestBody
    public boolean isOneShot() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC3105zs interfaceC3105zs) throws IOException {
        ?? r6;
        interfaceC3105zs.getClass();
        try {
            Long th = null;
            C2363jf c2363jfM11674G = ym4.m11674G(BlockingKt.toInputStream$default((ByteReadChannel) this.block.invoke(), null, 1, null));
            try {
                Long lValueOf = Long.valueOf(interfaceC3105zs.mo6861h(c2363jfM11674G));
                try {
                    c2363jfM11674G.close();
                } catch (Throwable th2) {
                    th = th2;
                }
                Long l = th;
                th = lValueOf;
                r6 = l;
            } catch (Throwable th3) {
                try {
                    c2363jfM11674G.close();
                    r6 = th3;
                } catch (Throwable th4) {
                    dc0.m2966G(th3, th4);
                    r6 = th3;
                }
            }
            if (r6 != 0) {
                throw r6;
            }
            th.getClass();
        } catch (IOException e) {
            throw e;
        } catch (Throwable th5) {
            throw new StreamAdapterIOException(th5);
        }
    }
}
