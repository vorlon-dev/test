package p000;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zs1 {
    public static final C3106a Companion = new C3106a(null);

    /* JADX INFO: renamed from: a */
    public final mp1 f20718a;

    /* JADX INFO: renamed from: b */
    public final xg3 f20719b;

    public zs1(mp1 mp1Var, xg3 xg3Var) {
        mp1Var.getClass();
        xg3Var.getClass();
        this.f20718a = mp1Var;
        this.f20719b = xg3Var;
    }

    /* JADX INFO: renamed from: a */
    public final et1 m12039a(JSONObject jSONObject) {
        try {
            et1 et1Var = new et1(jSONObject);
            String str = et1Var.f4570a;
            if (str == null) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.INFO, "displayMessage:OnSuccess: No HTML retrieved from loadMessageContent", null);
                return null;
            }
            ch2 tags = ((wg3) this.f20719b.m10556a()).getTags();
            tags.getClass();
            String string = new JSONObject(tags).toString();
            string.getClass();
            et1Var.f4570a = str.concat(String.format("\n\n<script>\n    setPlayerTags(%s);\n</script>", Arrays.copyOf(new Object[]{string}, 1)));
            return et1Var;
        } catch (JSONException e) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Error attempting to hydrate InAppMessageContent: " + jSONObject, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: zs1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3106a {
        public /* synthetic */ C3106a(si0 si0Var) {
            this();
        }

        private C3106a() {
        }
    }
}
