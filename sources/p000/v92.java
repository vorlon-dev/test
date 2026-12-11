package p000;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v92 {

    /* JADX INFO: renamed from: a */
    public final IntentFilter f17541a;

    /* JADX INFO: renamed from: b */
    public final BroadcastReceiver f17542b;

    /* JADX INFO: renamed from: c */
    public boolean f17543c;

    /* JADX INFO: renamed from: d */
    public boolean f17544d;

    public v92(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        this.f17541a = intentFilter;
        this.f17542b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Receiver{");
        sb.append(this.f17542b);
        sb.append(" filter=");
        sb.append(this.f17541a);
        if (this.f17544d) {
            sb.append(" DEAD");
        }
        sb.append("}");
        return sb.toString();
    }
}
