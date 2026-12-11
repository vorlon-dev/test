package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b45 extends pm2 {

    /* JADX INFO: renamed from: b */
    public final Context f1309b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ce1 f1310c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b45(ce1 ce1Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 1);
        this.f1310c = ce1Var;
        this.f1309b = context.getApplicationContext();
    }

    @Override // p000.pm2, android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i2 = de1.f3608a;
        ce1 ce1Var = this.f1310c;
        Context context = this.f1309b;
        int iM3058c = ce1Var.m3058c(context, i2);
        int i3 = oe1.f11779e;
        if (iM3058c == 1 || iM3058c == 2 || iM3058c == 3 || iM3058c == 9) {
            Intent intentM3057a = ce1Var.m3057a(iM3058c, context, "n");
            ce1Var.m1929g(context, iM3058c, intentM3057a == null ? null : PendingIntent.getActivity(context, 0, intentM3057a, 201326592));
        }
    }
}
