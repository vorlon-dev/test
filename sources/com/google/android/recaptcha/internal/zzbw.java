package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import p000.InterfaceC2721qy;
import p000.InterfaceC2813sy;
import p000.a22;
import p000.b22;
import p000.ba1;
import p000.c22;
import p000.d40;
import p000.da0;
import p000.e40;
import p000.ea0;
import p000.ew3;
import p000.f12;
import p000.fa0;
import p000.fw3;
import p000.g12;
import p000.im4;
import p000.jg1;
import p000.kd1;
import p000.lk0;
import p000.n91;
import p000.on0;
import p000.qw3;
import p000.rl5;
import p000.z12;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbw implements lk0 {
    private final /* synthetic */ d40 zza;

    public zzbw(d40 d40Var) {
        this.zza = d40Var;
    }

    @Override // p000.f12
    public final InterfaceC2721qy attachChild(InterfaceC2813sy interfaceC2813sy) {
        return this.zza.attachChild(interfaceC2813sy);
    }

    @Override // p000.lk0
    public final Object await(Continuation continuation) {
        return ((e40) this.zza).await(continuation);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException g12Var;
        c22 c22Var = (c22) this.zza;
        if (th != null) {
            c22Var.getClass();
            g12Var = c22.m1772L(c22Var, th);
        } else {
            g12Var = new g12(c22Var.mo1787k(), null, c22Var);
        }
        c22Var.mo1785i(g12Var);
        return true;
    }

    @Override // p000.fa0
    public final Object fold(Object obj, ba1 ba1Var) {
        c22 c22Var = (c22) this.zza;
        c22Var.getClass();
        return rl5.m9593h(c22Var, obj, ba1Var);
    }

    @Override // p000.fa0
    public final da0 get(ea0 ea0Var) {
        c22 c22Var = (c22) this.zza;
        c22Var.getClass();
        return rl5.m9594i(c22Var, ea0Var);
    }

    @Override // p000.f12
    public final CancellationException getCancellationException() {
        return this.zza.getCancellationException();
    }

    @Override // p000.f12
    public final qw3 getChildren() {
        return this.zza.getChildren();
    }

    @Override // p000.lk0
    public final Object getCompleted() {
        return ((e40) this.zza).m1792p();
    }

    @Override // p000.lk0
    public final Throwable getCompletionExceptionOrNull() {
        return ((c22) this.zza).getCompletionExceptionOrNull();
    }

    @Override // p000.da0
    public final ea0 getKey() {
        return this.zza.getKey();
    }

    public final fw3 getOnAwait() {
        e40 e40Var = (e40) this.zza;
        e40Var.getClass();
        im4.m4988g(3, z12.f20208a);
        im4.m4988g(3, a22.f36a);
        return new kd1(e40Var, 19);
    }

    public final ew3 getOnJoin() {
        ((c22) this.zza).getClass();
        im4.m4988g(3, b22.f1261a);
        return new jg1(27);
    }

    public final f12 getParent() {
        c22 c22Var = (c22) this.zza;
        c22Var.getClass();
        InterfaceC2721qy interfaceC2721qy = (InterfaceC2721qy) c22.f1978b.get(c22Var);
        if (interfaceC2721qy != null) {
            return interfaceC2721qy.getParent();
        }
        return null;
    }

    @Override // p000.f12
    public final on0 invokeOnCompletion(boolean z, boolean z2, n91 n91Var) {
        return ((c22) this.zza).invokeOnCompletion(z, z2, n91Var);
    }

    @Override // p000.f12
    public final boolean isActive() {
        return this.zza.isActive();
    }

    @Override // p000.f12
    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    @Override // p000.f12
    public final boolean isCompleted() {
        return this.zza.isCompleted();
    }

    @Override // p000.f12
    public final Object join(Continuation continuation) {
        return this.zza.join(continuation);
    }

    @Override // p000.fa0
    public final fa0 minusKey(ea0 ea0Var) {
        return this.zza.minusKey(ea0Var);
    }

    @Override // p000.fa0
    public final fa0 plus(fa0 fa0Var) {
        return this.zza.plus(fa0Var);
    }

    @Override // p000.f12
    public final boolean start() {
        return this.zza.start();
    }

    public final f12 plus(f12 f12Var) {
        this.zza.getClass();
        return f12Var;
    }

    @Override // p000.f12
    public final on0 invokeOnCompletion(n91 n91Var) {
        return this.zza.invokeOnCompletion(n91Var);
    }

    @Override // p000.f12
    public final void cancel(CancellationException cancellationException) {
        this.zza.cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        da0 da0Var = this.zza;
        da0Var.getClass();
        ((c22) da0Var).cancel(null);
    }
}
