package p000;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tu2 implements xm1 {
    public static final C2848a Companion = new C2848a(null);

    /* JADX INFO: renamed from: a */
    public final dn1 f16502a;

    public tu2(dn1 dn1Var, mp1 mp1Var) {
        dn1Var.getClass();
        mp1Var.getClass();
        this.f16502a = dn1Var;
    }

    /* JADX INFO: renamed from: a */
    public final wm1 m10154a(Context context, Bundle bundle) {
        JSONObject jSONObject;
        String string;
        context.getClass();
        bundle.getClass();
        wm1 wm1Var = new wm1();
        xv2.f19215a.getClass();
        if (!xv2.m11417c(bundle)) {
            return wm1Var;
        }
        if (bundle.containsKey("o")) {
            try {
                JSONObject jSONObject2 = new JSONObject(bundle.getString("custom"));
                if (jSONObject2.has(CmcdData.OBJECT_TYPE_AUDIO_ONLY)) {
                    jSONObject = jSONObject2.getJSONObject(CmcdData.OBJECT_TYPE_AUDIO_ONLY);
                    jSONObject.getClass();
                } else {
                    jSONObject = new JSONObject();
                }
                JSONArray jSONArray = new JSONArray(bundle.getString("o"));
                bundle.remove("o");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    String string2 = jSONObject3.getString("n");
                    jSONObject3.remove("n");
                    if (jSONObject3.has(CmcdData.OBJECT_TYPE_INIT_SEGMENT)) {
                        string = jSONObject3.getString(CmcdData.OBJECT_TYPE_INIT_SEGMENT);
                        jSONObject3.remove(CmcdData.OBJECT_TYPE_INIT_SEGMENT);
                    } else {
                        string = string2;
                    }
                    jSONObject3.put(TtmlNode.ATTR_ID, string);
                    jSONObject3.put("text", string2);
                    if (jSONObject3.has(TtmlNode.TAG_P)) {
                        jSONObject3.put("icon", jSONObject3.getString(TtmlNode.TAG_P));
                        jSONObject3.remove(TtmlNode.TAG_P);
                    }
                }
                jSONObject.put("actionButtons", jSONArray);
                jSONObject.put("actionId", "__DEFAULT__");
                if (!jSONObject2.has(CmcdData.OBJECT_TYPE_AUDIO_ONLY)) {
                    jSONObject2.put(CmcdData.OBJECT_TYPE_AUDIO_ONLY, jSONObject);
                }
                bundle.putString("custom", jSONObject2.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        z02.f20195a.getClass();
        JSONObject jSONObjectM11851a = z02.m11851a(bundle);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        g03 g03Var = bundle.getBoolean("is_restoring", false) ? g03.SHADE_RESTORE : null;
        vy2 vy2Var = vy2.f17962a;
        String string3 = bundle.getString("pri", SessionDescription.SUPPORTED_SDP_VERSION);
        string3.getClass();
        Integer.parseInt(string3);
        vy2Var.getClass();
        xv2.f19215a.getClass();
        String strM11415a = xv2.m11415a(jSONObjectM11851a);
        int i2 = bundle.containsKey("android_notif_id") ? bundle.getInt("android_notif_id") : 0;
        strM11415a.getClass();
        ((NotificationGenerationWorkManager) this.f16502a).m2617a(context, strM11415a, i2, jSONObjectM11851a, jCurrentTimeMillis, g03Var);
        return wm1Var;
    }

    /* JADX INFO: renamed from: tu2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2848a {
        public /* synthetic */ C2848a(si0 si0Var) {
            this();
        }

        private C2848a() {
        }
    }
}
