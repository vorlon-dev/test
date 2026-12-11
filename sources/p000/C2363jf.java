package p000;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;
import kotlin.Unit;

/* JADX INFO: renamed from: jf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2363jf implements h44 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8381a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f8382b;

    /* JADX INFO: renamed from: c */
    public final Object f8383c;

    public C2363jf(InputStream inputStream, ze4 ze4Var) {
        inputStream.getClass();
        this.f8382b = inputStream;
        this.f8383c = ze4Var;
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: c */
    public final ze4 mo4418c() {
        switch (this.f8381a) {
            case 0:
                return (e44) this.f8382b;
            default:
                return (ze4) this.f8383c;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.f8381a;
        Object obj = this.f8382b;
        switch (i) {
            case 0:
                e44 e44Var = (e44) obj;
                C2363jf c2363jf = (C2363jf) this.f8383c;
                e44Var.m6751j();
                try {
                    try {
                        c2363jf.close();
                        Unit unit = Unit.INSTANCE;
                        if (e44Var.m6752k()) {
                            throw e44Var.m3299m(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!e44Var.m6752k()) {
                            throw e;
                        }
                        throw e44Var.m3299m(e);
                    }
                } catch (Throwable th) {
                    e44Var.m6752k();
                    throw th;
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    public final String toString() {
        switch (this.f8381a) {
            case 0:
                return "AsyncTimeout.source(" + ((C2363jf) this.f8383c) + ')';
            default:
                return "source(" + ((InputStream) this.f8382b) + ')';
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    @Override // p000.h44
    /* JADX INFO: renamed from: u */
    public final long mo4419u(long j, C2714qs c2714qs) {
        boolean z;
        int i = this.f8381a;
        Object obj = this.f8382b;
        Object obj2 = this.f8383c;
        c2714qs.getClass();
        switch (i) {
            case 0:
                e44 e44Var = (e44) obj;
                C2363jf c2363jf = (C2363jf) obj2;
                e44Var.m6751j();
                try {
                    try {
                        long jMo4419u = c2363jf.mo4419u(j, c2714qs);
                        if (e44Var.m6752k()) {
                            throw e44Var.m3299m(null);
                        }
                        return jMo4419u;
                    } catch (IOException e) {
                        if (e44Var.m6752k()) {
                            throw e44Var.m3299m(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    e44Var.m6752k();
                    throw th;
                }
            default:
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
                    return 0L;
                }
                try {
                    ((ze4) obj2).mo6319f();
                    yv3 yv3VarM9335a0 = c2714qs.m9335a0(1);
                    int i2 = ((InputStream) obj).read(yv3VarM9335a0.f20041a, yv3VarM9335a0.f20043c, (int) Math.min(j, 8192 - yv3VarM9335a0.f20043c));
                    if (i2 == -1) {
                        if (yv3VarM9335a0.f20042b == yv3VarM9335a0.f20043c) {
                            c2714qs.f14364a = yv3VarM9335a0.m11762a();
                            bw3.m1665a(yv3VarM9335a0);
                        }
                        return -1L;
                    }
                    yv3VarM9335a0.f20043c += i2;
                    long j2 = i2;
                    c2714qs.f14365b += j2;
                    return j2;
                } catch (AssertionError e2) {
                    Logger logger = j15.f8112a;
                    if (e2.getCause() != null) {
                        String message = e2.getMessage();
                        z = message != null ? o74.m7975V0(message, "getsockname failed", false) : false;
                    }
                    if (z) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
        }
    }

    public C2363jf(e44 e44Var, C2363jf c2363jf) {
        this.f8382b = e44Var;
        this.f8383c = c2363jf;
    }
}
