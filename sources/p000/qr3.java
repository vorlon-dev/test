package p000;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qr3 {

    /* JADX INFO: renamed from: h */
    public static int f14350h;

    /* JADX INFO: renamed from: i */
    public static PendingIntent f14351i;

    /* JADX INFO: renamed from: j */
    public static final Pattern f14352j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b */
    public final Context f14354b;

    /* JADX INFO: renamed from: c */
    public final nj1 f14355c;

    /* JADX INFO: renamed from: d */
    public final ScheduledThreadPoolExecutor f14356d;

    /* JADX INFO: renamed from: f */
    public Messenger f14358f;

    /* JADX INFO: renamed from: g */
    public on5 f14359g;

    /* JADX INFO: renamed from: a */
    public final w24 f14353a = new w24(0);

    /* JADX INFO: renamed from: e */
    public final Messenger f14357e = new Messenger(new re6(this, Looper.getMainLooper()));

    public qr3(Context context) {
        this.f14354b = context;
        this.f14355c = new nj1(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new pr2("fcm-rpc-timeout-executor"));
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f14356d = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final void m9322a(Bundle bundle, String str) {
        w24 w24Var = this.f14353a;
        synchronized (w24Var) {
            try {
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) w24Var.remove(str);
                if (taskCompletionSource != null) {
                    taskCompletionSource.setResult(bundle);
                    return;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21);
                sb.append("Missing callback for ");
                sb.append(str);
                Log.w("Rpc", sb.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX INFO: renamed from: b */
    public final Task m9323b(Bundle bundle) {
        String string;
        int iM7741a;
        Context context;
        synchronized (qr3.class) {
            int i = f14350h;
            f14350h = i + 1;
            string = Integer.toString(i);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        w24 w24Var = this.f14353a;
        synchronized (w24Var) {
            w24Var.put(string, taskCompletionSource);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f14355c.m7741a() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context2 = this.f14354b;
        synchronized (qr3.class) {
            try {
                if (f14351i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f14351i = PendingIntent.getBroadcast(context2, 0, intent2, s56.f15206a);
                }
                intent.putExtra("app", f14351i);
            } catch (Throwable th) {
                throw th;
            }
        }
        intent.putExtra("kid", n32.m7636l(new StringBuilder(String.valueOf(string).length() + 5), "|ID|", string, "|"));
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f14357e);
        if (this.f14358f == null && this.f14359g == null) {
            iM7741a = this.f14355c.m7741a();
            context = this.f14354b;
            if (iM7741a == 2) {
                context.startService(intent);
            } else if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        } else {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f14358f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f14359g.f12806a.send(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                iM7741a = this.f14355c.m7741a();
                context = this.f14354b;
                if (iM7741a == 2) {
                    context.startService(intent);
                } else if (Build.VERSION.SDK_INT < 34) {
                    context.sendBroadcast(intent);
                } else {
                    context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                }
            }
        }
        taskCompletionSource.getTask().addOnCompleteListener(wm0.f18454c, new jf4(this, string, this.f14356d.schedule(new k35(taskCompletionSource, 4), 30L, TimeUnit.SECONDS), 8));
        return taskCompletionSource.getTask();
    }
}
