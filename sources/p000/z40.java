package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z40 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20291a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20292b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f20293c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f20294d;

    public /* synthetic */ z40(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i) {
        this.f20291a = 4;
        this.f20292b = eventDispatcher;
        this.f20294d = drmSessionEventListener;
        this.f20293c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f20291a;
        Object obj = this.f20294d;
        int i2 = this.f20293c;
        Object obj2 = this.f20292b;
        switch (i) {
            case 0:
                a50 a50Var = (a50) obj2;
                Serializable serializable = (Serializable) ((r55) obj).f14600b;
                String str = (String) a50Var.f13865a.get(Integer.valueOf(i2));
                if (str != null) {
                    C2402k6 c2402k6 = (C2402k6) a50Var.f13869e.get(str);
                    if ((c2402k6 != null ? c2402k6.f8967a : null) != null) {
                        InterfaceC0460b6 interfaceC0460b6 = c2402k6.f8967a;
                        interfaceC0460b6.getClass();
                        if (a50Var.f13868d.remove(str)) {
                            interfaceC0460b6.mo1332d(serializable);
                        }
                    } else {
                        a50Var.f13871g.remove(str);
                        a50Var.f13870f.put(str, serializable);
                    }
                    break;
                }
                break;
            case 1:
                ((a50) obj2).m9050a(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case 2:
                ((zr0) obj2).onGreatestScrollPercentageIncreased(i2, (Bundle) obj);
                break;
            case 3:
                ((qg3) ((fm0) obj2).f5129d).mo6386g(i2, obj);
                break;
            case 4:
                ((DrmSessionEventListener.EventDispatcher) obj2).lambda$drmSessionAcquired$0((DrmSessionEventListener) obj, i2);
                break;
            default:
                ListenerSet.lambda$queueEvent$0((CopyOnWriteArraySet) obj2, i2, (ListenerSet.Event) obj);
                break;
        }
    }

    public /* synthetic */ z40(Object obj, int i, int i2, Object obj2) {
        this.f20291a = i2;
        this.f20292b = obj;
        this.f20293c = i;
        this.f20294d = obj2;
    }
}
