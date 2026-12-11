package p000;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ou2 implements tm1 {

    /* JADX INFO: renamed from: A */
    public final String f12917A;

    /* JADX INFO: renamed from: a */
    public final pt4 f12918a;

    /* JADX INFO: renamed from: b */
    public final List f12919b;

    /* JADX INFO: renamed from: c */
    public int f12920c;

    /* JADX INFO: renamed from: d */
    public final String f12921d;

    /* JADX INFO: renamed from: e */
    public final String f12922e;

    /* JADX INFO: renamed from: f */
    public final String f12923f;

    /* JADX INFO: renamed from: g */
    public final String f12924g;

    /* JADX INFO: renamed from: h */
    public final String f12925h;

    /* JADX INFO: renamed from: i */
    public final JSONObject f12926i;

    /* JADX INFO: renamed from: j */
    public final String f12927j;

    /* JADX INFO: renamed from: k */
    public final String f12928k;

    /* JADX INFO: renamed from: l */
    public final String f12929l;

    /* JADX INFO: renamed from: m */
    public final String f12930m;

    /* JADX INFO: renamed from: n */
    public final String f12931n;

    /* JADX INFO: renamed from: o */
    public final String f12932o;

    /* JADX INFO: renamed from: p */
    public final String f12933p;

    /* JADX INFO: renamed from: q */
    public final int f12934q;

    /* JADX INFO: renamed from: r */
    public final String f12935r;

    /* JADX INFO: renamed from: s */
    public final String f12936s;

    /* JADX INFO: renamed from: t */
    public ArrayList f12937t;

    /* JADX INFO: renamed from: u */
    public final String f12938u;

    /* JADX INFO: renamed from: v */
    public final C3097zm f12939v;

    /* JADX INFO: renamed from: w */
    public final String f12940w;

    /* JADX INFO: renamed from: x */
    public final int f12941x;

    /* JADX INFO: renamed from: y */
    public final long f12942y;

    /* JADX INFO: renamed from: z */
    public final int f12943z;

    public ou2(List<ou2> list, JSONObject jSONObject, int i, mp1 mp1Var) {
        jSONObject.getClass();
        mp1Var.getClass();
        this.f12918a = new pt4();
        this.f12934q = 1;
        this.f12917A = "";
        try {
            mw2.f10847a.getClass();
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("custom"));
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jSONObject.has("google.ttl")) {
                this.f12942y = jSONObject.optLong("google.sent_time", jCurrentTimeMillis) / 1000;
                this.f12943z = jSONObject.optInt("google.ttl", 259200);
            } else if (jSONObject.has("hms.ttl")) {
                this.f12942y = jSONObject.optLong("hms.sent_time", jCurrentTimeMillis) / 1000;
                this.f12943z = jSONObject.optInt("hms.ttl", 259200);
            } else {
                this.f12942y = jCurrentTimeMillis / 1000;
                this.f12943z = 259200;
            }
            this.f12921d = gk5.m4190D(CmcdData.OBJECT_TYPE_INIT_SEGMENT, jSONObject2);
            this.f12923f = gk5.m4190D("ti", jSONObject2);
            this.f12922e = gk5.m4190D("tn", jSONObject2);
            String string = jSONObject.toString();
            string.getClass();
            this.f12917A = string;
            this.f12926i = gk5.m4188B(CmcdData.OBJECT_TYPE_AUDIO_ONLY, jSONObject2);
            this.f12931n = gk5.m4190D("u", jSONObject2);
            this.f12925h = gk5.m4190D("alert", jSONObject);
            this.f12924g = gk5.m4190D(LinkHeader.Parameters.Title, jSONObject);
            this.f12927j = gk5.m4190D("sicon", jSONObject);
            this.f12929l = gk5.m4190D("bicon", jSONObject);
            this.f12928k = gk5.m4190D("licon", jSONObject);
            this.f12932o = gk5.m4190D("sound", jSONObject);
            this.f12935r = gk5.m4190D("grp", jSONObject);
            this.f12936s = gk5.m4190D("grp_msg", jSONObject);
            this.f12930m = gk5.m4190D("bgac", jSONObject);
            this.f12933p = gk5.m4190D("ledc", jSONObject);
            String strM4190D = gk5.m4190D("vis", jSONObject);
            if (strM4190D != null) {
                this.f12934q = Integer.parseInt(strM4190D);
            }
            this.f12938u = gk5.m4190D("from", jSONObject);
            this.f12941x = jSONObject.optInt("pri", 0);
            String strM4190D2 = gk5.m4190D("collapse_key", jSONObject);
            if (!"do_not_collapse".equals(strM4190D2)) {
                this.f12940w = strM4190D2;
            }
            try {
                m8679a();
            } catch (Throwable th) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "Error assigning OSNotificationReceivedEvent.actionButtons values!", th);
            }
            try {
                String strM4190D3 = gk5.m4190D("bg_img", jSONObject);
                if (strM4190D3 != null) {
                    JSONObject jSONObject3 = new JSONObject(strM4190D3);
                    this.f12939v = new C3097zm(gk5.m4190D("img", jSONObject3), gk5.m4190D("tc", jSONObject3), gk5.m4190D("bc", jSONObject3));
                }
            } catch (Throwable th2) {
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "Error assigning OSNotificationReceivedEvent.backgroundImageLayout values!", th2);
            }
        } catch (Throwable th3) {
            qd2 qd2Var3 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Error assigning OSNotificationReceivedEvent payload values!", th3);
        }
        this.f12919b = list;
        this.f12920c = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m8679a() throws JSONException {
        JSONObject jSONObject = this.f12926i;
        if (jSONObject == null || !jSONObject.has("actionButtons")) {
            return;
        }
        jSONObject.getClass();
        JSONArray jSONArray = jSONObject.getJSONArray("actionButtons");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            jSONObject2.getClass();
            arrayList.add(new C2629a(gk5.m4190D(TtmlNode.ATTR_ID, jSONObject2), gk5.m4190D("text", jSONObject2), gk5.m4190D("icon", jSONObject2)));
        }
        this.f12937t = arrayList;
        jSONObject.getClass();
        jSONObject.remove("actionId");
        jSONObject.getClass();
        jSONObject.remove("actionButtons");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OSNotification{notificationExtender=null, groupedNotifications=");
        sb.append(this.f12919b);
        sb.append(", androidNotificationId=");
        sb.append(this.f12920c);
        sb.append(", notificationId='");
        sb.append(this.f12921d);
        sb.append("', templateName='");
        sb.append(this.f12922e);
        sb.append("', templateId='");
        sb.append(this.f12923f);
        sb.append("', title='");
        sb.append(this.f12924g);
        sb.append("', body='");
        sb.append(this.f12925h);
        sb.append("', additionalData=");
        sb.append(this.f12926i);
        sb.append(", smallIcon='");
        sb.append(this.f12927j);
        sb.append("', largeIcon='");
        sb.append(this.f12928k);
        sb.append("', bigPicture='");
        sb.append(this.f12929l);
        sb.append("', smallIconAccentColor='");
        sb.append(this.f12930m);
        sb.append("', launchURL='");
        sb.append(this.f12931n);
        sb.append("', sound='");
        sb.append(this.f12932o);
        sb.append("', ledColor='");
        sb.append(this.f12933p);
        sb.append("', lockScreenVisibility=");
        sb.append(this.f12934q);
        sb.append(", groupKey='");
        sb.append(this.f12935r);
        sb.append("', groupMessage='");
        sb.append(this.f12936s);
        sb.append("', actionButtons=");
        sb.append(this.f12937t);
        sb.append(", fromProjectNumber='");
        sb.append(this.f12938u);
        sb.append("', backgroundImageLayout=");
        sb.append(this.f12939v);
        sb.append(", collapseId='");
        sb.append(this.f12940w);
        sb.append("', priority=");
        sb.append(this.f12941x);
        sb.append(", rawPayload='");
        return vc4.m10665r(sb, this.f12917A, "'}");
    }

    /* JADX INFO: renamed from: ou2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2629a implements yj1 {

        /* JADX INFO: renamed from: a */
        public final String f12944a;

        /* JADX INFO: renamed from: b */
        public final String f12945b;

        /* JADX INFO: renamed from: c */
        public final String f12946c;

        public /* synthetic */ C2629a(String str, String str2, String str3, int i, si0 si0Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }

        public C2629a(String str, String str2, String str3) {
            this.f12944a = str;
            this.f12945b = str2;
            this.f12946c = str3;
        }

        public C2629a() {
            this(null, null, null, 7, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ou2(JSONObject jSONObject, mp1 mp1Var) {
        this(null, jSONObject, 0, mp1Var);
        jSONObject.getClass();
        mp1Var.getClass();
    }
}
