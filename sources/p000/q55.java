package p000;

import android.content.Context;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q55 {

    /* JADX INFO: renamed from: a */
    public static final zc2 f13860a = new zc2("GoogleSignInCommon", new String[0]);

    /* JADX INFO: renamed from: a */
    public static void m9049a(Context context) {
        r55.m9455q(context).m9464r();
        Set set = GoogleApiClient.f2416a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((GoogleApiClient) it.next()).mo1818d();
        }
        synchronized (he1.f6552G) {
            try {
                he1 he1Var = he1.f6553H;
                if (he1Var != null) {
                    he1Var.f6566x.incrementAndGet();
                    pm2 pm2Var = he1Var.f6556C;
                    pm2Var.sendMessageAtFrontOfQueue(pm2Var.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
