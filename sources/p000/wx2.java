package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wx2 implements Handler.Callback, ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f18588a;

    /* JADX INFO: renamed from: b */
    public final Handler f18589b;

    /* JADX INFO: renamed from: c */
    public final HashMap f18590c = new HashMap();

    /* JADX INFO: renamed from: d */
    public HashSet f18591d = new HashSet();

    public wx2(Context context) {
        this.f18588a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f18589b = new Handler(handlerThread.getLooper(), this);
    }

    /* JADX INFO: renamed from: a */
    public final void m11105a(vx2 vx2Var) {
        boolean z;
        ArrayDeque arrayDeque = vx2Var.f17934d;
        ComponentName componentName = vx2Var.f17931a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + arrayDeque.size() + " queued tasks");
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (vx2Var.f17932b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f18588a;
            boolean zBindService = context.bindService(component, this, 33);
            vx2Var.f17932b = zBindService;
            if (zBindService) {
                vx2Var.f17935e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = vx2Var.f17932b;
        }
        if (!z || vx2Var.f17933c == null) {
            m11106b(vx2Var);
            return;
        }
        while (true) {
            tx2 tx2Var = (tx2) arrayDeque.peek();
            if (tx2Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + tx2Var);
                }
                tx2Var.m10164a(vx2Var.f17933c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        m11106b(vx2Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m11106b(vx2 vx2Var) {
        ComponentName componentName = vx2Var.f17931a;
        ArrayDeque arrayDeque = vx2Var.f17934d;
        Handler handler = this.f18589b;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = vx2Var.f17935e;
        int i2 = i + 1;
        vx2Var.f17935e = i2;
        if (i2 <= 6) {
            int i3 = (1 << i) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i3 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i3);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + vx2Var.f17935e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        un1 un1Var = null;
        if (i == 0) {
            tx2 tx2Var = (tx2) message.obj;
            String string = Settings.Secure.getString(this.f18588a.getContentResolver(), "enabled_notification_listeners");
            synchronized (xx2.f19261c) {
                if (string != null) {
                    try {
                        if (!string.equals(xx2.f19262d)) {
                            String[] strArrSplit = string.split(ServerSentEventKt.COLON, -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            xx2.f19263e = hashSet2;
                            xx2.f19262d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = xx2.f19263e;
            }
            if (!hashSet.equals(this.f18591d)) {
                this.f18591d = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.f18588a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet3) {
                    if (!this.f18590c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f18590c.put(componentName2, new vx2(componentName2));
                    }
                }
                Iterator it = this.f18590c.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        vx2 vx2Var = (vx2) entry.getValue();
                        if (vx2Var.f17932b) {
                            this.f18588a.unbindService(this);
                            vx2Var.f17932b = false;
                        }
                        vx2Var.f17933c = null;
                        it.remove();
                    }
                }
            }
            for (vx2 vx2Var2 : this.f18590c.values()) {
                vx2Var2.f17934d.add(tx2Var);
                m11105a(vx2Var2);
            }
        } else if (i == 1) {
            ux2 ux2Var = (ux2) message.obj;
            ComponentName componentName3 = ux2Var.f17330a;
            IBinder iBinder = ux2Var.f17331b;
            vx2 vx2Var3 = (vx2) this.f18590c.get(componentName3);
            if (vx2Var3 != null) {
                int i2 = tn1.f16298a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(un1.f17089k);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof un1)) {
                        sn1 sn1Var = new sn1();
                        sn1Var.f15595a = iBinder;
                        un1Var = sn1Var;
                    } else {
                        un1Var = (un1) iInterfaceQueryLocalInterface;
                    }
                }
                vx2Var3.f17933c = un1Var;
                vx2Var3.f17935e = 0;
                m11105a(vx2Var3);
                return true;
            }
        } else if (i == 2) {
            vx2 vx2Var4 = (vx2) this.f18590c.get((ComponentName) message.obj);
            if (vx2Var4 != null) {
                if (vx2Var4.f17932b) {
                    this.f18588a.unbindService(this);
                    vx2Var4.f17932b = false;
                }
                vx2Var4.f17933c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            vx2 vx2Var5 = (vx2) this.f18590c.get((ComponentName) message.obj);
            if (vx2Var5 != null) {
                m11105a(vx2Var5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f18589b.obtainMessage(1, new ux2(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f18589b.obtainMessage(2, componentName).sendToTarget();
    }
}
