package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xj4 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ wj4 f19026a;

    public xj4(wj4 wj4Var) {
        this.f19026a = wj4Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Method method;
        wj4 wj4Var = this.f19026a;
        componentName.getClass();
        iBinder.getClass();
        try {
            Class<?> cls = Class.forName("com.android.vending.billing.IInAppBillingService$Stub");
            wj4.Companion.getClass();
            Method[] methods = cls.getMethods();
            methods.getClass();
            int length = methods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = methods[i];
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && nz1.m7903b(parameterTypes[0], IBinder.class)) {
                    break;
                } else {
                    i++;
                }
            }
            method.getClass();
            method.setAccessible(true);
            wj4Var.f18405v = method.invoke(null, iBinder);
            if (wj4Var.f18398A) {
                return;
            }
            new Thread(new vl2(wj4Var, 16)).start();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
        wj4.f18396B = -99;
        this.f19026a.f18405v = null;
    }
}
