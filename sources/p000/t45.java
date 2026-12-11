package p000;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import io.grpc.android.C1803b;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t45 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15863a;

    /* JADX INFO: renamed from: b */
    public Object f15864b;

    /* JADX INFO: renamed from: c */
    public final Object f15865c;

    public t45(rn0 rn0Var, pd6 pd6Var) {
        this.f15863a = 21;
        this.f15865c = rn0Var;
        jd1.m6448t(pd6Var, "savedListener");
        this.f15864b = pd6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ij2 ij2Var;
        vk0 vk0Var;
        jr2 jr2Var;
        List listSingletonList;
        Throwable thM10226o;
        ez1 ez1Var;
        j64 j64VarMo4461a;
        Object obj;
        int i = 2;
        lx4 lx4Var = null;
        lx4Var = null;
        lx4 lx4Var2 = null;
        int i2 = 0;
        int i3 = 0;
        z = false;
        boolean z = false;
        z = false;
        boolean z2 = false;
        z = false;
        boolean z3 = false;
        char c = 1;
        switch (this.f15863a) {
            case 0:
                r25 r25Var = (r25) this.f15865c;
                if (r25Var.f14535a) {
                    q45 q45Var = (q45) this.f15864b;
                    n60 n60Var = q45Var.f13841b;
                    if (n60Var.m7671i()) {
                        d72 d72Var = r25Var.mLifecycleFragment;
                        Activity activity = r25Var.getActivity();
                        PendingIntent pendingIntent = n60Var.f10989c;
                        lh0.m7228k(pendingIntent);
                        int i4 = q45Var.f13840a;
                        int i5 = GoogleApiActivity.f2414b;
                        Intent intent = new Intent(activity, (Class<?>) GoogleApiActivity.class);
                        intent.putExtra("pending_intent", pendingIntent);
                        intent.putExtra("failing_client_id", i4);
                        intent.putExtra("notify_manager", false);
                        d72Var.startActivityForResult(intent, 1);
                        return;
                    }
                    Activity activity2 = r25Var.getActivity();
                    int i6 = n60Var.f10988b;
                    ce1 ce1Var = r25Var.f14538d;
                    if (ce1Var.m3057a(i6, activity2, null) != null) {
                        ce1Var.m1928f(r25Var.getActivity(), r25Var.mLifecycleFragment, n60Var.f10988b, r25Var);
                        return;
                    }
                    if (n60Var.f10988b != 18) {
                        int i7 = q45Var.f13840a;
                        r25Var.f14536b.set(null);
                        r25Var.m9447a(n60Var, i7);
                        return;
                    }
                    Activity activity3 = r25Var.getActivity();
                    ProgressBar progressBar = new ProgressBar(activity3, null, R.attr.progressBarStyleLarge);
                    progressBar.setIndeterminate(true);
                    progressBar.setVisibility(0);
                    AlertDialog.Builder builder = new AlertDialog.Builder(activity3);
                    builder.setView(progressBar);
                    builder.setMessage(f45.m3538b(activity3, 18));
                    builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
                    AlertDialog alertDialogCreate = builder.create();
                    ce1.m1925j(activity3, alertDialogCreate, "GooglePlayServicesUpdatingDialog", r25Var);
                    ce1.m1924i(r25Var.getActivity().getApplicationContext(), new s45(this, alertDialogCreate));
                    return;
                }
                return;
            case 1:
                C2509m5 c2509m5 = (C2509m5) this.f15864b;
                C2643p5 c2643p5 = (C2643p5) this.f15865c;
                kj2 kj2Var = c2643p5.f13154c;
                if (kj2Var != null && (ij2Var = kj2Var.f9273e) != null) {
                    ij2Var.mo3956f(kj2Var);
                }
                View view = (View) c2643p5.f13159w;
                if (view != null && view.getWindowToken() != null) {
                    if (c2509m5.m11633b()) {
                        c2643p5.f13147H = c2509m5;
                    } else if (c2509m5.f19792e != null) {
                        c2509m5.m11634d(0, 0, false, false);
                        c2643p5.f13147H = c2509m5;
                    }
                }
                c2643p5.f13149J = null;
                return;
            case 2:
                ((C2988x5) this.f15864b).f18716a = this.f15865c;
                return;
            case 3:
                ((Application) this.f15864b).unregisterActivityLifecycleCallbacks((C2988x5) this.f15865c);
                return;
            case 4:
                Object obj2 = this.f15865c;
                Object obj3 = this.f15864b;
                try {
                    Method method = AbstractC3028y5.f19401d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        AbstractC3028y5.f19402e.invoke(obj3, obj2, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 5:
                ((C1803b) this.f15865c).f7393c.unregisterNetworkCallback((C2595o8) this.f15864b);
                return;
            case 6:
                ((C0472bc) ((r55) this.f15864b).f14600b).m1399b((Typeface) this.f15865c);
                return;
            case 7:
                ((ag2) this.f15865c).m358a(j64.f8220h.m6334h(((StringBuilder) this.f15864b).toString()), true);
                return;
            case 8:
                AbstractC2634oz abstractC2634oz = ((ag2) this.f15865c).f288f;
                j64 j64Var = (j64) this.f15864b;
                abstractC2634oz.cancel(j64Var.f8231b, j64Var.f8232c);
                return;
            case 9:
                ((ag2) this.f15865c).f288f.sendMessage(this.f15864b);
                return;
            case 10:
                ((zk0) this.f15865c).f20592a.onHeaders((fl2) this.f15864b);
                return;
            case 11:
                ((zk0) this.f15865c).f20592a.onMessage(this.f15864b);
                return;
            case 12:
                jd1.m6401A(((eg2) ((cl0) this.f15865c).f2345h.f14600b).f4324G.get(), "Channel must have been shut down");
                return;
            case 13:
                ((gl0) this.f15865c).f5992c.mo3243c((v00) this.f15864b);
                return;
            case 14:
                ((gl0) this.f15865c).f5992c.mo3248j((ph0) this.f15864b);
                return;
            case 15:
                ((gl0) this.f15865c).f5992c.mo3249k((ih0) this.f15864b);
                return;
            case 16:
                ((gl0) this.f15865c).f5992c.mo3244e((hh3) this.f15864b);
                return;
            case 17:
                ((gl0) this.f15865c).f5992c.mo1517f((j64) this.f15864b);
                return;
            case 18:
                ((l00) ((fl0) this.f15865c).f5117b).mo1549c((kl5) this.f15864b);
                return;
            case 19:
                ((l00) ((fl0) this.f15865c).f5117b).mo1547a((fl2) this.f15864b);
                return;
            case 20:
                xc2 xc2VarM11246h = xc2.m11246h();
                String str = hl0.f6690d;
                StringBuilder sb = new StringBuilder("Scheduling work ");
                tx4 tx4Var = (tx4) this.f15864b;
                sb.append(tx4Var.f16559a);
                xc2VarM11246h.m11249c(str, sb.toString());
                ((hl0) this.f15865c).f6691a.mo7713c(tx4Var);
                return;
            case 21:
                pd6 pd6Var = (pd6) this.f15864b;
                rn0 rn0Var = (rn0) this.f15865c;
                String str2 = rn0Var.f14903a0;
                dd0 dd0Var = rn0Var.f14907e0;
                Logger logger = rn0.f14893o0;
                Level level = Level.FINER;
                if (logger.isLoggable(level)) {
                    logger.finer("Attempting DNS resolution of " + str2);
                }
                try {
                    try {
                        dj1 dj1VarM11310a = rn0Var.f14899W.m11310a(InetSocketAddress.createUnresolved(str2, rn0Var.f14904b0));
                        ls0 ls0Var = dj1VarM11310a != null ? new ls0(dj1VarM11310a) : null;
                        List list = Collections.EMPTY_LIST;
                        C3045yf c3045yf = C3045yf.f19635b;
                        if (ls0Var == null) {
                            lx4 lx4VarM9613A0 = rn0Var.m9613A0();
                            try {
                                j64 j64Var2 = (j64) lx4VarM9613A0.f10255b;
                                if (j64Var2 != null) {
                                    pd6Var.mo8559D(j64Var2);
                                    vk0Var = new vk0(i, this, ((j64) lx4VarM9613A0.f10255b) == null);
                                } else {
                                    List list2 = (List) lx4VarM9613A0.f10256c;
                                    if (list2 != null) {
                                        list = list2;
                                    }
                                    jr2 jr2Var2 = (jr2) lx4VarM9613A0.f10257d;
                                    jr2Var = jr2Var2 != null ? jr2Var2 : null;
                                    lx4Var = lx4VarM9613A0;
                                    listSingletonList = list;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                lx4Var = lx4VarM9613A0;
                                pd6Var.mo8559D(j64.f8227o.m6334h("Unable to resolve host " + str2).m6333g(e));
                                if (lx4Var != null && ((j64) lx4Var.f10255b) == null) {
                                    z2 = true;
                                }
                                vk0Var = new vk0(i, this, z2);
                            } catch (Throwable th2) {
                                th = th2;
                                lx4Var2 = lx4VarM9613A0;
                                if (lx4Var2 != null && ((j64) lx4Var2.f10255b) == null) {
                                    z3 = true;
                                }
                                dd0Var.execute(new vk0(i, this, z3));
                                throw th;
                            }
                            dd0Var.execute(vk0Var);
                            return;
                        }
                        if (logger.isLoggable(level)) {
                            logger.finer("Using proxy address " + ls0Var);
                        }
                        listSingletonList = Collections.singletonList(ls0Var);
                        jr2Var = null;
                        pd6Var.mo8560E(new kr2(listSingletonList, c3045yf, jr2Var));
                        if (lx4Var != null && ((j64) lx4Var.f10255b) == null) {
                            z = true;
                        }
                        vk0Var = new vk0(i, this, z);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
                dd0Var.execute(vk0Var);
                return;
            case 22:
                sa1 sa1Var = (sa1) this.f15865c;
                Future future = (Future) this.f15864b;
                if ((future instanceof AbstractC2856u0) && (thM10226o = ((AbstractC2856u0) future).m10226o()) != null) {
                    sa1Var.onFailure(thM10226o);
                    return;
                }
                try {
                    sa1Var.onSuccess(va1.m10624b(future));
                    return;
                } catch (ExecutionException e4) {
                    sa1Var.onFailure(e4.getCause());
                    return;
                } catch (Throwable th4) {
                    sa1Var.onFailure(th4);
                    return;
                }
            case 23:
                fz1 fz1Var = ((iz1) this.f15865c).f7655l;
                SocketAddress socketAddress = (SocketAddress) ((ls0) fz1Var.f5471a.get(fz1Var.f5472b)).f10154a.get(fz1Var.f5473c);
                fz1 fz1Var2 = ((iz1) this.f15865c).f7655l;
                fz1Var2.f5471a = (List) this.f15864b;
                fz1Var2.m3986d();
                ((iz1) this.f15865c).f7656m = (List) this.f15864b;
                x60 x60Var = ((iz1) this.f15865c).f7666w.f19441a;
                x60 x60Var2 = x60.f18734b;
                if (x60Var == x60Var2 || ((iz1) this.f15865c).f7666w.f19441a == x60.f18733a) {
                    fz1 fz1Var3 = ((iz1) this.f15865c).f7655l;
                    while (true) {
                        if (i3 < fz1Var3.f5471a.size()) {
                            int iIndexOf = ((ls0) fz1Var3.f5471a.get(i3)).f10154a.indexOf(socketAddress);
                            if (iIndexOf == -1) {
                                i3++;
                            } else {
                                fz1Var3.f5472b = i3;
                                fz1Var3.f5473c = iIndexOf;
                            }
                        } else {
                            x60 x60Var3 = ((iz1) this.f15865c).f7666w.f19441a;
                            iz1 iz1Var = (iz1) this.f15865c;
                            if (x60Var3 == x60Var2) {
                                ez1Var = iz1Var.f7665v;
                                ((iz1) this.f15865c).f7665v = null;
                                ((iz1) this.f15865c).f7655l.m3986d();
                                iz1.m5809f((iz1) this.f15865c, x60.f18736d);
                            } else {
                                iz1Var.f7664u.mo1995b(j64.f8227o.m6334h("InternalSubchannel closed pending transport due to address change"));
                                iz1 iz1Var2 = (iz1) this.f15865c;
                                iz1Var2.f7664u = null;
                                iz1Var2.f7655l.m3986d();
                                iz1.m5810g((iz1) this.f15865c);
                            }
                        }
                        ez1Var = null;
                    }
                } else {
                    ez1Var = null;
                }
                if (ez1Var != null) {
                    iz1 iz1Var3 = (iz1) this.f15865c;
                    if (iz1Var3.f7660q != null) {
                        iz1Var3.f7661r.mo1995b(j64.f8227o.m6334h("InternalSubchannel closed transport early due to address change"));
                        ((iz1) this.f15865c).f7660q.m11116b();
                        iz1 iz1Var4 = (iz1) this.f15865c;
                        iz1Var4.f7660q = null;
                        iz1Var4.f7661r = null;
                    }
                    iz1 iz1Var5 = (iz1) this.f15865c;
                    iz1Var5.f7661r = ez1Var;
                    iz1Var5.f7660q = iz1Var5.f7654k.m3046c(new RunnableC0022af(this, 9), 5L, TimeUnit.SECONDS, iz1Var5.f7649f);
                    return;
                }
                return;
            case 24:
                if (((iz1) ((pe6) this.f15865c).f13395c).f7666w.f19441a == x60.f18737e) {
                    return;
                }
                ez1 ez1Var2 = ((iz1) ((pe6) this.f15865c).f13395c).f7665v;
                pe6 pe6Var = (pe6) this.f15865c;
                ez1 ez1Var3 = (ez1) pe6Var.f13394b;
                iz1 iz1Var6 = (iz1) pe6Var.f13395c;
                if (ez1Var2 == ez1Var3) {
                    iz1Var6.f7665v = null;
                    ((iz1) ((pe6) this.f15865c).f13395c).f7655l.m3986d();
                    iz1.m5809f((iz1) ((pe6) this.f15865c).f13395c, x60.f18736d);
                    return;
                }
                if (iz1Var6.f7664u == ez1Var3) {
                    jd1.m6453y(((iz1) ((pe6) this.f15865c).f13395c).f7666w.f19441a, "Expected state is CONNECTING, actual state is %s", iz1Var6.f7666w.f19441a == x60.f18733a);
                    fz1 fz1Var4 = ((iz1) ((pe6) this.f15865c).f13395c).f7655l;
                    ls0 ls0Var2 = (ls0) fz1Var4.f5471a.get(fz1Var4.f5472b);
                    int i8 = fz1Var4.f5473c + 1;
                    fz1Var4.f5473c = i8;
                    if (i8 >= ls0Var2.f10154a.size()) {
                        fz1Var4.f5472b++;
                        fz1Var4.f5473c = 0;
                    }
                    fz1 fz1Var5 = ((iz1) ((pe6) this.f15865c).f13395c).f7655l;
                    int i9 = fz1Var5.f5472b;
                    int size = fz1Var5.f5471a.size();
                    iz1 iz1Var7 = (iz1) ((pe6) this.f15865c).f13395c;
                    if (i9 < size) {
                        iz1.m5810g(iz1Var7);
                        return;
                    }
                    iz1Var7.f7664u = null;
                    iz1Var7.f7655l.m3986d();
                    iz1 iz1Var8 = (iz1) ((pe6) this.f15865c).f13395c;
                    j64 j64Var3 = (j64) this.f15864b;
                    iz1Var8.f7654k.m3049f();
                    jd1.m6443o(!j64Var3.m6332f(), "The error status must not be OK");
                    iz1Var8.m5812h(new y60(x60.f18735c, j64Var3));
                    if (iz1Var8.f7657n == null) {
                        iz1Var8.f7646c.getClass();
                        iz1Var8.f7657n = jc4.m6378w();
                    }
                    long jM10439a = iz1Var8.f7657n.m10439a();
                    p64 p64Var = iz1Var8.f7658o;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long jM8756a = jM10439a - p64Var.m8756a();
                    iz1Var8.f7652i.mo4752r("TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", new Object[]{iz1.m5811i(j64Var3), Long.valueOf(jM8756a)}, 2);
                    jd1.m6401A(iz1Var8.f7659p == null, "previous reconnectTask is not done");
                    iz1Var8.f7659p = iz1Var8.f7654k.m3046c(new az1(iz1Var8, i2), jM8756a, timeUnit, iz1Var8.f7649f);
                    return;
                }
                return;
            case 25:
                break;
            case 26:
                yf2 yf2Var = (yf2) this.f15865c;
                j64 j64Var4 = (j64) this.f15864b;
                Logger logger2 = eg2.f4310d0;
                Level level2 = Level.WARNING;
                eg2 eg2Var = yf2Var.f19643m;
                logger2.log(level2, "[{0}] Failed to resolve name. status={1}", new Object[]{eg2Var.f4344a, j64Var4});
                bg2 bg2Var = eg2Var.f4334Q;
                if (bg2Var.f1516a.get() == eg2.f4316j0) {
                    bg2Var.m1456i(null);
                }
                if (eg2Var.f4349c0 != 3) {
                    eg2Var.f4332O.mo4752r("Failed to resolve name: {0}", new Object[]{j64Var4}, 3);
                    eg2Var.f4349c0 = 3;
                }
                xf2 xf2Var = yf2Var.f19641k;
                if (xf2Var != eg2Var.f4370x) {
                    return;
                }
                ((o92) xf2Var.f18927o.f1864b).mo4462c(j64Var4);
                return;
            case 27:
                C2956wf c2956wf = qy1.f14452a;
                yf2 yf2Var2 = (yf2) this.f15865c;
                eg2 eg2Var2 = yf2Var2.f19643m;
                if (eg2Var2.f4368v != yf2Var2.f19642l) {
                    return;
                }
                kr2 kr2Var = (kr2) this.f15864b;
                List list3 = kr2Var.f9416a;
                eg2Var2.f4332O.mo4752r("Resolved address: {0}, config={1}", new Object[]{list3, kr2Var.f9417b}, 1);
                eg2 eg2Var3 = ((yf2) this.f15865c).f19643m;
                if (eg2Var3.f4349c0 != 2) {
                    eg2Var3.f4332O.mo4752r("Address resolved: {0}", new Object[]{list3}, 2);
                    ((yf2) this.f15865c).f19643m.f4349c0 = 2;
                }
                kr2 kr2Var2 = (kr2) this.f15864b;
                jr2 jr2Var3 = kr2Var2.f9418c;
                nq3 nq3Var = (nq3) kr2Var2.f9417b.f19636a.get(pq3.f13587Z);
                qy1 qy1Var = (qy1) ((kr2) this.f15864b).f9417b.f19636a.get(c2956wf);
                lg2 lg2Var = (jr2Var3 == null || (obj = jr2Var3.f8632b) == null) ? null : (lg2) obj;
                j64 j64Var5 = jr2Var3 != null ? jr2Var3.f8631a : null;
                eg2 eg2Var4 = ((yf2) this.f15865c).f19643m;
                int i10 = 21;
                int i11 = 10;
                if (eg2Var4.f4337T) {
                    if (lg2Var != null) {
                        bg2 bg2Var2 = eg2Var4.f4334Q;
                        if (qy1Var != null) {
                            bg2Var2.m1456i(qy1Var);
                            if (lg2Var.m7192b() != null) {
                                ((yf2) this.f15865c).f19643m.f4332O.mo4751q(1, "Method configs in service config will be discarded due to presence ofconfig-selector");
                            }
                        } else {
                            bg2Var2.m1456i(lg2Var.m7192b());
                        }
                    } else if (j64Var5 == null) {
                        lg2Var = eg2.f4315i0;
                        eg2Var4.f4334Q.m1456i(null);
                    } else {
                        if (!eg2Var4.f4336S) {
                            eg2Var4.f4332O.mo4751q(2, "Fallback to error due to invalid first service config without default config");
                            ((yf2) this.f15865c).mo8559D(jr2Var3.f8631a);
                            if (nq3Var != null) {
                                boolean zM6332f = jr2Var3.f8631a.m6332f();
                                pq3 pq3Var = nq3Var.f11306a;
                                C1489gn c1489gn = pq3Var.f13589X;
                                if (!zM6332f) {
                                    c1489gn.m4236a(new RunnableC0022af(pq3Var, i10));
                                    return;
                                }
                                dd0 dd0Var2 = c1489gn.f6033b;
                                dd0Var2.m3049f();
                                dd0Var2.execute(new k61(c1489gn, i11));
                                return;
                            }
                            return;
                        }
                        lg2Var = eg2Var4.f4335R;
                    }
                    if (!lg2Var.equals(((yf2) this.f15865c).f19643m.f4335R)) {
                        ((yf2) this.f15865c).f19643m.f4332O.mo4752r("Service config changed{0}", new Object[]{lg2Var == eg2.f4315i0 ? " to empty" : ""}, 2);
                        eg2 eg2Var5 = ((yf2) this.f15865c).f19643m;
                        eg2Var5.f4335R = lg2Var;
                        eg2Var5.f4345a0.f137a = lg2Var.f9893d;
                    }
                    try {
                        ((yf2) this.f15865c).f19643m.f4336S = true;
                    } catch (RuntimeException e5) {
                        eg2.f4310d0.log(Level.WARNING, "[" + ((yf2) this.f15865c).f19643m.f4344a + "] Unexpected exception from parsing service config", (Throwable) e5);
                    }
                    break;
                } else {
                    if (lg2Var != null) {
                        eg2Var4.f4332O.mo4751q(2, "Service config from name resolver discarded by channel settings");
                    }
                    eg2 eg2Var6 = ((yf2) this.f15865c).f19643m;
                    lg2Var = eg2.f4315i0;
                    if (qy1Var != null) {
                        eg2Var6.f4332O.mo4751q(2, "Config selector from name resolver discarded by channel settings");
                    }
                    ((yf2) this.f15865c).f19643m.f4334Q.m1456i(lg2Var.m7192b());
                }
                C3045yf c3045yf2 = ((kr2) this.f15864b).f9417b;
                yf2 yf2Var3 = (yf2) this.f15865c;
                if (yf2Var3.f19641k == yf2Var3.f19643m.f4370x) {
                    c3045yf2.getClass();
                    se3 se3Var = new se3(c3045yf2);
                    if (c3045yf2.f19636a.containsKey(c2956wf)) {
                        IdentityHashMap identityHashMap = new IdentityHashMap(((C3045yf) se3Var.f15404b).f19636a);
                        identityHashMap.remove(c2956wf);
                        se3Var.f15404b = new C3045yf(identityHashMap);
                    }
                    IdentityHashMap identityHashMap2 = (IdentityHashMap) se3Var.f15405c;
                    if (identityHashMap2 != null) {
                        identityHashMap2.remove(c2956wf);
                    }
                    Map map = lg2Var.f9895f;
                    if (map != null) {
                        se3Var.m9825p(o92.f11669b, map);
                        se3Var.m9818h();
                    }
                    C3045yf c3045yfM9818h = se3Var.m9818h();
                    by3 by3Var = ((yf2) this.f15865c).f19641k.f18927o;
                    C3045yf c3045yf3 = C3045yf.f19635b;
                    l92 l92Var = new l92(list3, c3045yfM9818h, lg2Var.f9894e);
                    xf2 xf2Var2 = (xf2) by3Var.f1863a;
                    sx3 sx3Var = (sx3) l92Var.f9742c;
                    if (sx3Var == null) {
                        try {
                            wx4 wx4Var = (wx4) by3Var.f1866d;
                            String str3 = (String) wx4Var.f18596c;
                            p92 p92VarM9170b = ((q92) wx4Var.f18595b).m9170b(str3);
                            if (p92VarM9170b == null) {
                                throw new C2414kh("Trying to load '" + str3 + "' because using default policy, but it's unavailable");
                            }
                            sx3Var = new sx3(p92VarM9170b, null);
                        } catch (C2414kh e6) {
                            xf2Var2.mo1844I(x60.f18735c, new sf2(j64.f8226n.m6334h(e6.getMessage())));
                            ((o92) by3Var.f1864b).mo4464f();
                            by3Var.f1865c = null;
                            by3Var.f1864b = new C2366jh();
                            j64VarMo4461a = j64.f8217e;
                        }
                    }
                    Object obj4 = sx3Var.f15746b;
                    p92 p92Var = sx3Var.f15745a;
                    if (((p92) by3Var.f1865c) == null || !p92Var.mo4726a().equals(((p92) by3Var.f1865c).mo4726a())) {
                        xf2Var2.mo1844I(x60.f18733a, new C1570ih(i2));
                        ((o92) by3Var.f1864b).mo4464f();
                        by3Var.f1865c = p92Var;
                        o92 o92Var = (o92) by3Var.f1864b;
                        by3Var.f1864b = p92Var.mo4727b(xf2Var2);
                        xf2Var2.f18928p.f4332O.mo4752r("Load balancer changed from {0} to {1}", new Object[]{o92Var.getClass().getSimpleName(), ((o92) by3Var.f1864b).getClass().getSimpleName()}, 2);
                    }
                    if (obj4 != null) {
                        xf2Var2.f18928p.f4332O.mo4752r("Load-balancing config: {0}", new Object[]{obj4}, 1);
                    }
                    j64VarMo4461a = ((o92) by3Var.f1864b).mo4461a(new l92(l92Var.f9740a, l92Var.f9741b, obj4));
                    if (nq3Var != null) {
                        boolean zM6332f2 = j64VarMo4461a.m6332f();
                        pq3 pq3Var2 = nq3Var.f11306a;
                        C1489gn c1489gn2 = pq3Var2.f13589X;
                        if (!zM6332f2) {
                            c1489gn2.m4236a(new RunnableC0022af(pq3Var2, i10));
                            return;
                        }
                        dd0 dd0Var3 = c1489gn2.f6033b;
                        dd0Var3.m3049f();
                        dd0Var3.execute(new k61(c1489gn2, i11));
                        return;
                    }
                    return;
                }
                return;
            case 28:
                ag2 ag2Var = (ag2) this.f15864b;
                bg2 bg2Var3 = (bg2) this.f15865c;
                eg2 eg2Var7 = bg2Var3.f1519d;
                if (bg2Var3.f1516a.get() != eg2.f4316j0) {
                    ag2Var.m361d();
                    return;
                }
                if (eg2Var7.f4319B == null) {
                    eg2Var7.f4319B = new LinkedHashSet();
                    eg2Var7.f4343Z.m11322j(eg2Var7.f4320C, true);
                }
                eg2Var7.f4319B.add(ag2Var);
                return;
            default:
                ((C2770rz) this.f15864b).run();
                ag2 ag2Var2 = (ag2) this.f15865c;
                ag2Var2.f296n.f1519d.f4359m.execute(new wk0(ag2Var2, c == true ? 1 : 0));
                return;
        }
        while (true) {
            try {
                ((Runnable) this.f15864b).run();
            } catch (Throwable th5) {
                pd6.m8885y(jr0.f8629a, th5);
            }
            try {
                Runnable runnableM9751Q = ((s72) this.f15865c).m9751Q();
                if (runnableM9751Q == null) {
                    return;
                }
                this.f15864b = runnableM9751Q;
                i2++;
                if (i2 >= 16) {
                    s72 s72Var = (s72) this.f15865c;
                    if (oq4.m8574N(s72Var.f15231c, s72Var)) {
                        s72 s72Var2 = (s72) this.f15865c;
                        oq4.m8573M(s72Var2.f15231c, s72Var2, this);
                        return;
                    }
                }
            } catch (Throwable th6) {
                s72 s72Var3 = (s72) this.f15865c;
                synchronized (s72Var3.f15235v) {
                    s72.f15229w.decrementAndGet(s72Var3);
                    throw th6;
                }
            }
        }
    }

    public String toString() {
        switch (this.f15863a) {
            case 22:
                u11 u11VarM9565A = rl5.m9565A(this);
                sa1 sa1Var = (sa1) this.f15865c;
                lx4 lx4Var = new lx4(20);
                ((lx4) u11VarM9565A.f16669e).f10257d = lx4Var;
                u11VarM9565A.f16669e = lx4Var;
                lx4Var.f10256c = sa1Var;
                return u11VarM9565A.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ t45(Object obj, Object obj2, int i, boolean z) {
        this.f15863a = i;
        this.f15864b = obj;
        this.f15865c = obj2;
    }

    public /* synthetic */ t45(int i, Object obj, Object obj2) {
        this.f15863a = i;
        this.f15865c = obj;
        this.f15864b = obj2;
    }
}
