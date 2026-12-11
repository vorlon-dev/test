package p000;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import androidx.media3.common.C0104C;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.components.ComponentRegistrar;
import com.zen.music.zenmusic.C1261R;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class jc4 implements h50, l52, hx3, ea0, s50, SuccessContinuation, q14, qe3, ry0, k54, qg3, fw0, w64 {

    /* JADX INFO: renamed from: b */
    public static final jc4 f8332b = new jc4(1);

    /* JADX INFO: renamed from: c */
    public static final jc4 f8333c = new jc4(2);

    /* JADX INFO: renamed from: d */
    public static final jc4 f8334d = new jc4(3);

    /* JADX INFO: renamed from: e */
    public static final jc4 f8335e = new jc4(4);

    /* JADX INFO: renamed from: f */
    public static final dy3 f8336f = new dy3(null, null, null, null, null);

    /* JADX INFO: renamed from: v */
    public static final jc4 f8337v = new jc4(5);

    /* JADX INFO: renamed from: w */
    public static final jc4 f8338w = new jc4(7);

    /* JADX INFO: renamed from: x */
    public static jc4 f8339x;

    /* JADX INFO: renamed from: y */
    public static jc4 f8340y;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8341a;

    public /* synthetic */ jc4(int i) {
        this.f8341a = i;
    }

    /* JADX INFO: renamed from: A */
    public static qi5 m6377A(Object obj) {
        mh5 mh5Var = (mh5) obj;
        qi5 qi5Var = mh5Var.zzb;
        if (qi5Var != qi5.f14179f) {
            return qi5Var;
        }
        qi5 qi5VarM9221e = qi5.m9221e();
        mh5Var.zzb = qi5VarM9221e;
        return qi5VarM9221e;
    }

    /* JADX INFO: renamed from: w */
    public static uu0 m6378w() {
        uu0 uu0Var = new uu0();
        uu0Var.f17205a = new Random();
        uu0Var.f17206b = 120000000000L;
        uu0Var.f17207c = 1.6d;
        uu0Var.f17208d = 0.2d;
        uu0Var.f17209e = C0104C.NANOS_PER_SECOND;
        return uu0Var;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m6379z(int i, a10 a10Var, Object obj) throws th5 {
        int i2 = a10Var.f21b;
        y85 y85Var = (y85) a10Var.f24e;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            a10Var.m44c0(0);
            ((qi5) obj).m9224c(i3 << 3, Long.valueOf(y85Var.mo1472K()));
            return true;
        }
        if (i4 == 1) {
            a10Var.m44c0(1);
            ((qi5) obj).m9224c((i3 << 3) | 1, Long.valueOf(y85Var.mo1471I()));
            return true;
        }
        if (i4 == 2) {
            ((qi5) obj).m9224c((i3 << 3) | 2, a10Var.m82v0());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                throw new th5("Protocol message end-group tag did not match expected tag.");
            }
            if (i4 != 5) {
                throw th5.m10040a();
            }
            a10Var.m44c0(5);
            ((qi5) obj).m9224c(5 | (i3 << 3), Integer.valueOf(y85Var.mo1495z()));
            return true;
        }
        qi5 qi5VarM9221e = qi5.m9221e();
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new th5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (a10Var.m50f0() != Integer.MAX_VALUE && m6379z(i7, a10Var, qi5VarM9221e)) {
        }
        if (i6 != a10Var.f21b) {
            throw new th5("Protocol message end-group tag did not match expected tag.");
        }
        if (qi5VarM9221e.f14184e) {
            qi5VarM9221e.f14184e = false;
        }
        ((qi5) obj).m9224c(i5 | 3, qi5VarM9221e);
        return true;
    }

    @Override // p000.qe3
    /* JADX INFO: renamed from: c */
    public CharSequence mo6382c(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        if (TextUtils.isEmpty(null)) {
            return listPreference.f958a.getString(C1261R.string.not_set);
        }
        return null;
    }

    @Override // p000.q14
    public Object create() {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, kf1.m6757e("grpc-timer-%d"));
        try {
            scheduledExecutorServiceNewScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(scheduledExecutorServiceNewScheduledThreadPool, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            qg1.m9205m(e2);
            return null;
        }
        return Executors.unconfigurableScheduledExecutorService(scheduledExecutorServiceNewScheduledThreadPool);
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: d */
    public boolean mo6383d() {
        return false;
    }

    @Override // p000.t50
    /* JADX INFO: renamed from: e */
    public int mo6384e(AbstractC0004a2 abstractC0004a2, int i, Object obj, int i2) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(byteBuffer.position() + i);
        abstractC0004a2.mo110L(byteBuffer);
        byteBuffer.limit(iLimit);
        return 0;
    }

    @Override // p000.th3
    public Object get() {
        dl4 dl4Var = new dl4(2);
        HashMap map = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            C0522cg.m1954n("Null flags");
            return null;
        }
        map.put(wf3.f18290a, new C3007xl(30000L, 86400000L, set));
        if (set == null) {
            C0522cg.m1954n("Null flags");
            return null;
        }
        map.put(wf3.f18292c, new C3007xl(1000L, 86400000L, set));
        if (set == null) {
            C0522cg.m1954n("Null flags");
            return null;
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(ut3.f17198b)));
        if (setUnmodifiableSet == null) {
            C0522cg.m1954n("Null flags");
            return null;
        }
        map.put(wf3.f18291b, new C3007xl(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() >= wf3.values().length) {
            new HashMap();
            return new C2965wl(dl4Var, map);
        }
        C0522cg.m1953m("Not all priorities have been configured");
        return null;
    }

    @Override // p000.hx3
    public /* bridge */ /* synthetic */ Object getDefaultValue() {
        return f8336f;
    }

    @Override // p000.l52
    public Object getKey() {
        return null;
    }

    @Override // p000.l52
    public Object getValue() {
        return null;
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: h */
    public l52 mo6387h(Object obj, Object obj2, Comparator comparator) {
        jc4 jc4Var = f8334d;
        return new m52(obj, obj2, jc4Var, jc4Var);
    }

    @Override // p000.ry0
    /* JADX INFO: renamed from: i */
    public String mo6388i() {
        return null;
    }

    @Override // p000.l52
    public boolean isEmpty() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    @Override // p000.k54
    /* JADX INFO: renamed from: k */
    public StackTraceElement[] mo6390k(StackTraceElement[] stackTraceElementArr) {
        int i;
        switch (this.f8341a) {
            case 21:
                if (stackTraceElementArr.length <= 1024) {
                    return stackTraceElementArr;
                }
                StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
                System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
                System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
                return stackTraceElementArr2;
            default:
                HashMap map = new HashMap();
                StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[stackTraceElementArr.length];
                int i2 = 0;
                int i3 = 0;
                int i4 = 1;
                while (i2 < stackTraceElementArr.length) {
                    StackTraceElement stackTraceElement = stackTraceElementArr[i2];
                    Integer num = (Integer) map.get(stackTraceElement);
                    if (num == null) {
                        stackTraceElementArr3[i3] = stackTraceElementArr[i2];
                        i3++;
                        i4 = 1;
                        i = i2;
                    }
                    int iIntValue = num.intValue();
                    int i5 = i2 - iIntValue;
                    if (i2 + i5 <= stackTraceElementArr.length) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                int iIntValue2 = i2 - num.intValue();
                                if (i4 < 10) {
                                    System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr3, i3, iIntValue2);
                                    i3 += iIntValue2;
                                    i4++;
                                }
                                i = (iIntValue2 - 1) + i2;
                            }
                            if (!stackTraceElementArr[iIntValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                                stackTraceElementArr3[i3] = stackTraceElementArr[i2];
                                i3++;
                                i4 = 1;
                                i = i2;
                            }
                            i6++;
                            break;
                        }
                    } else {
                        stackTraceElementArr3[i3] = stackTraceElementArr[i2];
                        i3++;
                        i4 = 1;
                        i = i2;
                    }
                    break;
                    break;
                    map.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
                StackTraceElement[] stackTraceElementArr4 = new StackTraceElement[i3];
                System.arraycopy(stackTraceElementArr3, 0, stackTraceElementArr4, 0, i3);
                return i3 < stackTraceElementArr.length ? stackTraceElementArr4 : stackTraceElementArr;
        }
    }

    @Override // p000.hx3
    /* JADX INFO: renamed from: l */
    public Object mo4349l(FileInputStream fileInputStream) throws va0 {
        try {
            e22 e22Var = f22.f4743d;
            String strM10595I0 = v74.m10595I0(w95.m10957s(fileInputStream));
            e22Var.getClass();
            return (dy3) e22Var.m3516a(dy3.Companion.serializer(), strM10595I0);
        } catch (Exception e) {
            throw new va0("Cannot parse session configs", e);
        }
    }

    @Override // p000.hx3
    /* JADX INFO: renamed from: n */
    public Unit mo4350n(Object obj, nk2 nk2Var) throws IOException {
        ((FileOutputStream) nk2Var.f11210b).write(v74.m10597K0(f22.f4743d.m3517b(dy3.Companion.serializer(), (dy3) obj)));
        return Unit.INSTANCE;
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public Object mo146p(mj4 mj4Var) {
        Object objMo3310c = mj4Var.mo3310c(new mj3(InterfaceC2881up.class, Executor.class));
        objMo3310c.getClass();
        return lh0.m7238u((Executor) objMo3310c);
    }

    @Override // p000.l52
    public int size() {
        return 0;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override // p000.q14
    /* JADX INFO: renamed from: u */
    public void mo6397u(Object obj) {
        ((ScheduledExecutorService) obj).shutdown();
    }

    /* JADX INFO: renamed from: x */
    public Signature[] mo6399x(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    /* JADX INFO: renamed from: y */
    public List m6400y(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (p40 p40Var : componentRegistrar.getComponents()) {
            String str = p40Var.f13119a;
            if (str != null) {
                p40Var = new p40(str, p40Var.f13120b, p40Var.f13121c, p40Var.f13122d, p40Var.f13123e, new C2511m7(1, str, p40Var), p40Var.f13125g);
            }
            arrayList.add(p40Var);
        }
        return arrayList;
    }

    @Override // p000.ry0
    /* JADX INFO: renamed from: a */
    public void mo6380a() {
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: b */
    public l52 mo6381b() {
        return this;
    }

    @Override // p000.qg3
    /* JADX INFO: renamed from: f */
    public void mo6385f() {
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: q */
    public l52 mo6393q() {
        return this;
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: r */
    public l52 mo6394r() {
        return this;
    }

    @Override // p000.w64
    /* JADX INFO: renamed from: t */
    public void mo6396t() {
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: v */
    public l52 mo6398v() {
        return this;
    }

    @Override // p000.w64
    /* JADX INFO: renamed from: o */
    public void mo6392o(m64 m64Var) {
    }

    @Override // p000.w64
    public void onNext(Object obj) {
    }

    @Override // p000.qg3
    /* JADX INFO: renamed from: g */
    public void mo6386g(int i, Object obj) {
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: j */
    public l52 mo6389j(Object obj, Comparator comparator) {
        return this;
    }

    @Override // p000.ry0
    /* JADX INFO: renamed from: s */
    public void mo6395s(long j, String str) {
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: m */
    public l52 mo6391m(int i, n52 n52Var, n52 n52Var2) {
        return this;
    }
}
