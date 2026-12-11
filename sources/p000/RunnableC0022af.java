package p000;

import android.app.NotificationManager;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.work.Worker;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import kotlin.Unit;

/* JADX INFO: renamed from: af */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC0022af implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f241a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f242b;

    public RunnableC0022af(Worker worker, b04 b04Var) {
        this.f241a = 27;
        this.f242b = b04Var;
    }

    /* JADX INFO: renamed from: a */
    public tz3 m344a() throws IOException {
        e02 e02Var = (e02) this.f242b;
        tz3 tz3Var = new tz3();
        Cursor cursorM1619k = e02Var.f3998a.m1619k(new n34("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
        while (cursorM1619k.moveToNext()) {
            try {
                tz3Var.add(Integer.valueOf(cursorM1619k.getInt(0)));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3062yw.m11776e(cursorM1619k, th);
                    throw th2;
                }
            }
        }
        Unit unit = Unit.INSTANCE;
        cursorM1619k.close();
        tz3 tz3VarM4773d = i15.m4773d(tz3Var);
        if (tz3VarM4773d.f16637a.isEmpty()) {
            return tz3VarM4773d;
        }
        if (((e02) this.f242b).f4004g == null) {
            C0522cg.m1953m("Required value was null.");
            return null;
        }
        j91 j91Var = ((e02) this.f242b).f4004g;
        if (j91Var != null) {
            j91Var.m6365b();
            return tz3VarM4773d;
        }
        C0522cg.m1952l("Required value was null.");
        return null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set setM344a;
        Object obj;
        int i = 0;
        switch (this.f241a) {
            case 0:
                C1313df c1313df = (C1313df) this.f242b;
                k23 k23Var = c1313df.f3621d;
                try {
                    C1528hf c1528hf = c1313df.f3626x;
                    if (c1528hf != null) {
                        C2714qs c2714qs = c1313df.f3619b;
                        long j = c2714qs.f14365b;
                        if (j > 0) {
                            c1528hf.mo3071v(j, c2714qs);
                        }
                    }
                } catch (IOException e) {
                    k23Var.m6669o(e);
                }
                try {
                    C1528hf c1528hf2 = c1313df.f3626x;
                    if (c1528hf2 != null) {
                        c1528hf2.close();
                    }
                } catch (IOException e2) {
                    k23Var.m6669o(e2);
                }
                try {
                    Socket socket = c1313df.f3627y;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (IOException e3) {
                    k23Var.m6669o(e3);
                    return;
                }
            case 1:
                q82 q82Var = (q82) this.f242b;
                vo0 vo0Var = q82Var.f13976c;
                C3048yi c3048yi = q82Var.f13974a;
                if (q82Var.f13971D) {
                    if (q82Var.f13969B) {
                        q82Var.f13969B = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c3048yi.f19693e = jCurrentAnimationTimeMillis;
                        c3048yi.f19695g = -1L;
                        c3048yi.f19694f = jCurrentAnimationTimeMillis;
                        c3048yi.f19696h = 0.5f;
                    }
                    if ((c3048yi.f19695g > 0 && AnimationUtils.currentAnimationTimeMillis() > c3048yi.f19695g + ((long) c3048yi.f19697i)) || !q82Var.m9165e()) {
                        q82Var.f13971D = false;
                        return;
                    }
                    if (q82Var.f13970C) {
                        q82Var.f13970C = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        vo0Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (c3048yi.f19694f == 0) {
                        gu0.m4315f("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fM11628a = c3048yi.m11628a(jCurrentAnimationTimeMillis2);
                    long j2 = jCurrentAnimationTimeMillis2 - c3048yi.f19694f;
                    c3048yi.f19694f = jCurrentAnimationTimeMillis2;
                    q82Var.f13973F.scrollListBy((int) (j2 * ((fM11628a * 4.0f) + ((-4.0f) * fM11628a * fM11628a)) * c3048yi.f19692d));
                    WeakHashMap weakHashMap = cs4.f3237a;
                    vo0Var.postOnAnimation(this);
                    return;
                }
                return;
            case 2:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) ((kd1) this.f242b).f9110b;
                int i2 = bottomSheetBehavior.f2502m;
                if (i2 != 2 || i2 == 0) {
                    return;
                }
                bottomSheetBehavior.f2502m = 0;
                return;
            case 3:
                ((zk0) this.f242b).f20592a.onReady();
                return;
            case 4:
                ((l00) ((fl0) this.f242b).f5117b).mo1552g();
                return;
            case 5:
                rm0 rm0Var = (rm0) this.f242b;
                rm0Var.f14880b.onDismiss(rm0Var.f14888y);
                return;
            case 6:
                vo0 vo0Var2 = (vo0) this.f242b;
                vo0Var2.f17777A = null;
                vo0Var2.drawableStateChanged();
                return;
            case 7:
                v44 v44Var = (v44) this.f242b;
                if (v44Var.f17460b.isEmpty()) {
                    return;
                }
                v44Var.m10566e();
                return;
            case 8:
                ((q71) this.f242b).m9154z(true);
                return;
            case 9:
                iz1 iz1Var = (iz1) ((t45) this.f242b).f15865c;
                ng2 ng2Var = iz1Var.f7661r;
                iz1Var.f7660q = null;
                iz1Var.f7661r = null;
                ng2Var.mo1995b(j64.f8227o.m6334h("InternalSubchannel closed transport due to address change"));
                return;
            case 10:
                ReentrantReadWriteLock.ReadLock lock = ((e02) this.f242b).f3998a.f1695h.readLock();
                lock.getClass();
                lock.lock();
                try {
                    try {
                        if (((e02) this.f242b).m3264a() && ((e02) this.f242b).f4002e.compareAndSet(true, false) && !((e02) this.f242b).f3998a.m1617g().getWritableDatabase().m226Q()) {
                            a91 writableDatabase = ((e02) this.f242b).f3998a.m1617g().getWritableDatabase();
                            writableDatabase.m231i();
                            try {
                                setM344a = m344a();
                                writableDatabase.m229U();
                                writableDatabase.m233p();
                                lock.unlock();
                                if (setM344a.isEmpty()) {
                                    return;
                                }
                                e02 e02Var = (e02) this.f242b;
                                synchronized (e02Var.f4006i) {
                                    try {
                                        Iterator it = e02Var.f4006i.iterator();
                                        while (true) {
                                            ns3 ns3Var = (ns3) it;
                                            if (ns3Var.hasNext()) {
                                                ((d02) ((Map.Entry) ns3Var.next()).getValue()).m2839a(setM344a);
                                            } else {
                                                Unit unit = Unit.INSTANCE;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                return;
                            } catch (Throwable th2) {
                                writableDatabase.m233p();
                                throw th2;
                            }
                        }
                        lock.unlock();
                        return;
                    } catch (Throwable th3) {
                        lock.unlock();
                        throw th3;
                    }
                } catch (SQLiteException e4) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e4);
                    setM344a = pr0.f13592a;
                } catch (IllegalStateException e5) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e5);
                    setM344a = pr0.f13592a;
                }
                break;
            case 11:
                synchronized (((i92) this.f242b).f7060a) {
                    obj = ((i92) this.f242b).f7065f;
                    ((i92) this.f242b).f7065f = i92.f7059k;
                    break;
                }
                ((i92) this.f242b).mo4868h(obj);
                return;
            case 12:
                ((eg2) ((a70) this.f242b).f138b).m3394r();
                return;
            case 13:
                eg2 eg2Var = ((xf2) this.f242b).f18928p;
                eg2Var.f4359m.m3049f();
                if (eg2Var.f4369w) {
                    eg2Var.f4368v.mo8926O();
                    return;
                }
                return;
            case 14:
                iz1 iz1Var2 = ((dg2) this.f242b).f3669y;
                iz1Var2.f7654k.execute(new bz1(iz1Var2, eg2.f4314h0, i));
                return;
            case 15:
                C2562nf c2562nf = (C2562nf) this.f242b;
                long j3 = c2562nf.f11122a;
                long jMax = Math.max(2 * j3, j3);
                C2607of c2607of = (C2607of) c2562nf.f11123b;
                if (c2607of.f11784b.compareAndSet(j3, jMax)) {
                    C2607of.f11782c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{c2607of.f11783a, Long.valueOf(jMax)});
                    return;
                }
                return;
            case 16:
                k23 k23Var2 = (k23) this.f242b;
                k23Var2.f8904o.execute(k23Var2.f8909t);
                synchronized (((k23) this.f242b).f8900k) {
                    k23 k23Var3 = (k23) this.f242b;
                    k23Var3.f8877C = Integer.MAX_VALUE;
                    k23Var3.m6672s();
                    break;
                }
                return;
            case 17:
                hb3 hb3Var = (hb3) this.f242b;
                hb3Var.f6488k = null;
                if (hb3Var.f6485h.m3984b()) {
                    hb3Var.mo4463e();
                    return;
                }
                return;
            case 18:
                ((rl5) ((fb3) this.f242b).f4929c).mo3081v();
                return;
            case 19:
                uf2 uf2Var = (uf2) this.f242b;
                if (uf2Var.f16987z) {
                    return;
                }
                uf2Var.f16982u.mo1552g();
                return;
            case 20:
                hq3 hq3Var = (hq3) this.f242b;
                uf2 uf2Var2 = (uf2) hq3Var.f6748c.f18596c;
                jq3 jq3Var = hq3Var.f6747b;
                al2 al2Var = uf2.f16954E;
                uf2Var2.m10386r(jq3Var);
                return;
            case 21:
                ((pq3) this.f242b).mo8926O();
                return;
            case 22:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f242b;
                if (searchView$SearchAutoComplete.f569f) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f569f = false;
                    return;
                }
                return;
            case 23:
                ((Toolbar) this.f242b).m482u();
                return;
            case 24:
                fj4 fj4Var = (fj4) this.f242b;
                Window.Callback callback = fj4Var.f5090b;
                Menu menuM3657v = fj4Var.m3657v();
                kj2 kj2Var = menuM3657v instanceof kj2 ? (kj2) menuM3657v : null;
                if (kj2Var != null) {
                    kj2Var.m6843w();
                }
                try {
                    menuM3657v.clear();
                    if (!callback.onCreatePanelMenu(0, menuM3657v) || !callback.onPreparePanel(0, null, menuM3657v)) {
                        menuM3657v.clear();
                    }
                    if (kj2Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (kj2Var != null) {
                        kj2Var.m6842v();
                    }
                }
                break;
            case 25:
                ((fs4) this.f242b).m3881j(0);
                return;
            case 26:
                Worker worker = (Worker) this.f242b;
                try {
                    worker.f990e.m1304i(worker.mo1171g());
                    return;
                } catch (Throwable th4) {
                    worker.f990e.m1305j(th4);
                    return;
                }
            case 27:
                try {
                    throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
                } catch (Throwable th5) {
                    ((b04) this.f242b).m1305j(th5);
                    return;
                }
            case 28:
                z25 z25Var = (z25) this.f242b;
                de1 de1Var = z25Var.f20250d;
                Context context = z25Var.f20249c;
                de1Var.getClass();
                if (oe1.f11775a.getAndSet(true)) {
                    return;
                }
                try {
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                    if (notificationManager != null) {
                        notificationManager.cancel(10436);
                        return;
                    }
                    return;
                } catch (SecurityException e6) {
                    Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e6);
                    return;
                }
            default:
                ((l35) this.f242b).m7074a();
                return;
        }
    }

    public /* synthetic */ RunnableC0022af(Object obj, int i) {
        this.f241a = i;
        this.f242b = obj;
    }
}
