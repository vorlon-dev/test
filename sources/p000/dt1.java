package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.plugins.urllauncher.WebViewActivity;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dt1 {
    public static final C1330a Companion = new C1330a(null);

    /* JADX INFO: renamed from: a */
    public final String f3891a;

    /* JADX INFO: renamed from: b */
    public final String f3892b;

    /* JADX INFO: renamed from: c */
    public final bt1 f3893c;

    /* JADX INFO: renamed from: d */
    public final String f3894d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f3895e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f3896f;

    /* JADX INFO: renamed from: g */
    public final st1 f3897g;

    /* JADX INFO: renamed from: h */
    public boolean f3898h;

    /* JADX INFO: renamed from: i */
    public final boolean f3899i;

    public dt1(JSONObject jSONObject, sl1 sl1Var) throws JSONException {
        bt1 bt1Var;
        jSONObject.getClass();
        sl1Var.getClass();
        this.f3895e = new ArrayList();
        this.f3896f = new ArrayList();
        this.f3891a = jSONObject.optString(TtmlNode.ATTR_ID, null);
        this.f3892b = jSONObject.optString("name", null);
        this.f3894d = jSONObject.optString(WebViewActivity.URL_EXTRA, null);
        jSONObject.optString("pageId", null);
        bt1.C0493a c0493a = bt1.Companion;
        String strOptString = jSONObject.optString("url_target", null);
        c0493a.getClass();
        bt1[] bt1VarArrValues = bt1.values();
        int length = bt1VarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                bt1Var = null;
                break;
            }
            bt1Var = bt1VarArrValues[i];
            if (v74.m10599M0(bt1Var.text, strOptString, true)) {
                break;
            } else {
                i++;
            }
        }
        this.f3893c = bt1Var;
        if (bt1Var == null) {
            this.f3893c = bt1.IN_APP_WEBVIEW;
        }
        this.f3899i = jSONObject.optBoolean("close", true);
        if (jSONObject.has("outcomes")) {
            JSONArray jSONArray = jSONObject.getJSONArray("outcomes");
            int length2 = jSONArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                ArrayList arrayList = this.f3895e;
                Object obj = jSONArray.get(i2);
                obj.getClass();
                arrayList.add(new it1((JSONObject) obj));
            }
        }
        if (jSONObject.has("tags")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("tags");
            jSONObject2.getClass();
            this.f3897g = new st1(jSONObject2);
        }
        if (jSONObject.has("prompts")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("prompts");
            int length3 = jSONArray2.length();
            for (int i3 = 0; i3 < length3; i3++) {
                String string = jSONArray2.getString(i3);
                string.getClass();
                ot1 ot1Var = (ot1) sl1Var;
                nt1 qt1Var = string.equals("push") ? new qt1(ot1Var.f12901a) : string.equals("location") ? new ht1(ot1Var.f12902b) : null;
                if (qt1Var != null) {
                    this.f3896f.add(qt1Var);
                }
            }
        }
    }

    /* JADX INFO: renamed from: dt1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1330a {
        public /* synthetic */ C1330a(si0 si0Var) {
            this();
        }

        private C1330a() {
        }
    }
}
