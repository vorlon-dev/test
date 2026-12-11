package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: ld */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2457ld extends z80 {

    /* JADX INFO: renamed from: a */
    public ViewTreeObserverOnGlobalLayoutListenerC1093a f9797a;

    /* JADX INFO: renamed from: b */
    public Object f9798b;

    /* JADX INFO: renamed from: c */
    public int f9799c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f9800d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1093a f9801e;

    /* JADX INFO: renamed from: f */
    public int f9802f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2457ld(ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a, Continuation<? super C2457ld> continuation) {
        super(continuation);
        this.f9801e = viewTreeObserverOnGlobalLayoutListenerC1093a;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9800d = obj;
        this.f9802f |= Integer.MIN_VALUE;
        return this.f9801e.m2613j(this);
    }
}
