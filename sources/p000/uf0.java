package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.util.Log;
import androidx.media3.datasource.DataSourceBitmapLoader;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.core.QueryOrPipeline;
import com.google.firebase.firestore.model.DocumentKey;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uf0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16951a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16952b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f16953c;

    public /* synthetic */ uf0(int i, Object obj, Object obj2) {
        this.f16951a = i;
        this.f16952b = obj;
        this.f16953c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        ServiceInfo serviceInfo;
        String str2;
        int i;
        ComponentName componentNameStartService;
        switch (this.f16951a) {
            case 0:
                return ((DataSourceBitmapLoader) this.f16952b).lambda$decodeBitmap$1((byte[]) this.f16953c);
            case 1:
                return ((DataSourceBitmapLoader) this.f16952b).lambda$loadBitmap$2((Uri) this.f16953c);
            case 2:
                Context context = (Context) this.f16952b;
                Intent intent = (Intent) this.f16953c;
                by3 by3VarM1681k = by3.m1681k();
                by3VarM1681k.getClass();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                ((ArrayDeque) by3VarM1681k.f1866d).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (by3VarM1681k) {
                    try {
                        str = (String) by3VarM1681k.f1863a;
                        if (str == null) {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                                Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            } else if (!context.getPackageName().equals(serviceInfo.packageName) || (str2 = serviceInfo.name) == null) {
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                            } else {
                                if (str2.startsWith(".")) {
                                    by3VarM1681k.f1863a = context.getPackageName() + serviceInfo.name;
                                } else {
                                    by3VarM1681k.f1863a = serviceInfo.name;
                                }
                                str = (String) by3VarM1681k.f1863a;
                            }
                            str = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (str != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Restricting intent to a specific service: ".concat(str));
                    }
                    intent2.setClassName(context.getPackageName(), str);
                }
                try {
                    if (by3VarM1681k.m1697n(context)) {
                        componentNameStartService = jd1.m6419a0(context, intent2);
                    } else {
                        componentNameStartService = context.startService(intent2);
                        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
                    }
                    if (componentNameStartService == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i = 404;
                    } else {
                        i = -1;
                    }
                } catch (IllegalStateException e) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e);
                    i = 402;
                } catch (SecurityException e2) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e2);
                    i = 401;
                }
                return Integer.valueOf(i);
            case 3:
                return ((FirestoreClient) this.f16952b).lambda$getDocumentFromLocalCache$9((DocumentKey) this.f16953c);
            default:
                return ((FirestoreClient) this.f16952b).lambda$getDocumentsFromLocalCache$11((QueryOrPipeline) this.f16953c);
        }
    }
}
