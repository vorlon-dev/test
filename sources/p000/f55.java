package p000;

import android.os.Parcel;
import android.util.Log;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.measurement.internal.C0538b;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f55 implements gn3, ic5, cc5, pb5, Continuation, OnCompleteListener, OnSuccessListener, gs5, hg6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4840a;

    /* JADX INFO: renamed from: b */
    public Object f4841b;

    public f55(EnumMap enumMap) {
        this.f4840a = 6;
        EnumMap enumMap2 = new EnumMap(tv5.class);
        this.f4841b = enumMap2;
        enumMap2.putAll(enumMap);
    }

    /* JADX INFO: renamed from: e */
    public static f55 m3549e() {
        Pattern patternCompile = Pattern.compile("[.-]");
        a26 a26Var = new a26(patternCompile);
        Matcher matcher = patternCompile.matcher("");
        matcher.getClass();
        if (matcher.matches()) {
            C0522cg.m1952l(gk5.m4200O("The pattern may not match the empty string: %s", a26Var));
            return null;
        }
        f55 f55Var = new f55(17);
        f55Var.f4841b = a26Var;
        return new f55(f55Var, 16);
    }

    /* JADX INFO: renamed from: f */
    public static f55 m3550f(char c) {
        os5 os5Var = new os5(c);
        l95 l95Var = new l95();
        l95Var.f9750b = os5Var;
        return new f55(l95Var, 16);
    }

    @Override // p000.hg6
    /* JADX INFO: renamed from: a */
    public Iterator mo3551a(f55 f55Var, CharSequence charSequence) {
        return new yc6(f55Var, charSequence, new nm3(((a26) this.f4841b).f48e.matcher(charSequence), 1), 0);
    }

    @Override // p000.gn3
    public void accept(Object obj, Object obj2) {
        switch (this.f4840a) {
            case 0:
                fc1 fc1Var = (fc1) this.f4841b;
                d55 d55Var = new d55(2, (TaskCompletionSource) obj2);
                c55 c55Var = (c55) ((h55) obj).m11717m();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(c55Var.f9617c);
                int i = k55.f8962a;
                parcelObtain.writeStrongBinder(d55Var);
                k55.m6689c(parcelObtain, fc1Var);
                c55Var.m7050u(parcelObtain, 3);
                break;
            default:
                int i2 = tw5.f16537l;
                kw5 kw5Var = new kw5((TaskCompletionSource) obj2);
                fx5 fx5Var = (fx5) ((gx5) obj).m11717m();
                byte[] bArrM8008a = ((dz5) this.f4841b).m8008a();
                Parcel parcelM7045S = fx5Var.m7045S();
                zk5.m12013c(parcelM7045S, kw5Var);
                parcelM7045S.writeByteArray(bArrM8008a);
                fx5Var.m7046T(parcelM7045S, 31);
                break;
        }
    }

    @Override // p000.gs5
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo3552b(String str, int i, Throwable th, byte[] bArr, Map map) {
        ((C0538b) this.f4841b).m2062B(str, i, th, bArr, map);
    }

    @Override // p000.cc5
    /* JADX INFO: renamed from: c */
    public void mo1920c(za3 za3Var) {
        za3Var.onVerificationFailed(za5.m11906a((Status) this.f4841b));
    }

    /* JADX INFO: renamed from: d */
    public List m3553d(String str) {
        str.getClass();
        Iterator itMo3551a = ((hg6) this.f4841b).mo3551a(this, str);
        ArrayList arrayList = new ArrayList();
        while (true) {
            yc6 yc6Var = (yc6) itMo3551a;
            if (!yc6Var.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) yc6Var.next());
        }
    }

    /* JADX INFO: renamed from: g */
    public t16 m3554g(String str, boolean z) {
        return new t16(str, (a70) this.f4841b, z);
    }

    /* JADX INFO: renamed from: h */
    public boolean m3555h() {
        cs5 cs5Var = ((gu5) this.f4841b).f6170f;
        gu5.m4323m(cs5Var);
        return Log.isLoggable(cs5Var.m2786Y(), 3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    /* JADX INFO: renamed from: i */
    public void m3556i(tv5 tv5Var, int i) {
        sh5 sh5Var;
        if (i == -30) {
            sh5Var = sh5.TCF;
        } else if (i == -20) {
            sh5Var = sh5.API;
        } else if (i == -10) {
            sh5Var = sh5.MANIFEST;
        } else if (i != 0) {
            sh5Var = i != 30 ? sh5.UNSET : sh5.INITIALIZATION;
        } else {
            sh5Var = sh5.API;
        }
        ((EnumMap) this.f4841b).put(tv5Var, sh5Var);
    }

    /* JADX INFO: renamed from: j */
    public void m3557j(tv5 tv5Var, sh5 sh5Var) {
        ((EnumMap) this.f4841b).put(tv5Var, sh5Var);
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public void mo224m(pb5 pb5Var) {
        switch (this.f4840a) {
            case 1:
                ((tc5) this.f4841b).zzb(((wf5) pb5Var).f18294a);
                break;
            default:
                ((ic5) this.f4841b).mo224m((ue5) pb5Var);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public /* synthetic */ void onComplete(Task task) {
        switch (this.f4840a) {
            case 9:
                ((CountDownLatch) this.f4841b).countDown();
                break;
            default:
                jx5 jx5Var = (jx5) this.f4841b;
                if (task.isCanceled()) {
                    jx5Var.cancel(false);
                } else if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    if (exception == null) {
                        a73.m192c();
                    } else {
                        jx5Var.m10224m(exception);
                    }
                } else {
                    jx5Var.m10223l(task.getResult());
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((TaskCompletionSource) this.f4841b).setResult(new mx5((String) obj, null, null));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f4840a) {
            case 5:
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    lh0.m7228k(exception);
                    return Tasks.forException(exception);
                }
                String str = ((hc1) task.getResult()).f6497a;
                i95 i95Var = ((ld5) this.f4841b).f9841a;
                lh0.m7225h(str);
                pi5 pi5Var = new pi5();
                pi5Var.f13473a = str;
                pi5Var.f13477e = i95Var;
                return Tasks.forResult(pi5Var);
            default:
                AbstractC3062yw abstractC3062yw = (AbstractC3062yw) this.f4841b;
                if (task.isSuccessful()) {
                    return abstractC3062yw.mo1316C((String) task.getResult());
                }
                Exception exception2 = task.getException();
                lh0.m7228k(exception2);
                Log.e("RecaptchaCallWrapper", "Failed to get Recaptcha token, error - " + exception2.getMessage() + "\n\n Failing open with a fake token.");
                return abstractC3062yw.mo1316C("NO_RECAPTCHA");
        }
    }

    public String toString() {
        switch (this.f4840a) {
            case 6:
                StringBuilder sb = new StringBuilder(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                for (tv5 tv5Var : tv5.values()) {
                    sh5 sh5Var = (sh5) ((EnumMap) this.f4841b).get(tv5Var);
                    if (sh5Var == null) {
                        sh5Var = sh5.UNSET;
                    }
                    sb.append(sh5Var.f15470a);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // p000.pb5
    public pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f4841b = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("authorizedDomains");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    ((ArrayList) this.f4841b).add(jSONArrayOptJSONArray.getString(i));
                }
            }
            return this;
        } catch (JSONException e) {
            throw tx3.m10173K(e, "f55", str);
        }
    }

    public /* synthetic */ f55(int i, Object obj, Object obj2) {
        this.f4840a = i;
        this.f4841b = obj2;
    }

    public /* synthetic */ f55(Object obj, int i) {
        this.f4840a = i;
        this.f4841b = obj;
    }

    public f55() {
        this.f4840a = 6;
        this.f4841b = new EnumMap(tv5.class);
    }

    public f55(m75 m75Var, tc5 tc5Var) {
        this.f4840a = 1;
        this.f4841b = tc5Var;
        Objects.requireNonNull(m75Var);
    }

    public /* synthetic */ f55(int i) {
        this.f4840a = i;
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public void mo12158zza(String str) {
        switch (this.f4840a) {
            case 1:
                ((tc5) this.f4841b).mo7394a(g36.m4036w(str));
                break;
            default:
                ((ic5) this.f4841b).mo12158zza(str);
                break;
        }
    }
}
