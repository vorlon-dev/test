package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ow1 implements wl1, ap1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f12972a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f12973b;

    public ow1(cp1 cp1Var, ck1 ck1Var, g60 g60Var, lo1 lo1Var, mp1 mp1Var) {
        cp1Var.getClass();
        ck1Var.getClass();
        g60Var.getClass();
        lo1Var.getClass();
        mp1Var.getClass();
        this.f12972a = ck1Var;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f12973b = concurrentHashMap;
        nw1 nw1Var = new nw1(lo1Var, g60Var);
        mw1.f10844a.getClass();
        concurrentHashMap.put(mw1.f10845b, new tt1(nw1Var, mp1Var));
        concurrentHashMap.put(mw1.f10846c, new m03(nw1Var, mp1Var));
        ((kz3) cp1Var).mo237d(this);
        Collection collectionValues = concurrentHashMap.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((AbstractC1548hx) it.next()).mo4741j();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8706a(EnumC2913vc enumC2913vc, String str) {
        boolean zM8712i;
        jw1 jw1VarM4735d;
        qd2 qd2Var = qd2.f14085a;
        gc2 gc2Var = gc2.DEBUG;
        qd2.m9188c(gc2Var, "InfluenceManager.attemptSessionUpgrade(entryAction: " + enumC2913vc + ", directId: " + str + ')', null);
        enumC2913vc.getClass();
        AbstractC1548hx abstractC1548hxM8710g = enumC2913vc == EnumC2913vc.NOTIFICATION_CLICK ? m8710g() : null;
        ArrayList<AbstractC1548hx> arrayListM8707b = m8707b(enumC2913vc);
        ArrayList arrayList = new ArrayList();
        if (abstractC1548hxM8710g != null) {
            jw1VarM4735d = abstractC1548hxM8710g.m4735d();
            qw1 qw1Var = qw1.DIRECT;
            if (str == null) {
                str = abstractC1548hxM8710g.f6839d;
            }
            zM8712i = m8712i(abstractC1548hxM8710g, qw1Var, str, null);
        } else {
            zM8712i = false;
            jw1VarM4735d = null;
        }
        if (zM8712i) {
            qd2.m9188c(gc2Var, "InfluenceManager.attemptSessionUpgrade: channel updated, search for ending direct influences on channels: " + arrayListM8707b, null);
            jw1VarM4735d.getClass();
            arrayList.add(jw1VarM4735d);
            for (AbstractC1548hx abstractC1548hx : arrayListM8707b) {
                qw1 qw1Var2 = abstractC1548hx.f6837b;
                if (qw1Var2 != null && qw1Var2 == qw1.DIRECT) {
                    arrayList.add(abstractC1548hx.m4735d());
                    abstractC1548hx.m4742k();
                }
            }
        }
        qd2.m9188c(gc2.DEBUG, "InfluenceManager.attemptSessionUpgrade: try UNATTRIBUTED to INDIRECT upgrade", null);
        for (AbstractC1548hx abstractC1548hx2 : arrayListM8707b) {
            qw1 qw1Var3 = abstractC1548hx2.f6837b;
            if (qw1Var3 != null && qw1Var3 == qw1.UNATTRIBUTED) {
                JSONArray jSONArrayM4740i = abstractC1548hx2.m4740i();
                if (jSONArrayM4740i.length() > 0 && enumC2913vc != EnumC2913vc.APP_CLOSE) {
                    jw1 jw1VarM4735d2 = abstractC1548hx2.m4735d();
                    if (m8712i(abstractC1548hx2, qw1.INDIRECT, null, jSONArrayM4740i)) {
                        arrayList.add(jw1VarM4735d2);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("InfluenceManager.attemptSessionUpgrade: Trackers after update attempt: ");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(m8710g());
        arrayList2.add(m8708c());
        sb.append(arrayList2);
        qd2.m9188c(gc2.DEBUG, sb.toString(), null);
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m8707b(EnumC2913vc enumC2913vc) {
        ArrayList arrayList = new ArrayList();
        enumC2913vc.getClass();
        if (enumC2913vc == EnumC2913vc.APP_CLOSE) {
            return arrayList;
        }
        AbstractC1548hx abstractC1548hxM8710g = enumC2913vc == EnumC2913vc.APP_OPEN ? m8710g() : null;
        if (abstractC1548hxM8710g != null) {
            arrayList.add(abstractC1548hxM8710g);
        }
        arrayList.add(m8708c());
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1548hx m8708c() {
        mw1.f10844a.getClass();
        Object obj = this.f12973b.get(mw1.f10845b);
        obj.getClass();
        return (AbstractC1548hx) obj;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m8709d() {
        Collection collectionValues = this.f12973b.values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList(j10.m6215t0(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC1548hx) it.next()).m4735d());
        }
        return arrayList;
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: f */
    public final void mo239f() {
        m8706a(((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f12972a).f3045d, null);
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC1548hx m8710g() {
        mw1.f10844a.getClass();
        Object obj = this.f12973b.get(mw1.f10846c);
        obj.getClass();
        return (AbstractC1548hx) obj;
    }

    /* JADX INFO: renamed from: h */
    public final void m8711h(String str) {
        str.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InfluenceManager.onDirectInfluenceFromIAM(messageId: " + str + ')', null);
        m8712i(m8708c(), qw1.DIRECT, str, null);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m8712i(AbstractC1548hx abstractC1548hx, qw1 qw1Var, String str, JSONArray jSONArray) throws IOException {
        JSONArray jSONArray2;
        int i;
        String str2;
        qw1 qw1Var2 = abstractC1548hx.f6837b;
        if (qw1Var == qw1Var2 && (qw1Var2 == null || qw1Var2 != qw1.DIRECT || (str2 = abstractC1548hx.f6839d) == null || str2.equals(str))) {
            if (qw1Var2 != null && qw1Var2 == qw1.INDIRECT && (jSONArray2 = abstractC1548hx.f6838c) != null && jSONArray2.length() > 0) {
                z02 z02Var = z02.f20195a;
                JSONArray jSONArray3 = abstractC1548hx.f6838c;
                z02Var.getClass();
                if (jSONArray3 != null || jSONArray != null) {
                    if (jSONArray3 != null && jSONArray != null && jSONArray3.length() == jSONArray.length()) {
                        try {
                            int length = jSONArray3.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                int length2 = jSONArray.length();
                                while (true) {
                                    if (i < length2) {
                                        Object obj = jSONArray3.get(i2);
                                        obj.getClass();
                                        Object objM11856f = z02.m11856f(obj);
                                        Object obj2 = jSONArray.get(i);
                                        obj2.getClass();
                                        i = objM11856f.equals(z02.m11856f(obj2)) ? 0 : i + 1;
                                    }
                                }
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            return false;
        }
        String strM8760D0 = p74.m8760D0("\n            ChannelTracker changed: " + abstractC1548hx.mo4736e() + "\n            from:\n            influenceType: " + abstractC1548hx.f6837b + ", directNotificationId: " + abstractC1548hx.f6839d + ", indirectNotificationIds: " + abstractC1548hx.f6838c + "\n            to:\n            influenceType: " + qw1Var + ", directNotificationId: " + str + ", indirectNotificationIds: " + jSONArray + "\n            ");
        qd2 qd2Var = qd2.f14085a;
        gc2 gc2Var = gc2.DEBUG;
        qd2.m9188c(gc2Var, strM8760D0, null);
        abstractC1548hx.f6837b = qw1Var;
        abstractC1548hx.f6839d = str;
        abstractC1548hx.f6838c = jSONArray;
        abstractC1548hx.mo4732a();
        StringBuilder sb = new StringBuilder("InfluenceManager.setSessionTracker: Trackers changed to: ");
        ArrayList arrayList = new ArrayList();
        arrayList.add(m8710g());
        arrayList.add(m8708c());
        sb.append(arrayList);
        qd2.m9188c(gc2Var, sb.toString(), null);
        return true;
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: m */
    public final void mo243m() {
        EnumC2913vc enumC2913vc = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f12972a).f3045d;
        ArrayList<AbstractC1548hx> arrayListM8707b = m8707b(enumC2913vc);
        ArrayList arrayList = new ArrayList();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InfluenceManager.restartSessionIfNeeded(entryAction: " + enumC2913vc + "):\n channelTrackers: " + arrayListM8707b, null);
        for (AbstractC1548hx abstractC1548hx : arrayListM8707b) {
            JSONArray jSONArrayM4740i = abstractC1548hx.m4740i();
            qd2.m9188c(gc2.DEBUG, "InfluenceManager.restartSessionIfNeeded: lastIds: " + jSONArrayM4740i, null);
            jw1 jw1VarM4735d = abstractC1548hx.m4735d();
            if (jSONArrayM4740i.length() > 0 ? m8712i(abstractC1548hx, qw1.INDIRECT, null, jSONArrayM4740i) : m8712i(abstractC1548hx, qw1.UNATTRIBUTED, null, null)) {
                arrayList.add(jw1VarM4735d);
            }
        }
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: e */
    public final void mo238e(long j) {
    }
}
