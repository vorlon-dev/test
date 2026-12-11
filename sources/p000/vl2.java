package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.HandlerThread;
import android.util.Log;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import androidx.media3.exoplayer.source.preload.PreCacheHelper;
import androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import androidx.webkit.WebViewCompat;
import com.google.firebase.firestore.core.TransactionRunner;
import com.google.firebase.firestore.local.SQLiteOverlayMigrationManager;
import com.google.firebase.firestore.util.Util;
import com.onesignal.NotificationOpenedActivityHMS;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.platform.PlatformViewsController;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vl2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17752b;

    public /* synthetic */ vl2(Object obj, int i) {
        this.f17751a = i;
        this.f17752b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f17751a;
        boolean z = true;
        String str = null;
        Map mapUnmodifiableMap = null;
        Object obj = this.f17752b;
        switch (i) {
            case 0:
                ((wl2) obj).f18438a.notImplemented();
                return;
            case 1:
                zx2 zx2Var = (zx2) obj;
                AndroidUtils.f3031a.getClass();
                zx2Var.getClass();
                if (zx2Var.isDestroyed() || zx2Var.isFinishing()) {
                    return;
                }
                zx2Var.finish();
                return;
            case 2:
                NotificationOpenedActivityHMS notificationOpenedActivityHMS = (NotificationOpenedActivityHMS) obj;
                AndroidUtils.f3031a.getClass();
                notificationOpenedActivityHMS.getClass();
                if (notificationOpenedActivityHMS.isDestroyed() || notificationOpenedActivityHMS.isFinishing()) {
                    return;
                }
                notificationOpenedActivityHMS.finish();
                return;
            case 3:
                ((hb3) obj).mo4463e();
                return;
            case 4:
                ((PlatformViewsController) obj).lambda$onEndFrame$0();
                return;
            case 5:
                ((PlaybackVideoGraphWrapper) obj).lambda$flush$1();
                return;
            case 6:
                ((PreCacheHelper) obj).lambda$stop$1();
                return;
            case 7:
                gg3 gg3Var = (gg3) obj;
                i72 i72Var = gg3Var.f5872f;
                if (gg3Var.f5868b == 0) {
                    gg3Var.f5869c = true;
                    i72Var.m4832e(u62.ON_PAUSE);
                }
                if (gg3Var.f5867a == 0 && gg3Var.f5869c) {
                    i72Var.m4832e(u62.ON_STOP);
                    gg3Var.f5870d = true;
                    return;
                }
                return;
            case 8:
                pq3 pq3Var = ((oq3) obj).f12850l;
                pq3Var.f13589X.m4236a(new RunnableC0022af(pq3Var, 21));
                return;
            case 9:
                ((HandlerThread) obj).quit();
                return;
            case 10:
                ((SQLiteOverlayMigrationManager) obj).lambda$buildOverlays$0();
                return;
            case 11:
                w92 w92Var = (w92) obj;
                synchronized (((ArrayDeque) w92Var.f18168e)) {
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) w92Var.f18165b).edit();
                    String str2 = (String) w92Var.f18166c;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) w92Var.f18168e).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append((String) w92Var.f18167d);
                    }
                    editorEdit.putString(str2, sb.toString()).apply();
                    break;
                }
                return;
            case 12:
                ((EventChannel.EventSink) obj).success(null);
                return;
            case 13:
                ((SphericalGLSurfaceView) obj).lambda$onDetachedFromWindow$0();
                return;
            case 14:
                ((SsMediaSource) obj).startLoadingManifest();
                return;
            case 15:
                ((wa4) obj).reset();
                return;
            case 16:
                wj4 wj4Var = (wj4) obj;
                wj4.C2963a c2963a = wj4.Companion;
                wj4Var.f18398A = true;
                try {
                    if (wj4Var.f18406w == null) {
                        Method methodM11045a = wj4.C2963a.m11045a(wj4.Companion, wj4.f18397C);
                        wj4Var.f18406w = methodM11045a;
                        methodM11045a.getClass();
                        methodM11045a.setAccessible(true);
                    }
                    Method method = wj4Var.f18406w;
                    method.getClass();
                    Object obj2 = wj4Var.f18405v;
                    Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) wj4Var.f18399a).f3046e;
                    context.getClass();
                    Object objInvoke = method.invoke(obj2, 3, context.getPackageName(), "inapp", null);
                    objInvoke.getClass();
                    Bundle bundle = (Bundle) objInvoke;
                    if (bundle.getInt("RESPONSE_CODE") == 0) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        stringArrayList2.getClass();
                        int size = stringArrayList2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            String str3 = stringArrayList2.get(i2);
                            stringArrayList.getClass();
                            String str4 = stringArrayList.get(i2);
                            String string = new JSONObject(str3).getString("purchaseToken");
                            if (!wj4Var.f18408y.contains(string) && !arrayList2.contains(string)) {
                                arrayList2.add(string);
                                arrayList.add(str4);
                            }
                        }
                        if (arrayList.size() > 0) {
                            wj4Var.m11043a(arrayList, arrayList2);
                        } else if (stringArrayList2.size() == 0) {
                            wj4Var.f18409z = false;
                            ((jf3) wj4Var.f18400b).m6472c("GTPlayerPurchases", "ExistingPurchases", Boolean.FALSE);
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                wj4Var.f18398A = false;
                return;
            case 17:
                ((TransactionRunner) obj).lambda$runWithBackoff$2();
                return;
            case 18:
                mj4 mj4Var = (mj4) obj;
                synchronized (((AtomicMarkableReference) mj4Var.f10657v)) {
                    try {
                        if (((AtomicMarkableReference) mj4Var.f10657v).isMarked()) {
                            str = (String) ((AtomicMarkableReference) mj4Var.f10657v).getReference();
                            ((AtomicMarkableReference) mj4Var.f10657v).set(str, false);
                        } else {
                            z = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (z) {
                    ((zk2) mj4Var.f10651a).m12009i((String) mj4Var.f10653c, str);
                    return;
                }
                return;
            case 19:
                u11 u11Var = (u11) obj;
                ((AtomicReference) u11Var.f16668d).set(null);
                synchronized (u11Var) {
                    if (((AtomicMarkableReference) u11Var.f16667c).isMarked()) {
                        f52 f52Var = (f52) ((AtomicMarkableReference) u11Var.f16667c).getReference();
                        synchronized (f52Var) {
                            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(f52Var.f4832a));
                        }
                        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) u11Var.f16667c;
                        atomicMarkableReference.set((f52) atomicMarkableReference.getReference(), false);
                    }
                }
                if (mapUnmodifiableMap != null) {
                    mj4 mj4Var2 = (mj4) u11Var.f16669e;
                    ((zk2) mj4Var2.f10651a).m12008h((String) mj4Var2.f10653c, mapUnmodifiableMap, u11Var.f16666b);
                    return;
                }
                return;
            case 20:
                Util.lambda$crashMainThread$1((RuntimeException) obj);
                return;
            case 21:
                WebViewCompat.lambda$startUpWebView$2((WebViewCompat.WebViewStartUpCallback) obj);
                return;
            case 22:
                xw4 xw4Var = (xw4) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + xw4Var.f19248a.getAction() + " finishing.");
                xw4Var.f19249b.trySetResult(null);
                return;
            default:
                by3 by3Var = (by3) obj;
                ((gs3) by3Var.f1866d).m4303L(new eh1(by3Var, 27));
                return;
        }
    }
}
