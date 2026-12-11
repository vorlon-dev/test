package okhttp3;

import java.io.File;
import java.io.FileInputStream;
import p000.AbstractC3062yw;
import p000.C2363jf;
import p000.InterfaceC3105zs;
import p000.kl3;
import p000.ze4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RequestBody$Companion$asRequestBody$1 extends RequestBody {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaType f12131a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ File f12132b;

    public RequestBody$Companion$asRequestBody$1(MediaType mediaType, File file) {
        this.f12131a = mediaType;
        this.f12132b = file;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return this.f12132b.length();
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return this.f12131a;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(InterfaceC3105zs interfaceC3105zs) {
        File file = this.f12132b;
        file.getClass();
        C2363jf c2363jf = new C2363jf(new FileInputStream(file), ze4.f20463d);
        try {
            ((kl3) interfaceC3105zs).mo6861h(c2363jf);
            c2363jf.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(c2363jf, th);
                throw th2;
            }
        }
    }
}
