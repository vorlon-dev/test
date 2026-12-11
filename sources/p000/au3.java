package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class au3 extends AbstractC2897v implements ra0 {

    /* JADX INFO: renamed from: d */
    public final Continuation f1101d;

    public au3(fa0 fa0Var, Continuation continuation) {
        super(fa0Var, true, true);
        this.f1101d = continuation;
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: e */
    public void mo1239e(Object obj) throws zm0 {
        oq4.m8571K(im4.m5000s(obj), uz1.intercepted(this.f1101d));
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: f */
    public void mo1240f(Object obj) {
        this.f1101d.resumeWith(im4.m5000s(obj));
    }

    @Override // p000.ra0
    public final ra0 getCallerFrame() {
        Continuation continuation = this.f1101d;
        if (continuation instanceof ra0) {
            return (ra0) continuation;
        }
        return null;
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: y */
    public final boolean mo1241y() {
        return true;
    }

    /* JADX INFO: renamed from: R */
    public void mo1238R() {
    }
}
