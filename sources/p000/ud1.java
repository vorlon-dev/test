package p000;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationServices;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ud1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ bm3 f16909a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pd1 f16910b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yl3 f16911c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud1(bm3 bm3Var, pd1 pd1Var, yl3 yl3Var, Continuation<? super ud1> continuation) {
        super(2, continuation);
        this.f16909a = bm3Var;
        this.f16910b = pd1Var;
        this.f16911c = yl3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new ud1(this.f16909a, this.f16910b, this.f16911c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((ud1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        n60 n60Var;
        Location locationM9177b;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        pd1.C2654b c2654b = new pd1.C2654b((pd1) this.f16909a.f1638a);
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f16910b.f13343a).f3046e;
        context.getClass();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        C1478ge c1478ge = new C1478ge(0);
        C1478ge c1478ge2 = new C1478ge(0);
        Object obj2 = ce1.f2195d;
        p25 p25Var = d45.f3435a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        context.getMainLooper();
        String packageName = context.getPackageName();
        String name = context.getClass().getName();
        C2826t9 c2826t9 = LocationServices.API;
        lh0.m7229l(c2826t9, "Api must not be null");
        Class<?>[] clsArr = null;
        c1478ge2.put(c2826t9, null);
        gk5 gk5Var = c2826t9.f15952a;
        lh0.m7229l(gk5Var, "Base client builder must not be null");
        List listMo4225m = gk5Var.mo4225m();
        hashSet2.addAll(listMo4225m);
        hashSet.addAll(listMo4225m);
        arrayList.add(c2654b);
        arrayList2.add(c2654b);
        Handler handler = this.f16910b.f13345c.f13352a;
        lh0.m7229l(handler, "Handler must not be null");
        Looper looper = handler.getLooper();
        lh0.m7222e("must call addApi() to add at least one API", !c1478ge2.isEmpty());
        u24 u24Var = u24.f16683a;
        C2826t9 c2826t10 = d45.f3436b;
        if (c1478ge2.containsKey(c2826t10)) {
            u24Var = (u24) c1478ge2.get(c2826t10);
        }
        u24 u24Var2 = u24Var;
        boolean z = true;
        kz0 kz0Var = new kz0(hashSet, c1478ge, packageName, name, u24Var2);
        Map map = (Map) kz0Var.f9547d;
        C1478ge c1478ge3 = new C1478ge(0);
        C1478ge c1478ge4 = new C1478ge(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((C1312de) c1478ge2.keySet()).iterator();
        C2826t9 c2826t11 = null;
        while (true) {
            C0519ce c0519ce = (C0519ce) it;
            if (!c0519ce.hasNext()) {
                kz0 kz0Var2 = kz0Var;
                C1478ge c1478ge5 = c1478ge3;
                ArrayList arrayList4 = arrayList2;
                Class<?>[] clsArr2 = clsArr;
                Looper looper2 = looper;
                boolean z2 = z;
                C1478ge c1478ge6 = c1478ge4;
                C2826t9 c2826t12 = c2826t11;
                if (c2826t12 != null) {
                    boolean zEquals = hashSet.equals(hashSet2);
                    String str = c2826t12.f15954c;
                    if (!zEquals) {
                        C0522cg.m1953m(n32.m7633i("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return clsArr2;
                    }
                }
                c35 c35Var = new c35(context, new ReentrantLock(), looper2, kz0Var2, c1478ge5, arrayList, arrayList4, c1478ge6, c35.m1814g(c1478ge6.values(), z2), arrayList3);
                Set set = GoogleApiClient.f2416a;
                synchronized (set) {
                    set.add(c35Var);
                }
                ge1 ge1Var = new ge1(c35Var);
                try {
                    Object objInvoke = ge1Var.f5821b.getMethod("blockingConnect", clsArr2).invoke(ge1Var.f5820a, clsArr2);
                    objInvoke.getClass();
                    n60Var = (n60) objInvoke;
                } catch (Throwable th) {
                    th.printStackTrace();
                    n60Var = null;
                }
                if (n60Var == null || n60Var.m7672j() != z2) {
                    StringBuilder sb = new StringBuilder("GMSLocationController connection to GoogleApiService failed: (");
                    sb.append(n60Var != null ? new Integer(n60Var.f10988b) : null);
                    sb.append(") ");
                    sb.append(n60Var != null ? n60Var.f10990d : null);
                    String string = sb.toString();
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, string, null);
                } else {
                    pd1 pd1Var = this.f16910b;
                    if (pd1Var.f13350w == null && (locationM9177b = ((qa1) pd1Var.f13344b).m9177b(c35Var)) != null) {
                        pd1.m8830a(this.f16910b, locationM9177b);
                    }
                    pd1 pd1Var2 = (pd1) this.f16909a.f1638a;
                    pd1 pd1Var3 = this.f16910b;
                    pd1Var2.f13349v = new pd1.C2656d(pd1Var3.f13343a, (pd1) this.f16909a.f1638a, ge1Var.f5820a, pd1Var3.f13344b);
                    ((pd1) this.f16909a.f1638a).f13348f = ge1Var;
                    this.f16911c.f19827a = z2;
                }
                return Unit.INSTANCE;
            }
            C2826t9 c2826t13 = (C2826t9) c0519ce.next();
            Object obj3 = c1478ge2.get(c2826t13);
            boolean z3 = map.get(c2826t13) != null ? z : false;
            c1478ge3.put(c2826t13, Boolean.valueOf(z3));
            C1478ge c1478ge7 = c1478ge4;
            Class<?>[] clsArr3 = clsArr;
            w45 w45Var = new w45(c2826t13, z3);
            arrayList3.add(w45Var);
            gk5 gk5Var2 = c2826t13.f15952a;
            lh0.m7228k(gk5Var2);
            C2826t9 c2826t14 = c2826t11;
            kz0 kz0Var3 = kz0Var;
            looper = looper;
            c1478ge4 = c1478ge7;
            Map map2 = map;
            kz0Var = kz0Var3;
            C1478ge c1478ge8 = c1478ge3;
            ArrayList arrayList5 = arrayList2;
            z = true;
            od1 od1VarMo4223b = gk5Var2.mo4223b(context, looper, kz0Var, obj3, w45Var, w45Var);
            c1478ge4.put(c2826t13.f15953b, od1VarMo4223b);
            od1 od1Var = od1VarMo4223b;
            od1Var.getClass();
            if (!(od1Var instanceof l55)) {
                c2826t11 = c2826t14;
            } else {
                if (c2826t14 != null) {
                    String str2 = c2826t13.f15954c;
                    String str3 = c2826t14.f15954c;
                    C0522cg.m1953m(n32.m7636l(new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(str3).length()), str2, " cannot be used with ", str3));
                    return clsArr3;
                }
                c2826t11 = c2826t13;
            }
            c1478ge3 = c1478ge8;
            map = map2;
            arrayList2 = arrayList5;
            clsArr = clsArr3;
        }
    }
}
