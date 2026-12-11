package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import com.zen.music.zenmusic.C1261R;
import java.io.FileInputStream;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Logger;
import kotlin.Unit;
import okhttp3.Dns;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jg1 implements ea0, h50, hx3, s50, qe3, fw0, ew0, q14, wy1, bl2, Dns, ew3 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ jg1 f8423b = new jg1(1);

    /* JADX INFO: renamed from: c */
    public static final jg1 f8424c = new jg1(2);

    /* JADX INFO: renamed from: d */
    public static final jg1 f8425d = new jg1(3);

    /* JADX INFO: renamed from: e */
    public static final jg1 f8426e = new jg1(4);

    /* JADX INFO: renamed from: f */
    public static final jg1 f8427f = new jg1(5);

    /* JADX INFO: renamed from: v */
    public static final jg1 f8428v = new jg1(6);

    /* JADX INFO: renamed from: w */
    public static final jg1 f8429w = new jg1(7);

    /* JADX INFO: renamed from: x */
    public static jg1 f8430x;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8431a;

    public /* synthetic */ jg1(int i) {
        this.f8431a = i;
    }

    /* JADX INFO: renamed from: g */
    public static s23 m6494g(int i) {
        return new s23(new C2714qs(), Math.min(1048576, Math.max(4096, i)));
    }

    /* JADX INFO: renamed from: h */
    public static int m6495h(View view) {
        view.getClass();
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return m6496i(view.getVisibility());
    }

    /* JADX INFO: renamed from: i */
    public static int m6496i(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 4) {
            return 4;
        }
        if (i == 8) {
            return 3;
        }
        C0522cg.m1952l(n32.m7629e(i, "Unknown visibility "));
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public static SharedPreferences m6497j(Context context, String str) {
        return context.getSharedPreferences("com.google.firebase.auth.internal.browserSignInSessionStore." + str, 0);
    }

    /* JADX INFO: renamed from: k */
    public static void m6498k(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Iterator<String> it = sharedPreferences.getAll().keySet().iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
        }
        editorEdit.apply();
    }

    @Override // p000.el2
    /* JADX INFO: renamed from: a */
    public byte[] mo3420a(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // okhttp3.Dns
    /* JADX INFO: renamed from: b */
    public List mo6499b(String str) {
        str.getClass();
        List listMo6499b = Dns.f12013l.mo6499b(str);
        int iOrdinal = ty4.f16607b.f3308d.ordinal();
        if (iOrdinal == 0) {
            return listMo6499b;
        }
        if (iOrdinal == 1) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo6499b) {
                if (((InetAddress) obj) instanceof Inet4Address) {
                    arrayList.add(obj);
                }
            }
            return arrayList.isEmpty() ? listMo6499b : arrayList;
        }
        if (iOrdinal != 2) {
            C0522cg.m1945e();
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listMo6499b) {
            if (((InetAddress) obj2) instanceof Inet6Address) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2.isEmpty() ? listMo6499b : arrayList2;
    }

    @Override // p000.qe3
    /* JADX INFO: renamed from: c */
    public CharSequence mo6382c(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        if (TextUtils.isEmpty(null)) {
            return editTextPreference.f958a.getString(C1261R.string.not_set);
        }
        return null;
    }

    @Override // p000.q14
    public Object create() {
        return Executors.newCachedThreadPool(kf1.m6757e("grpc-default-executor-%d"));
    }

    @Override // p000.el2
    /* JADX INFO: renamed from: d */
    public Object mo3421d(byte[] bArr) {
        if (bArr.length < 3) {
            throw new NumberFormatException("Malformed status code ".concat(new String(bArr, xy1.f19277a)));
        }
        return Integer.valueOf((bArr[2] - 48) + ((bArr[1] - 48) * 10) + ((bArr[0] - 48) * 100));
    }

    @Override // p000.t50
    /* JADX INFO: renamed from: e */
    public int mo6384e(AbstractC0004a2 abstractC0004a2, int i, Object obj, int i2) {
        abstractC0004a2.mo111Q((byte[]) obj, i2, i);
        return i2 + i;
    }

    @Override // p000.th3
    public Object get() {
        switch (this.f8431a) {
            case 15:
                return new rf1(Executors.newSingleThreadExecutor(), 1);
            default:
                e21.Companion.getClass();
                return kq4.f9412a;
        }
    }

    @Override // p000.hx3
    public Object getDefaultValue() {
        return new xq2(true);
    }

    @Override // p000.hx3
    /* JADX INFO: renamed from: l */
    public Object mo4349l(FileInputStream fileInputStream) throws va0 {
        byte[] bArr;
        bf3.Companion.getClass();
        try {
            ef3 ef3VarM3379o = ef3.m3379o(fileInputStream);
            xq2 xq2Var = new xq2(false);
            ye3[] ye3VarArr = (ye3[]) Arrays.copyOf(new ye3[0], 0);
            xq2Var.m11368b();
            if (ye3VarArr.length > 0) {
                ye3 ye3Var = ye3VarArr[0];
                throw null;
            }
            Map mapM3381m = ef3VarM3379o.m3381m();
            mapM3381m.getClass();
            for (Map.Entry entry : mapM3381m.entrySet()) {
                String str = (String) entry.getKey();
                if3 if3Var = (if3) entry.getValue();
                str.getClass();
                if3Var.getClass();
                int iM4926C = if3Var.m4926C();
                switch (iM4926C == 0 ? -1 : ze3.f20462a[ba0.m1357C(iM4926C)]) {
                    case -1:
                        throw new va0("Value case is null.", null);
                    case 0:
                    default:
                        C0522cg.m1945e();
                        return null;
                    case 1:
                        xq2Var.m11372f(new xe3(str), Boolean.valueOf(if3Var.m4927t()));
                        break;
                    case 2:
                        xq2Var.m11372f(new xe3(str), Float.valueOf(if3Var.m4930x()));
                        break;
                    case 3:
                        xq2Var.m11372f(new xe3(str), Double.valueOf(if3Var.m4929w()));
                        break;
                    case 4:
                        xq2Var.m11372f(new xe3(str), Integer.valueOf(if3Var.m4931y()));
                        break;
                    case 5:
                        xq2Var.m11372f(new xe3(str), Long.valueOf(if3Var.m4932z()));
                        break;
                    case 6:
                        xq2Var.m11372f(new xe3(str), if3Var.m4924A());
                        break;
                    case 7:
                        xe3 xe3Var = new xe3(str);
                        ky1 ky1VarM4153n = if3Var.m4925B().m4153n();
                        ky1VarM4153n.getClass();
                        xq2Var.m11372f(xe3Var, h10.m4391g1(ky1VarM4153n));
                        break;
                    case 8:
                        xe3 xe3Var2 = new xe3(str);
                        C1454fu c1454fuM4928u = if3Var.m4928u();
                        int size = c1454fuM4928u.size();
                        if (size == 0) {
                            bArr = ly1.f10267b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            c1454fuM4928u.mo1647d(size, bArr2);
                            bArr = bArr2;
                        }
                        xq2Var.m11372f(xe3Var2, bArr);
                        break;
                    case 9:
                        throw new va0("Value not set.", null);
                }
            }
            return new xq2(new LinkedHashMap(xq2Var.m11367a()), true);
        } catch (yz1 e) {
            throw new va0("Unable to parse preferences proto.", e);
        }
    }

    @Override // p000.hx3
    /* JADX INFO: renamed from: n */
    public Unit mo4350n(Object obj, nk2 nk2Var) {
        kb1 kb1VarM4892a;
        Map mapM11367a = ((xq2) obj).m11367a();
        cf3 cf3VarM3378n = ef3.m3378n();
        for (Map.Entry entry : mapM11367a.entrySet()) {
            xe3 xe3Var = (xe3) entry.getKey();
            Object value = entry.getValue();
            String str = xe3Var.f18921a;
            if (value instanceof Boolean) {
                hf3 hf3VarM4914D = if3.m4914D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                hf3VarM4914D.m4894d();
                if3.m4920q((if3) hf3VarM4914D.f7108b, zBooleanValue);
                kb1VarM4892a = hf3VarM4914D.m4892a();
            } else if (value instanceof Float) {
                hf3 hf3VarM4914D2 = if3.m4914D();
                float fFloatValue = ((Number) value).floatValue();
                hf3VarM4914D2.m4894d();
                if3.m4921r((if3) hf3VarM4914D2.f7108b, fFloatValue);
                kb1VarM4892a = hf3VarM4914D2.m4892a();
            } else if (value instanceof Double) {
                hf3 hf3VarM4914D3 = if3.m4914D();
                double dDoubleValue = ((Number) value).doubleValue();
                hf3VarM4914D3.m4894d();
                if3.m4918o((if3) hf3VarM4914D3.f7108b, dDoubleValue);
                kb1VarM4892a = hf3VarM4914D3.m4892a();
            } else if (value instanceof Integer) {
                hf3 hf3VarM4914D4 = if3.m4914D();
                int iIntValue = ((Number) value).intValue();
                hf3VarM4914D4.m4894d();
                if3.m4922s((if3) hf3VarM4914D4.f7108b, iIntValue);
                kb1VarM4892a = hf3VarM4914D4.m4892a();
            } else if (value instanceof Long) {
                hf3 hf3VarM4914D5 = if3.m4914D();
                long jLongValue = ((Number) value).longValue();
                hf3VarM4914D5.m4894d();
                if3.m4915l((if3) hf3VarM4914D5.f7108b, jLongValue);
                kb1VarM4892a = hf3VarM4914D5.m4892a();
            } else if (value instanceof String) {
                hf3 hf3VarM4914D6 = if3.m4914D();
                hf3VarM4914D6.m4894d();
                if3.m4916m((if3) hf3VarM4914D6.f7108b, (String) value);
                kb1VarM4892a = hf3VarM4914D6.m4892a();
            } else if (value instanceof Set) {
                hf3 hf3VarM4914D7 = if3.m4914D();
                ff3 ff3VarM4152o = gf3.m4152o();
                ff3VarM4152o.m4894d();
                gf3.m4150l((gf3) ff3VarM4152o.f7108b, (Set) value);
                hf3VarM4914D7.m4894d();
                if3.m4917n((if3) hf3VarM4914D7.f7108b, (gf3) ff3VarM4152o.m4892a());
                kb1VarM4892a = hf3VarM4914D7.m4892a();
            } else {
                if (!(value instanceof byte[])) {
                    C0522cg.m1953m("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return null;
                }
                hf3 hf3VarM4914D8 = if3.m4914D();
                byte[] bArr = (byte[]) value;
                C1454fu c1454fuM3894c = C1454fu.m3894c(bArr, 0, bArr.length);
                hf3VarM4914D8.m4894d();
                if3.m4919p((if3) hf3VarM4914D8.f7108b, c1454fuM3894c);
                kb1VarM4892a = hf3VarM4914D8.m4892a();
            }
            cf3VarM3378n.getClass();
            str.getClass();
            cf3VarM3378n.m4894d();
            ef3.m3377l((ef3) cf3VarM3378n.f7108b).put(str, (if3) kb1VarM4892a);
        }
        ef3 ef3Var = (ef3) cf3VarM3378n.m4892a();
        int iMo6711a = ef3Var.mo6711a(null);
        Logger logger = c10.f1936f;
        if (iMo6711a > 4096) {
            iMo6711a = 4096;
        }
        c10 c10Var = new c10(nk2Var, iMo6711a);
        ef3Var.mo6712b(c10Var);
        if (c10Var.f1941d > 0) {
            c10Var.m1751k();
        }
        return Unit.INSTANCE;
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public Object mo146p(mj4 mj4Var) {
        Object objMo3310c = mj4Var.mo3310c(new mj3(k72.class, Executor.class));
        objMo3310c.getClass();
        return lh0.m7238u((Executor) objMo3310c);
    }

    public String toString() {
        switch (this.f8431a) {
            case 17:
                return "grpc-default-executor";
            default:
                return super.toString();
        }
    }

    @Override // p000.q14
    /* JADX INFO: renamed from: u */
    public void mo6397u(Object obj) {
        ((ExecutorService) ((Executor) obj)).shutdown();
    }

    @Override // p000.bl2
    /* JADX INFO: renamed from: a */
    public String mo1519a(Object obj) {
        return (String) obj;
    }

    @Override // p000.bl2
    /* JADX INFO: renamed from: f */
    public Object mo1520f(String str) {
        return str;
    }
}
