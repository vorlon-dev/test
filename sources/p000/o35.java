package p000;

import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o35 extends GoogleApiClient {

    /* JADX INFO: renamed from: b */
    public final be1 f11579b;

    public o35(be1 be1Var) {
        this.f11579b = be1Var;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: a */
    public final Looper mo1815a() {
        return this.f11579b.f1479g;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: b */
    public final boolean mo1816b() {
        throw new UnsupportedOperationException("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final n60 blockingConnect() {
        throw new UnsupportedOperationException("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void connect() {
        throw new UnsupportedOperationException("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void disconnect() {
        throw new UnsupportedOperationException("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
    }

    /* JADX INFO: renamed from: e */
    public final o55 m7951e(o55 o55Var) {
        o55Var.m2041h();
        be1 be1Var = this.f11579b;
        he1 he1Var = be1Var.f1483k;
        he1Var.getClass();
        x35 x35Var = new x35(new e45(o55Var), he1Var.f6566x.get(), be1Var);
        pm2 pm2Var = he1Var.f6556C;
        pm2Var.sendMessage(pm2Var.obtainMessage(4, x35Var));
        return o55Var;
    }
}
