package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p000.fe3;
import p000.jo1;
import p000.ko1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class PostMessageService extends Service {
    private jo1 mBinder;

    public PostMessageService() {
        fe3 fe3Var = new fe3();
        fe3Var.attachInterface(fe3Var, ko1.f9360l);
        this.mBinder = fe3Var;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mBinder;
    }
}
