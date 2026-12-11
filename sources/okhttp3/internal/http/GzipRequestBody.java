package okhttp3.internal.http;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import p000.AbstractC3062yw;
import p000.InterfaceC3105zs;
import p000.kl3;
import p000.mf1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class GzipRequestBody extends RequestBody {
    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return -1L;
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        throw null;
    }

    @Override // okhttp3.RequestBody
    public final boolean isOneShot() {
        throw null;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(InterfaceC3105zs interfaceC3105zs) {
        kl3 kl3Var = new kl3(new mf1((kl3) interfaceC3105zs));
        try {
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(kl3Var, th);
                throw th2;
            }
        }
    }
}
