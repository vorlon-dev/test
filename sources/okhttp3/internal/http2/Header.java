package okhttp3.internal.http2;

import io.ktor.sse.ServerSentEventKt;
import p000.C1331du;
import p000.C1545hu;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Header {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: d */
    public static final C1545hu f12487d;

    /* JADX INFO: renamed from: e */
    public static final C1545hu f12488e;

    /* JADX INFO: renamed from: f */
    public static final C1545hu f12489f;

    /* JADX INFO: renamed from: g */
    public static final C1545hu f12490g;

    /* JADX INFO: renamed from: h */
    public static final C1545hu f12491h;

    /* JADX INFO: renamed from: i */
    public static final C1545hu f12492i;

    /* JADX INFO: renamed from: a */
    public final C1545hu f12493a;

    /* JADX INFO: renamed from: b */
    public final C1545hu f12494b;

    /* JADX INFO: renamed from: c */
    public final int f12495c;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    static {
        C1545hu.Companion.getClass();
        f12487d = C1331du.m3192c(ServerSentEventKt.COLON);
        f12488e = C1331du.m3192c(":status");
        f12489f = C1331du.m3192c(":method");
        f12490g = C1331du.m3192c(":path");
        f12491h = C1331du.m3192c(":scheme");
        f12492i = C1331du.m3192c(":authority");
    }

    public Header(C1545hu c1545hu, C1545hu c1545hu2) {
        c1545hu.getClass();
        c1545hu2.getClass();
        this.f12493a = c1545hu;
        this.f12494b = c1545hu2;
        this.f12495c = c1545hu2.mo3213d() + c1545hu.mo3213d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return nz1.m7903b(this.f12493a, header.f12493a) && nz1.m7903b(this.f12494b, header.f12494b);
    }

    public final int hashCode() {
        return this.f12494b.hashCode() + (this.f12493a.hashCode() * 31);
    }

    public final String toString() {
        return this.f12493a.m4565s() + ": " + this.f12494b.m4565s();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(String str, String str2) {
        this(C1331du.m3192c(str), C1331du.m3192c(str2));
        C1545hu.Companion.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(C1545hu c1545hu, String str) {
        this(c1545hu, C1331du.m3192c(str));
        c1545hu.getClass();
        str.getClass();
        C1545hu.Companion.getClass();
    }
}
