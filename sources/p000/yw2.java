package p000;

import com.onesignal.notifications.internal.ingress.C1101a;
import com.onesignal.notifications.internal.ingress.NotificationIngressDrainWorker;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yw2 extends z80 {

    /* JADX INFO: renamed from: a */
    public NotificationIngressDrainWorker f20075a;

    /* JADX INFO: renamed from: b */
    public C1101a f20076b;

    /* JADX INFO: renamed from: c */
    public Iterator f20077c;

    /* JADX INFO: renamed from: d */
    public int f20078d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20079e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ NotificationIngressDrainWorker f20080f;

    /* JADX INFO: renamed from: v */
    public int f20081v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw2(NotificationIngressDrainWorker notificationIngressDrainWorker, Continuation<? super yw2> continuation) {
        super(continuation);
        this.f20080f = notificationIngressDrainWorker;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f20079e = obj;
        this.f20081v |= Integer.MIN_VALUE;
        return this.f20080f.mo1170g(this);
    }
}
