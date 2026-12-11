package p000;

import com.onesignal.notifications.internal.ingress.C1102b;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sw2 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f15726a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1102b f15727b;

    /* JADX INFO: renamed from: c */
    public int f15728c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw2(C1102b c1102b, Continuation<? super sw2> continuation) {
        super(continuation);
        this.f15727b = c1102b;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15726a = obj;
        this.f15728c |= Integer.MIN_VALUE;
        C1102b c1102b = C1102b.f3081a;
        return this.f15727b.m2629d(null, this);
    }
}
