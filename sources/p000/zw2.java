package p000;

import com.onesignal.notifications.internal.ingress.C1101a;
import com.onesignal.notifications.internal.ingress.NotificationIngressDrainWorker;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zw2 extends z80 {

    /* JADX INFO: renamed from: a */
    public NotificationIngressDrainWorker f20792a;

    /* JADX INFO: renamed from: b */
    public C1101a f20793b;

    /* JADX INFO: renamed from: c */
    public sw1 f20794c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f20795d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ NotificationIngressDrainWorker f20796e;

    /* JADX INFO: renamed from: f */
    public int f20797f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw2(NotificationIngressDrainWorker notificationIngressDrainWorker, Continuation<? super zw2> continuation) {
        super(continuation);
        this.f20796e = notificationIngressDrainWorker;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f20795d = obj;
        this.f20797f |= Integer.MIN_VALUE;
        NotificationIngressDrainWorker.C1100a c1100a = NotificationIngressDrainWorker.Companion;
        return this.f20796e.m2622j(null, null, this);
    }
}
