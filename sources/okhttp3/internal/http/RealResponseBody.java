package okhttp3.internal.http;

import okhttp3.MediaType;
import okhttp3.ResponseBody;
import p000.InterfaceC0444at;
import p000.ll3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RealResponseBody extends ResponseBody {

    /* JADX INFO: renamed from: b */
    public final String f12446b;

    /* JADX INFO: renamed from: c */
    public final long f12447c;

    /* JADX INFO: renamed from: d */
    public final ll3 f12448d;

    public RealResponseBody(String str, long j, ll3 ll3Var) {
        this.f12446b = str;
        this.f12447c = j;
        this.f12448d = ll3Var;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: b */
    public final long mo8168b() {
        return this.f12447c;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: i */
    public final MediaType mo8169i() {
        String str = this.f12446b;
        if (str != null) {
            MediaType.Companion.getClass();
            try {
                return MediaType.Companion.m8228a(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: o */
    public final InterfaceC0444at mo8170o() {
        return this.f12448d;
    }
}
