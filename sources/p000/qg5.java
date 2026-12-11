package p000;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.C0619a;
import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qg5 implements mb5, OnFailureListener {

    /* JADX INFO: renamed from: a */
    public String f14141a;

    /* JADX INFO: renamed from: b */
    public boolean f14142b;

    /* JADX INFO: renamed from: c */
    public Object f14143c;

    /* JADX INFO: renamed from: d */
    public Object f14144d;

    /* JADX INFO: renamed from: e */
    public Object f14145e;

    /* JADX INFO: renamed from: f */
    public Object f14146f;

    /* JADX INFO: renamed from: v */
    public Object f14147v;

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f14146f;
        Log.e(CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Failed to get reCAPTCHA enterprise token: " + exc.getMessage() + "\n\n Using fallback methods.");
        if (((FirebaseAuth) this.f14143c).m2231u().m299o()) {
            ((C0619a) this.f14147v).m2244c((FirebaseAuth) this.f14143c, this.f14141a, (Activity) this.f14144d, this.f14142b, false, (km5) this.f14145e, taskCompletionSource);
        } else {
            taskCompletionSource.setResult(new mx5(null, null, null));
        }
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty((String) this.f14145e)) {
            jSONObject.put("sessionInfo", (String) this.f14143c);
            jSONObject.put("code", (String) this.f14144d);
        } else {
            jSONObject.put("phoneNumber", this.f14141a);
            jSONObject.put("temporaryProof", (String) this.f14145e);
        }
        String str = (String) this.f14146f;
        if (str != null) {
            jSONObject.put(Constants.ID_TOKEN, str);
        }
        if (!this.f14142b) {
            jSONObject.put("operation", 2);
        }
        String str2 = (String) this.f14147v;
        if (str2 != null) {
            jSONObject.put("tenantId", str2);
        }
        return jSONObject.toString();
    }
}
