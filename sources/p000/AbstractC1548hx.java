package p000;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: hx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1548hx {

    /* JADX INFO: renamed from: a */
    public final nw1 f6836a;

    /* JADX INFO: renamed from: b */
    public qw1 f6837b;

    /* JADX INFO: renamed from: c */
    public JSONArray f6838c;

    /* JADX INFO: renamed from: d */
    public String f6839d;

    public AbstractC1548hx(nw1 nw1Var, mp1 mp1Var) {
        nw1Var.getClass();
        mp1Var.getClass();
        this.f6836a = nw1Var;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo4732a();

    /* JADX INFO: renamed from: b */
    public abstract int mo4733b();

    /* JADX INFO: renamed from: c */
    public abstract kw1 mo4734c();

    /* JADX INFO: renamed from: d */
    public final jw1 m4735d() {
        g60 g60Var = this.f6836a.f11424b;
        kw1 kw1VarMo4734c = mo4734c();
        qw1 qw1Var = qw1.DISABLED;
        jw1 jw1Var = new jw1(kw1VarMo4734c, qw1Var, null);
        if (this.f6837b == null) {
            mo4741j();
        }
        qw1 qw1Var2 = this.f6837b;
        if (qw1Var2 != null) {
            qw1Var = qw1Var2;
        }
        qw1Var.getClass();
        qw1 qw1Var3 = qw1.DIRECT;
        if (qw1Var != qw1Var3) {
            qw1 qw1Var4 = qw1.INDIRECT;
            if (qw1Var == qw1Var4) {
                if (((e60) g60Var.m10556a()).getInfluenceParams().isIndirectEnabled()) {
                    jw1Var.f8752c = this.f6838c;
                    qw1Var4.getClass();
                    jw1Var.f8750a = qw1Var4;
                    return jw1Var;
                }
            } else if (((e60) g60Var.m10556a()).getInfluenceParams().isUnattributedEnabled()) {
                qw1 qw1Var5 = qw1.UNATTRIBUTED;
                qw1Var5.getClass();
                jw1Var.f8750a = qw1Var5;
            }
        } else if (((e60) g60Var.m10556a()).getInfluenceParams().isDirectEnabled()) {
            jw1Var.f8752c = new JSONArray().put(this.f6839d);
            qw1Var3.getClass();
            jw1Var.f8750a = qw1Var3;
            return jw1Var;
        }
        return jw1Var;
    }

    /* JADX INFO: renamed from: e */
    public abstract String mo4736e();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        AbstractC1548hx abstractC1548hx = (AbstractC1548hx) obj;
        return this.f6837b == abstractC1548hx.f6837b && abstractC1548hx.mo4736e().equals(mo4736e());
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo4737f();

    /* JADX INFO: renamed from: g */
    public abstract JSONArray mo4738g();

    /* JADX INFO: renamed from: h */
    public abstract JSONArray mo4739h(String str);

    public final int hashCode() {
        qw1 qw1Var = this.f6837b;
        return mo4736e().hashCode() + ((qw1Var != null ? qw1Var.hashCode() : 0) * 31);
    }

    /* JADX INFO: renamed from: i */
    public final JSONArray m4740i() {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONArray jSONArrayMo4738g = mo4738g();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "ChannelTracker.getLastReceivedIds: lastChannelObjectReceived: " + jSONArrayMo4738g, null);
            long jMo4737f = ((long) (mo4737f() * 60)) * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            int length = jSONArrayMo4738g.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArrayMo4738g.getJSONObject(i);
                if (jCurrentTimeMillis - jSONObject.getLong("time") <= jMo4737f) {
                    jSONArray.put(jSONObject.getString(mo4736e()));
                }
            }
            return jSONArray;
        } catch (JSONException e) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "ChannelTracker.getLastReceivedIds: Generating tracker getLastReceivedIds JSONObject ", e);
            return jSONArray;
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo4741j();

    /* JADX INFO: renamed from: k */
    public final void m4742k() {
        this.f6839d = null;
        JSONArray jSONArrayM4740i = m4740i();
        this.f6838c = jSONArrayM4740i;
        this.f6837b = jSONArrayM4740i.length() > 0 ? qw1.INDIRECT : qw1.UNATTRIBUTED;
        mo4732a();
        String str = "ChannelTracker.resetAndInitInfluence: " + mo4736e() + " finish with influenceType: " + this.f6837b;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo4743l(JSONArray jSONArray);

    /* JADX INFO: renamed from: m */
    public final void m4744m(String str) {
        StringBuilder sbM7642r = n32.m7642r("ChannelTracker.saveLastId(id: ", str, "): idTag=");
        sbM7642r.append(mo4736e());
        String string = sbM7642r.toString();
        qd2 qd2Var = qd2.f14085a;
        gc2 gc2Var = gc2.DEBUG;
        qd2.m9188c(gc2Var, string, null);
        if (str == null || str.length() == 0) {
            return;
        }
        JSONArray jSONArrayMo4739h = mo4739h(str);
        qd2.m9188c(gc2Var, "ChannelTracker.saveLastId: for " + mo4736e() + " saveLastId with lastChannelObjectsReceived: " + jSONArrayMo4739h, null);
        try {
            jSONArrayMo4739h.put(new JSONObject().put(mo4736e(), str).put("time", System.currentTimeMillis()));
            if (jSONArrayMo4739h.length() > mo4733b()) {
                JSONArray jSONArray = new JSONArray();
                int length = jSONArrayMo4739h.length();
                for (int length2 = jSONArrayMo4739h.length() - mo4733b(); length2 < length; length2++) {
                    try {
                        jSONArray.put(jSONArrayMo4739h.get(length2));
                    } catch (JSONException e) {
                        qd2.m9188c(gc2.ERROR, "ChannelTracker.saveLastId: Generating tracker lastChannelObjectsReceived get JSONObject ", e);
                    }
                }
                jSONArrayMo4739h = jSONArray;
            }
            qd2.m9188c(gc2.DEBUG, "ChannelTracker.saveLastId: for " + mo4736e() + " with channelObjectToSave: " + jSONArrayMo4739h, null);
            mo4743l(jSONArrayMo4739h);
        } catch (JSONException e2) {
            qd2.m9188c(gc2.ERROR, "ChannelTracker.saveLastId: Generating tracker newInfluenceId JSONObject ", e2);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChannelTracker{tag=");
        sb.append(mo4736e());
        sb.append(", influenceType=");
        sb.append(this.f6837b);
        sb.append(", indirectIds=");
        sb.append(this.f6838c);
        sb.append(", directId=");
        return ba0.m1379r(sb, this.f6839d, '}');
    }
}
