package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class tp4 implements yp1, ep1 {

    /* JADX INFO: renamed from: a */
    public final kp1 f16325a;

    /* JADX INFO: renamed from: b */
    public final mq1 f16326b;

    /* JADX INFO: renamed from: c */
    public final xg3 f16327c;

    /* JADX INFO: renamed from: d */
    public final nk1 f16328d;

    /* JADX INFO: renamed from: e */
    public final zl1 f16329e;

    /* JADX INFO: renamed from: f */
    public final qt0 f16330f;

    public tp4(kp1 kp1Var, mq1 mq1Var, xg3 xg3Var, nk1 nk1Var, zl1 zl1Var) {
        kp1Var.getClass();
        mq1Var.getClass();
        xg3Var.getClass();
        nk1Var.getClass();
        zl1Var.getClass();
        this.f16325a = kp1Var;
        this.f16326b = mq1Var;
        this.f16327c = xg3Var;
        this.f16328d = nk1Var;
        this.f16329e = zl1Var;
        this.f16330f = new qt0();
        mq1Var.f17448b.mo237d(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m10099a(Map map) {
        map.getClass();
        qd2.m9187b(gc2.DEBUG, "addAliases(aliases: " + map);
        if (im4.m4994m("addAliases", map, false)) {
            return;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (nz1.m7903b(((Map.Entry) it.next()).getKey(), "onesignal_id")) {
                qd2.m9187b(gc2.ERROR, "Cannot add 'onesignal_id' alias");
                return;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            ((lq1) this.f16326b.m10556a()).put(entry.getKey(), entry.getValue());
        }
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: b */
    public final void mo3433b(gm2 gm2Var, String str) {
        gm2Var.getClass();
        str.getClass();
        if (gm2Var.f6023c.equals("onesignal_id")) {
            String strValueOf = String.valueOf(gm2Var.f6025e);
            String externalId = ((lq1) this.f16326b.m10556a()).getExternalId();
            if (externalId == null) {
                externalId = "";
            }
            this.f16330f.m9398a(new sp4(new xp4(strValueOf, externalId)));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10100c(Map map) {
        map.getClass();
        qd2.m9187b(gc2.DEBUG, "setTags(tags: " + map + ')');
        if (im4.m4994m("addTags", map, true)) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            ((wg3) this.f16327c.m10556a()).getTags().put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: d */
    public final po1 m10101d() {
        return ((a94) this.f16325a).f169e.m10336a();
    }

    /* JADX INFO: renamed from: e */
    public final void m10102e(Collection collection) {
        collection.getClass();
        qd2.m9187b(gc2.DEBUG, "removeAliases(labels: " + collection + ')');
        if (im4.m4998q("removeAliases: label", collection)) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (nz1.m7903b((String) it.next(), "onesignal_id")) {
                qd2.m9187b(gc2.ERROR, "Cannot remove 'onesignal_id' alias");
                return;
            }
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            ((lq1) this.f16326b.m10556a()).remove((String) it2.next());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m10103f(Collection collection) {
        collection.getClass();
        qd2.m9187b(gc2.DEBUG, "removeTags(keys: " + collection + ')');
        if (im4.m4998q("removeTags: key", collection)) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((wg3) this.f16327c.m10556a()).getTags().remove((String) it.next());
        }
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: p */
    public final void mo3434p(fm2 fm2Var, String str) {
        ((lq1) fm2Var).getClass();
        str.getClass();
    }
}
