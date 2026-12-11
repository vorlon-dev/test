package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p008j$.util.DesugarTimeZone;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class at1 implements pl1 {
    public static final C0445a Companion = new C0445a(null);

    /* JADX INFO: renamed from: a */
    public final String f1080a;

    /* JADX INFO: renamed from: b */
    public final Map f1081b;

    /* JADX INFO: renamed from: c */
    public final List f1082c;

    /* JADX INFO: renamed from: d */
    public final Set f1083d;

    /* JADX INFO: renamed from: e */
    public final rt1 f1084e;

    /* JADX INFO: renamed from: f */
    public double f1085f;

    /* JADX INFO: renamed from: g */
    public boolean f1086g;

    /* JADX INFO: renamed from: h */
    public boolean f1087h;

    /* JADX INFO: renamed from: i */
    public boolean f1088i;

    /* JADX INFO: renamed from: j */
    public final Date f1089j;

    /* JADX INFO: renamed from: k */
    public final boolean f1090k;

    /* JADX INFO: renamed from: l */
    public final boolean f1091l;

    /* JADX WARN: Illegal instructions before constructor call */
    public at1(JSONObject jSONObject, mp1 mp1Var) throws JSONException {
        jSONObject.getClass();
        mp1Var.getClass();
        String string = jSONObject.getString(TtmlNode.ATTR_ID);
        string.getClass();
        this(string, mp1Var);
        JSONObject jSONObject2 = jSONObject.getJSONObject("variants");
        jSONObject2.getClass();
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
            HashMap map2 = new HashMap();
            Iterator<String> itKeys2 = jSONObject3.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                next2.getClass();
                String string2 = jSONObject3.getString(next2);
                string2.getClass();
                map2.put(next2, string2);
            }
            next.getClass();
            map.put(next, map2);
        }
        this.f1081b = map;
        JSONArray jSONArray = jSONObject.getJSONArray("triggers");
        jSONArray.getClass();
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i);
            ArrayList arrayList2 = new ArrayList();
            int length2 = jSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                jSONObject4.getClass();
                arrayList2.add(new gl4(jSONObject4));
            }
            arrayList.add(arrayList2);
        }
        this.f1082c = arrayList;
        Date date = null;
        try {
            String string3 = jSONObject.getString("end_time");
            string3.getClass();
            if (!string3.equals("null")) {
                try {
                    hh0.f6607a.getClass();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                    simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                    date = simpleDateFormat.parse(string3);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }
        } catch (JSONException unused) {
        }
        this.f1089j = date;
        if (jSONObject.has("has_liquid")) {
            this.f1091l = jSONObject.getBoolean("has_liquid");
        }
        if (jSONObject.has("redisplay")) {
            JSONObject jSONObject5 = jSONObject.getJSONObject("redisplay");
            jSONObject5.getClass();
            this.f1084e = new rt1(jSONObject5, mp1Var);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !at1.class.equals(obj.getClass())) {
            return false;
        }
        return nz1.m7903b(this.f1080a, ((at1) obj).f1080a);
    }

    public final int hashCode() {
        return this.f1080a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OSInAppMessage{messageId='");
        sb.append(this.f1080a);
        sb.append("', variants=");
        sb.append(this.f1081b);
        sb.append(", triggers=");
        sb.append(this.f1082c);
        sb.append(", clickedClickIds=");
        sb.append(this.f1083d);
        sb.append(", redisplayStats=");
        sb.append(this.f1084e);
        sb.append(", displayDuration=");
        sb.append(this.f1085f);
        sb.append(", displayedInSession=");
        sb.append(this.f1086g);
        sb.append(", triggerChanged=");
        sb.append(this.f1087h);
        sb.append(", actionTaken=");
        sb.append(this.f1088i);
        sb.append(", isPreview=");
        sb.append(this.f1090k);
        sb.append(", endTime=");
        sb.append(this.f1089j);
        sb.append(", hasLiquid=");
        return n32.m7637m(sb, this.f1091l, '}');
    }

    /* JADX INFO: renamed from: at1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0445a {
        public /* synthetic */ C0445a(si0 si0Var) {
            this();
        }

        private C0445a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public at1(boolean z, mp1 mp1Var) {
        this("", mp1Var);
        mp1Var.getClass();
        this.f1090k = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public at1(String str, Set<String> set, boolean z, rt1 rt1Var, mp1 mp1Var) {
        this(str, mp1Var);
        str.getClass();
        set.getClass();
        rt1Var.getClass();
        mp1Var.getClass();
        this.f1083d = new LinkedHashSet(set);
        this.f1086g = z;
        this.f1084e = rt1Var;
    }

    public at1(String str, mp1 mp1Var) {
        str.getClass();
        mp1Var.getClass();
        this.f1080a = str;
        this.f1081b = nr0.f11321a;
        this.f1082c = mr0.f10746a;
        this.f1083d = new LinkedHashSet();
        this.f1084e = new rt1(mp1Var);
    }
}
