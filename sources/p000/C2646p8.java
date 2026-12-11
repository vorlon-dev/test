package p000;

import android.content.Context;
import android.util.Log;
import io.grpc.android.C1803b;

/* JADX INFO: renamed from: p8 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2646p8 extends w51 {

    /* JADX INFO: renamed from: a */
    public final pf2 f13216a;

    /* JADX INFO: renamed from: b */
    public Context f13217b;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    static {
        try {
            try {
                ((ig2) f23.class.asSubclass(ig2.class).getConstructor(null).newInstance(null)).getClass();
            } catch (Exception e) {
                Log.w("AndroidChannelBuilder", "Failed to construct OkHttpChannelProvider", e);
            }
        } catch (ClassCastException e2) {
            Log.w("AndroidChannelBuilder", "Couldn't cast OkHttpChannelProvider to ManagedChannelProvider", e2);
        }
    }

    public C2646p8(pf2 pf2Var) {
        this.f13216a = pf2Var;
    }

    @Override // p000.w51, p000.pf2
    /* JADX INFO: renamed from: a */
    public final of2 mo3612a() {
        return new C1803b(this.f13216a.mo3612a(), this.f13217b);
    }

    @Override // p000.pf2
    /* JADX INFO: renamed from: b */
    public final void mo3283b() {
        this.f13216a.mo3283b();
    }

    @Override // p000.pf2
    /* JADX INFO: renamed from: c */
    public final void mo3284c() {
        this.f13216a.mo3284c();
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: d */
    public final pf2 mo3285d() {
        return this.f13216a;
    }
}
