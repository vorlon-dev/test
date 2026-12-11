package p000;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.C0619a;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugins.firebase.auth.Constants;
import java.io.File;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lb4 implements p63, ew0, InterfaceC2822t5, fw0, ic5, wd5, OnCompleteListener, Continuation, InterfaceC2870ue {

    /* JADX INFO: renamed from: f */
    public static final rg6 f9767f;

    /* JADX INFO: renamed from: v */
    public static final tg6 f9768v;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9769a;

    /* JADX INFO: renamed from: b */
    public Object f9770b;

    /* JADX INFO: renamed from: c */
    public Object f9771c;

    /* JADX INFO: renamed from: d */
    public Object f9772d;

    /* JADX INFO: renamed from: e */
    public Object f9773e;

    static {
        int i = 0;
        f9767f = new rg6(i);
        f9768v = new tg6(i);
    }

    public lb4(Typeface typeface, jl2 jl2Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.f9769a = 5;
        this.f9773e = typeface;
        this.f9770b = jl2Var;
        this.f9772d = new kl2(1024);
        int iM9836a = jl2Var.m9836a(6);
        if (iM9836a != 0) {
            int i5 = iM9836a + jl2Var.f15433a;
            i = ((ByteBuffer) jl2Var.f15436d).getInt(((ByteBuffer) jl2Var.f15436d).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.f9771c = new char[i * 2];
        int iM9836a2 = jl2Var.m9836a(6);
        if (iM9836a2 != 0) {
            int i6 = iM9836a2 + jl2Var.f15433a;
            i2 = ((ByteBuffer) jl2Var.f15436d).getInt(((ByteBuffer) jl2Var.f15436d).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            um4 um4Var = new um4(this, i7);
            il2 il2VarM10400b = um4Var.m10400b();
            int iM9836a3 = il2VarM10400b.m9836a(4);
            Character.toChars(iM9836a3 != 0 ? ((ByteBuffer) il2VarM10400b.f15436d).getInt(iM9836a3 + il2VarM10400b.f15433a) : 0, (char[]) this.f9771c, i7 * 2);
            il2 il2VarM10400b2 = um4Var.m10400b();
            int iM9836a4 = il2VarM10400b2.m9836a(16);
            if (iM9836a4 != 0) {
                int i8 = iM9836a4 + il2VarM10400b2.f15433a;
                i3 = ((ByteBuffer) il2VarM10400b2.f15436d).getInt(((ByteBuffer) il2VarM10400b2.f15436d).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                C0522cg.m1952l("invalid metadata codepoint length");
                throw null;
            }
            kl2 kl2Var = (kl2) this.f9772d;
            il2 il2VarM10400b3 = um4Var.m10400b();
            int iM9836a5 = il2VarM10400b3.m9836a(16);
            if (iM9836a5 != 0) {
                int i9 = iM9836a5 + il2VarM10400b3.f15433a;
                i4 = ((ByteBuffer) il2VarM10400b3.f15436d).getInt(((ByteBuffer) il2VarM10400b3.f15436d).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            kl2Var.m6856a(um4Var, 0, i4 - 1);
        }
    }

    /* JADX INFO: renamed from: A */
    public mi5 m7120A(String str) {
        HashMap map = (HashMap) this.f9772d;
        if (map.containsKey(str)) {
            return (mi5) map.get(str);
        }
        lb4 lb4Var = (lb4) this.f9770b;
        if (lb4Var != null) {
            return lb4Var.m7120A(str);
        }
        C0522cg.m1952l(ba0.m1374m(str, " is not defined"));
        return null;
    }

    @Override // p000.p63
    /* JADX INFO: renamed from: a */
    public void mo6461a(Object obj, String str) {
        this.f9771c = "sqlite_error";
        this.f9772d = str;
        this.f9773e = obj;
    }

    /* JADX INFO: renamed from: b */
    public ba4 m7121b(AbstractC2861u5 abstractC2861u5) {
        ArrayList arrayList = (ArrayList) this.f9772d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ba4 ba4Var = (ba4) arrayList.get(i);
            if (ba4Var != null && ba4Var.f1411b == abstractC2861u5) {
                return ba4Var;
            }
        }
        ba4 ba4Var2 = new ba4((Context) this.f9771c, abstractC2861u5);
        arrayList.add(ba4Var2);
        return ba4Var2;
    }

    @Override // p000.InterfaceC2822t5
    /* JADX INFO: renamed from: c */
    public boolean mo6986c(AbstractC2861u5 abstractC2861u5, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f9770b).onActionItemClicked(m7121b(abstractC2861u5), new vj2((Context) this.f9771c, (ga4) menuItem));
    }

    @Override // p000.InterfaceC2870ue
    public ListenableFuture call() {
        t86 t86Var = new t86((d86) this.f9770b, (u46) this.f9772d, (Executor) this.f9773e, 1);
        int i = ad6.f221a;
        return va1.m10629g((AbstractC2856u0) this.f9771c, new u46(4, fb6.m3591a(), t86Var), vm0.f17763a);
    }

    /* JADX INFO: renamed from: d */
    public jb4 m7122d(gx4 gx4Var) {
        String str = gx4Var.f6232a;
        int i = gx4Var.f6233b;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f9770b;
        fr3 fr3VarM3858o = fr3.m3858o(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        if (str == null) {
            fr3VarM3858o.mo3862N(1);
        } else {
            fr3VarM3858o.mo3859B(1, str);
        }
        fr3VarM3858o.mo3860G(2, i);
        workDatabase_Impl.m1615b();
        Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
        try {
            int iM11780i = AbstractC3062yw.m11780i("work_spec_id", cursorM1619k);
            int iM11780i2 = AbstractC3062yw.m11780i("generation", cursorM1619k);
            int iM11780i3 = AbstractC3062yw.m11780i("system_id", cursorM1619k);
            jb4 jb4Var = null;
            String string = null;
            if (cursorM1619k.moveToFirst()) {
                if (!cursorM1619k.isNull(iM11780i)) {
                    string = cursorM1619k.getString(iM11780i);
                }
                jb4Var = new jb4(string, cursorM1619k.getInt(iM11780i2), cursorM1619k.getInt(iM11780i3));
            }
            return jb4Var;
        } finally {
            cursorM1619k.close();
            fr3VarM3858o.m3866p();
        }
    }

    @Override // p000.InterfaceC2822t5
    /* JADX INFO: renamed from: e */
    public void mo6988e(AbstractC2861u5 abstractC2861u5) {
        ((ActionMode.Callback) this.f9770b).onDestroyActionMode(m7121b(abstractC2861u5));
    }

    @Override // p000.InterfaceC2822t5
    /* JADX INFO: renamed from: f */
    public boolean mo6989f(AbstractC2861u5 abstractC2861u5, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f9770b;
        ba4 ba4VarM7121b = m7121b(abstractC2861u5);
        w24 w24Var = (w24) this.f9773e;
        Menu ik2Var = (Menu) w24Var.get(menu);
        if (ik2Var == null) {
            ik2Var = new ik2((Context) this.f9771c, (kj2) menu);
            w24Var.put(menu, ik2Var);
        }
        return callback.onCreateActionMode(ba4VarM7121b, ik2Var);
    }

    @Override // p000.InterfaceC2822t5
    /* JADX INFO: renamed from: g */
    public boolean mo6990g(AbstractC2861u5 abstractC2861u5, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f9770b;
        ba4 ba4VarM7121b = m7121b(abstractC2861u5);
        w24 w24Var = (w24) this.f9773e;
        Menu ik2Var = (Menu) w24Var.get(menu);
        if (ik2Var == null) {
            ik2Var = new ik2((Context) this.f9771c, (kj2) menu);
            w24Var.put(menu, ik2Var);
        }
        return callback.onPrepareActionMode(ba4VarM7121b, ik2Var);
    }

    @Override // p000.th3
    public Object get() {
        switch (this.f9769a) {
            case 4:
                return new b21((C0618a) ((kl5) this.f9770b).f9339b, (qz3) ((sh3) this.f9771c).get(), (fa0) ((sh3) this.f9772d).get(), (nz3) ((sh3) this.f9773e).get());
            default:
                return new by3((Executor) ((th3) this.f9770b).get(), (gs3) ((th3) this.f9771c).get(), (lx4) ((lx4) this.f9772d).get(), (gs3) ((th3) this.f9773e).get());
        }
    }

    /* JADX INFO: renamed from: h */
    public hs4 m7123h(C1337dz c1337dz, String str) {
        hs4 hs4Var;
        hs4 hs4VarMo7297c;
        synchronized (((jg1) this.f9773e)) {
            try {
                ss4 ss4Var = (ss4) this.f9770b;
                ss4Var.getClass();
                hs4Var = (hs4) ss4Var.f15680a.get(str);
                if (c1337dz.m3240g(hs4Var)) {
                    os4 os4Var = (os4) this.f9771c;
                    if (os4Var instanceof qt3) {
                        qt3 qt3Var = (qt3) os4Var;
                        hs4Var.getClass();
                        w62 w62Var = qt3Var.f14384d;
                        if (w62Var != null) {
                            kt3 kt3Var = qt3Var.f14385e;
                            kt3Var.getClass();
                            im4.m4985d(hs4Var, kt3Var, w62Var);
                        }
                    }
                    hs4Var.getClass();
                } else {
                    vq2 vq2Var = new vq2((qd0) this.f9772d);
                    vq2Var.f14082a.put(rs4.f14992a, str);
                    os4 os4Var2 = (os4) this.f9771c;
                    os4Var2.getClass();
                    try {
                        try {
                            hs4VarMo7297c = os4Var2.mo3883b(c1337dz, vq2Var);
                        } catch (AbstractMethodError unused) {
                            hs4VarMo7297c = os4Var2.mo7296a(lh0.m7202A(c1337dz), vq2Var);
                        }
                    } catch (AbstractMethodError unused2) {
                        hs4VarMo7297c = os4Var2.mo7297c(lh0.m7202A(c1337dz));
                    }
                    hs4Var = hs4VarMo7297c;
                    ss4 ss4Var2 = (ss4) this.f9770b;
                    ss4Var2.getClass();
                    hs4Var.getClass();
                    hs4 hs4Var2 = (hs4) ss4Var2.f15680a.put(str, hs4Var);
                    if (hs4Var2 != null) {
                        hs4Var2.m4551b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hs4Var;
    }

    /* JADX INFO: renamed from: i */
    public File m7124i(Context context) {
        ((qb4) this.f9771c).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    /* JADX INFO: renamed from: j */
    public void m7125j(jb4 jb4Var) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f9770b;
        workDatabase_Impl.m1615b();
        workDatabase_Impl.m1616c();
        try {
            ((am0) this.f9771c).m403e(jb4Var);
            workDatabase_Impl.m1621m();
        } finally {
            workDatabase_Impl.m1618j();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m7126k(String str, Object... objArr) {
        String str2 = String.format(Locale.US, str, objArr);
        if (((gu0) this.f9773e) != null) {
            Log.m5008d(FlutterJNI.TAG, str2);
        }
    }

    /* JADX INFO: renamed from: l */
    public mi5 m7127l(mi5 mi5Var) {
        return ((bm0) this.f9771c).m1542S(this, mi5Var);
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public void mo224m(pb5 pb5Var) {
        ((m75) this.f9773e).m7410u(new rd5((lq0) this.f9770b, ((ue5) pb5Var).f16940b, (String) this.f9771c), (va5) this.f9772d);
    }

    /* JADX INFO: renamed from: n */
    public ho5 m7128n() throws GeneralSecurityException {
        v45 v45Var;
        e75 e75VarM1836b;
        ro5 ro5Var = (ro5) this.f9770b;
        if (ro5Var == null) {
            nl5.m7797e("Cannot build without parameters");
            return null;
        }
        v45 v45Var2 = (v45) this.f9771c;
        if (v45Var2 == null || (v45Var = (v45) this.f9772d) == null) {
            nl5.m7797e("Cannot build without key material");
            return null;
        }
        if (ro5Var.f14925a != ((e75) v45Var2.f17465b).f4142a.length) {
            nl5.m7797e("AES key size mismatch");
            return null;
        }
        if (ro5Var.f14926b != ((e75) v45Var.f17465b).f4142a.length) {
            nl5.m7797e("HMAC key size mismatch");
            return null;
        }
        if (ro5Var.mo2830a() && ((Integer) this.f9773e) == null) {
            nl5.m7797e("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((ro5) this.f9770b).mo2830a() && ((Integer) this.f9773e) != null) {
            nl5.m7797e("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        po5 po5Var = ((ro5) this.f9770b).f14929e;
        if (po5Var == po5.f13572e) {
            e75VarM1836b = c46.f2050a;
        } else if (po5Var == po5.f13571d) {
            e75VarM1836b = c46.m1835a(((Integer) this.f9773e).intValue());
        } else {
            if (po5Var != po5.f13570c) {
                C0522cg.m1953m("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(po5Var)));
                return null;
            }
            e75VarM1836b = c46.m1836b(((Integer) this.f9773e).intValue());
        }
        return new ho5((ro5) this.f9770b, (v45) this.f9771c, (v45) this.f9772d, e75VarM1836b, (Integer) this.f9773e);
    }

    /* JADX INFO: renamed from: o */
    public gp5 m7129o() throws GeneralSecurityException {
        Integer num = (Integer) this.f9770b;
        if (num == null) {
            nl5.m7797e("Key size is not set");
            return null;
        }
        if (((zm5) this.f9773e) == null) {
            nl5.m7797e("Variant is not set");
            return null;
        }
        if (((Integer) this.f9771c) == null) {
            nl5.m7797e("IV size is not set");
            return null;
        }
        if (((Integer) this.f9772d) != null) {
            return new gp5(num.intValue(), ((Integer) this.f9771c).intValue(), ((Integer) this.f9772d).intValue(), (zm5) this.f9773e);
        }
        nl5.m7797e("Tag size is not set");
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        C0619a c0619a = (C0619a) this.f9770b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f9771c;
        FirebaseAuth firebaseAuth = (FirebaseAuth) this.f9772d;
        Activity activity = (Activity) this.f9773e;
        if (task.isSuccessful() && task.getResult() != null && !TextUtils.isEmpty(((IntegrityTokenResponse) task.getResult()).token())) {
            taskCompletionSource.setResult(new mx5(null, ((IntegrityTokenResponse) task.getResult()).token(), null));
        } else {
            vc4.m10669v("Play Integrity Token fetch failed, falling back to Recaptcha", task.getException() == null ? "" : task.getException().getMessage(), CmcdData.OBJECT_TYPE_AUDIO_ONLY);
            c0619a.m2243b(firebaseAuth, activity, taskCompletionSource);
        }
    }

    /* JADX INFO: renamed from: p */
    public cx5 m7130p() throws GeneralSecurityException {
        bx5 bx5Var = (bx5) this.f9770b;
        if (bx5Var == null) {
            nl5.m7797e("HPKE KEM parameter is not set");
            return null;
        }
        ax5 ax5Var = (ax5) this.f9771c;
        if (ax5Var == null) {
            nl5.m7797e("HPKE KDF parameter is not set");
            return null;
        }
        if (((zw5) this.f9772d) == null) {
            nl5.m7797e("HPKE AEAD parameter is not set");
            return null;
        }
        if (((qo5) this.f9773e) == null) {
            nl5.m7797e("HPKE variant is not set");
            return null;
        }
        if (bx5Var != bx5.f1851h || ax5Var.equals(ax5.f1187d)) {
            return new cx5((bx5) this.f9770b, (ax5) this.f9771c, (zw5) this.f9772d, (qo5) this.f9773e);
        }
        nl5.m7797e("Only SHA256 KDF is supported with X-Wing KEM");
        return null;
    }

    /* JADX INFO: renamed from: q */
    public d66 m7131q() throws GeneralSecurityException {
        Integer num = (Integer) this.f9770b;
        if (num == null) {
            nl5.m7797e("key size is not set");
            return null;
        }
        if (((Integer) this.f9771c) == null) {
            nl5.m7797e("tag size is not set");
            return null;
        }
        if (((c66) this.f9772d) == null) {
            nl5.m7797e("hash type is not set");
            return null;
        }
        if (((ll5) this.f9773e) == null) {
            nl5.m7797e("variant is not set");
            return null;
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.f9770b));
        }
        Integer num2 = (Integer) this.f9771c;
        int iIntValue = num2.intValue();
        c66 c66Var = (c66) this.f9772d;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (c66Var == c66.f2069b) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (c66Var == c66.f2070c) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (c66Var == c66.f2071d) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (c66Var == c66.f2072e) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (c66Var != c66.f2073f) {
                nl5.m7797e("unknown hash type; must be SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new d66(((Integer) this.f9770b).intValue(), ((Integer) this.f9771c).intValue(), (ll5) this.f9773e, (c66) this.f9772d);
    }

    /* JADX INFO: renamed from: r */
    public void m7132r() {
        this.f9771c = 12;
    }

    /* JADX INFO: renamed from: s */
    public mi5 m7133s(ga5 ga5Var) {
        mi5 mi5VarM1542S = mi5.f10626n;
        Iterator itM4089h = ga5Var.m4089h();
        while (itM4089h.hasNext()) {
            mi5VarM1542S = ((bm0) this.f9771c).m1542S(this, ga5Var.m4091j(((Integer) itM4089h.next()).intValue()));
            if (mi5VarM1542S instanceof gc5) {
                break;
            }
        }
        return mi5VarM1542S;
    }

    @Override // p000.p63
    public void success(Object obj) {
        this.f9770b = obj;
    }

    /* JADX INFO: renamed from: t */
    public void m7134t(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.f9770b = Integer.valueOf(i);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        String str = (String) this.f9770b;
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            lh0.m7228k(exception);
            SparseArray sparseArray = za5.f20401a;
            if (exception instanceof n01 ? ((n01) exception).f10904a.endsWith("INVALID_RECAPTCHA_TOKEN") : false) {
                if (android.util.Log.isLoggable("RecaptchaCallWrapper", 4)) {
                    android.util.Log.i("RecaptchaCallWrapper", "Invalid token - Refreshing Recaptcha Enterprise config and fetching new token for tenant " + str);
                }
                return ((C0017ab) this.f9771c).m294i(str, Boolean.TRUE, (RecaptchaAction) this.f9772d).continueWithTask((f55) this.f9773e);
            }
        }
        return task;
    }

    /* JADX INFO: renamed from: u */
    public lb4 m7135u() {
        return new lb4(this, (bm0) this.f9771c);
    }

    /* JADX INFO: renamed from: v */
    public void m7136v() {
        this.f9772d = 16;
    }

    /* JADX INFO: renamed from: w */
    public ArrayList m7137w(OutputStream outputStream) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(outputStream);
        ArrayList arrayList2 = (ArrayList) this.f9772d;
        if (!arrayList2.isEmpty()) {
            int i = i66.f7016b;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                xh2.m11303i();
                return null;
            }
            i66 i66Var = !arrayList3.isEmpty() ? new i66(outputStream, arrayList3) : null;
            if (i66Var != null) {
                arrayList.add(i66Var);
            }
        }
        Iterator it2 = ((ir1) this.f9771c).iterator();
        if (!it2.hasNext()) {
            Collections.reverse(arrayList);
            return arrayList;
        }
        if (it2.next() != null) {
            xh2.m11303i();
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: x */
    public boolean m7138x(String str) {
        if (((HashMap) this.f9772d).containsKey(str)) {
            return true;
        }
        lb4 lb4Var = (lb4) this.f9770b;
        if (lb4Var != null) {
            return lb4Var.m7138x(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public void m7139y(String str, mi5 mi5Var) {
        lb4 lb4Var;
        HashMap map = (HashMap) this.f9772d;
        if (!map.containsKey(str) && (lb4Var = (lb4) this.f9770b) != null && lb4Var.m7138x(str)) {
            lb4Var.m7139y(str, mi5Var);
        } else {
            if (((HashMap) this.f9773e).containsKey(str)) {
                return;
            }
            if (mi5Var == null) {
                map.remove(str);
            } else {
                map.put(str, mi5Var);
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m7140z(String str, mi5 mi5Var) {
        if (((HashMap) this.f9773e).containsKey(str)) {
            return;
        }
        HashMap map = (HashMap) this.f9772d;
        if (mi5Var == null) {
            map.remove(str);
        } else {
            map.put(str, mi5Var);
        }
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mfaProvider", 1);
        JSONObject jSONObject2 = new JSONObject();
        String str = (String) this.f9771c;
        if (str != null) {
            jSONObject2.put("sessionInfo", str);
        }
        String str2 = (String) this.f9772d;
        if (str2 != null) {
            jSONObject2.put("code", str2);
        }
        jSONObject.put("phoneVerificationInfo", jSONObject2);
        jSONObject.put("mfaPendingCredential", (String) this.f9770b);
        String str3 = (String) this.f9773e;
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        return jSONObject.toString();
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        ((va5) this.f9772d).mo7394a(g36.m4036w(str));
    }

    public lb4(by3 by3Var) {
        this.f9769a = 21;
        this.f9770b = (g76) by3Var.f1863a;
        this.f9771c = (ir1) by3Var.f1864b;
        this.f9772d = (ArrayList) by3Var.f1865c;
        this.f9773e = (Uri) by3Var.f1866d;
    }

    public /* synthetic */ lb4(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f9769a = i;
        this.f9770b = obj;
        this.f9771c = obj2;
        this.f9772d = obj3;
        this.f9773e = obj4;
    }

    public lb4(int i) {
        this.f9769a = i;
        int i2 = 0;
        switch (i) {
            case 7:
                qb4 qb4Var = new qb4(i2);
                sn5 sn5Var = new sn5(8);
                this.f9770b = new HashSet();
                this.f9771c = qb4Var;
                this.f9772d = sn5Var;
                break;
            case 8:
            default:
                rg6 rg6Var = u30.f16710U;
                this.f9770b = new HashMap();
                this.f9771c = new HashMap();
                this.f9773e = null;
                this.f9772d = rg6Var;
                break;
            case 9:
                this.f9770b = new C1478ge(0);
                this.f9771c = new SparseArray();
                this.f9772d = new we2();
                this.f9773e = new C1478ge(0);
                break;
        }
    }

    public lb4(lb4 lb4Var, bm0 bm0Var) {
        this.f9769a = 18;
        this.f9772d = new HashMap();
        this.f9773e = new HashMap();
        this.f9770b = lb4Var;
        this.f9771c = bm0Var;
    }

    public lb4(m75 m75Var, lq0 lq0Var, String str, va5 va5Var) {
        this.f9769a = 12;
        this.f9770b = lq0Var;
        this.f9771c = str;
        this.f9772d = va5Var;
        Objects.requireNonNull(m75Var);
        this.f9773e = m75Var;
    }

    public lb4(WorkDatabase_Impl workDatabase_Impl) {
        this.f9769a = 0;
        this.f9770b = workDatabase_Impl;
        this.f9771c = new am0(workDatabase_Impl, 2);
        this.f9772d = new kb4(workDatabase_Impl, 0);
        this.f9773e = new kb4(workDatabase_Impl, 1);
    }

    public lb4(String str, String str2, String str3, String str4) {
        this.f9769a = 13;
        lh0.m7225h(Constants.SIGN_IN_METHOD_PHONE);
        lh0.m7225h(str);
        this.f9770b = str;
        this.f9771c = str2;
        this.f9772d = str3;
        this.f9773e = str4;
    }

    public lb4(ss4 ss4Var, os4 os4Var, qd0 qd0Var) {
        this.f9769a = 10;
        ss4Var.getClass();
        os4Var.getClass();
        qd0Var.getClass();
        this.f9770b = ss4Var;
        this.f9771c = os4Var;
        this.f9772d = qd0Var;
        this.f9773e = new jg1(29);
    }

    public /* synthetic */ lb4(int i, boolean z) {
        this.f9769a = i;
    }

    public lb4(Context context, ActionMode.Callback callback) {
        this.f9769a = 8;
        this.f9771c = context;
        this.f9770b = callback;
        this.f9772d = new ArrayList();
        this.f9773e = new w24(0);
    }
}
