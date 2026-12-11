package p000;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class e02 {
    public static final a02 Companion = new a02();

    /* JADX INFO: renamed from: m */
    public static final String[] f3997m = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a */
    public final WorkDatabase_Impl f3998a;

    /* JADX INFO: renamed from: b */
    public final HashMap f3999b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f4000c;

    /* JADX INFO: renamed from: d */
    public final String[] f4001d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f4002e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public volatile boolean f4003f;

    /* JADX INFO: renamed from: g */
    public volatile j91 f4004g;

    /* JADX INFO: renamed from: h */
    public final c02 f4005h;

    /* JADX INFO: renamed from: i */
    public final rs3 f4006i;

    /* JADX INFO: renamed from: j */
    public final Object f4007j;

    /* JADX INFO: renamed from: k */
    public final Object f4008k;

    /* JADX INFO: renamed from: l */
    public final RunnableC0022af f4009l;

    public e02(WorkDatabase_Impl workDatabase_Impl, HashMap map, HashMap map2, String... strArr) {
        String lowerCase;
        this.f3998a = workDatabase_Impl;
        this.f3999b = map;
        this.f4005h = new c02(strArr.length);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.f4006i = new rs3();
        this.f4007j = new Object();
        this.f4008k = new Object();
        this.f4000c = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            this.f4000c.put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) this.f3999b.get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.f4001d = strArr2;
        for (Map.Entry entry : this.f3999b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            locale2.getClass();
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (this.f4000c.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap = this.f4000c;
                linkedHashMap.put(lowerCase4, jh2.m6504J(linkedHashMap, lowerCase3));
            }
        }
        this.f4009l = new RunnableC0022af(this, 10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3264a() {
        a91 a91Var = this.f3998a.f1688a;
        if (!nz1.m7903b(a91Var != null ? Boolean.valueOf(a91Var.f158a.isOpen()) : null, Boolean.TRUE)) {
            return false;
        }
        if (!this.f4003f) {
            this.f3998a.m1617g().getWritableDatabase();
        }
        if (this.f4003f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m3265b(a91 a91Var, int i) {
        a91Var.m234z("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.f4001d[i];
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = f3997m[i2];
            StringBuilder sb = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ");
            Companion.getClass();
            sb.append(a02.m4a(str, str2));
            sb.append(" AFTER ");
            ba0.m1356B(sb, str2, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            sb.append(i);
            sb.append(" AND invalidated = 0; END");
            a91Var.m234z(sb.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3266c(a91 a91Var) {
        a91Var.getClass();
        if (a91Var.m226Q()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock lock = this.f3998a.f1695h.readLock();
            lock.getClass();
            lock.lock();
            try {
                synchronized (this.f4007j) {
                    try {
                        int[] iArrM1734a = this.f4005h.m1734a();
                        if (iArrM1734a != null) {
                            Companion.getClass();
                            if (a91Var.m227S()) {
                                a91Var.m231i();
                            } else {
                                a91Var.m230b();
                            }
                            try {
                                int length = iArrM1734a.length;
                                int i = 0;
                                int i2 = 0;
                                while (i < length) {
                                    int i3 = iArrM1734a[i];
                                    int i4 = i2 + 1;
                                    if (i3 == 1) {
                                        m3265b(a91Var, i2);
                                    } else if (i3 == 2) {
                                        String str = this.f4001d[i2];
                                        String[] strArr = f3997m;
                                        for (int i5 = 0; i5 < 3; i5++) {
                                            String str2 = strArr[i5];
                                            Companion.getClass();
                                            a91Var.m234z("DROP TRIGGER IF EXISTS ".concat(a02.m4a(str, str2)));
                                        }
                                    }
                                    i++;
                                    i2 = i4;
                                }
                                a91Var.m229U();
                                a91Var.m233p();
                                Unit unit = Unit.INSTANCE;
                            } catch (Throwable th) {
                                a91Var.m233p();
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                lock.unlock();
            } catch (Throwable th3) {
                lock.unlock();
                throw th3;
            }
        } catch (SQLiteException e) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
        } catch (IllegalStateException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
        }
    }
}
