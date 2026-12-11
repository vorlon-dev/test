package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: kd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2410kd extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f9102a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1093a f9103b;

    /* JADX INFO: renamed from: c */
    public int f9104c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2410kd(ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a, Continuation<? super C2410kd> continuation) {
        super(continuation);
        this.f9103b = viewTreeObserverOnGlobalLayoutListenerC1093a;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9102a = obj;
        this.f9104c |= Integer.MIN_VALUE;
        return this.f9103b.m2612i(this);
    }
}
