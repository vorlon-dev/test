package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dr3 extends ia4 {
    public static final cr3 Companion = new cr3();

    /* JADX INFO: renamed from: b */
    public ah0 f3874b;

    /* JADX INFO: renamed from: c */
    public final kd1 f3875c;

    public dr3(ah0 ah0Var, kd1 kd1Var) {
        super(16);
        this.f3874b = ah0Var;
        this.f3875c = kd1Var;
    }

    @Override // p000.ia4
    /* JADX INFO: renamed from: c */
    public final void mo3171c(a91 a91Var) throws IOException {
        Companion.getClass();
        Cursor cursorM228T = a91Var.m228T(new n34("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"));
        try {
            boolean z = cursorM228T.moveToFirst() && cursorM228T.getInt(0) == 0;
            cursorM228T.close();
            kd1.m6732n(a91Var);
            if (!z) {
                C1469g7 c1469g7M6734u = kd1.m6734u(a91Var);
                if (!c1469g7M6734u.f5665b) {
                    a73.m196g(c1469g7M6734u.f5666c, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            SQLiteDatabase sQLiteDatabase = a91Var.f158a;
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f3875c.f9110b;
            List list = workDatabase_Impl.f1693f;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((C2441kz) workDatabase_Impl.f1693f.get(i)).getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(cursorM228T, th);
                throw th2;
            }
        }
    }

    @Override // p000.ia4
    /* JADX INFO: renamed from: d */
    public final void mo3172d(a91 a91Var, int i, int i2) throws IOException {
        mo3174f(a91Var, i, i2);
    }

    @Override // p000.ia4
    /* JADX INFO: renamed from: e */
    public final void mo3173e(a91 a91Var) throws IOException {
        Companion.getClass();
        Cursor cursorM228T = a91Var.m228T(new n34("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"));
        try {
            boolean z = cursorM228T.moveToFirst() && cursorM228T.getInt(0) != 0;
            cursorM228T.close();
            if (z) {
                Cursor cursorM228T2 = a91Var.m228T(new n34("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorM228T2.moveToFirst() ? cursorM228T2.getString(0) : null;
                    cursorM228T2.close();
                    if (!"5181942b9ebc31ce68dacb56c16fd79f".equals(string) && !"ae2044fb577e65ee8bb576ca48a2f06e".equals(string)) {
                        C0522cg.m1953m(n32.m7632h("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 5181942b9ebc31ce68dacb56c16fd79f, found: ", string));
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC3062yw.m11776e(cursorM228T2, th);
                        throw th2;
                    }
                }
            } else {
                C1469g7 c1469g7M6734u = kd1.m6734u(a91Var);
                if (!c1469g7M6734u.f5665b) {
                    a73.m196g(c1469g7M6734u.f5666c, "Pre-packaged database has an invalid schema: ");
                    return;
                } else {
                    SQLiteDatabase sQLiteDatabase = a91Var.f158a;
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
                }
            }
            kd1 kd1Var = this.f3875c;
            ((WorkDatabase_Impl) kd1Var.f9110b).f1688a = a91Var;
            a91Var.f158a.execSQL("PRAGMA foreign_keys = ON");
            e02 e02Var = ((WorkDatabase_Impl) kd1Var.f9110b).f1691d;
            e02Var.getClass();
            synchronized (e02Var.f4008k) {
                if (e02Var.f4003f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                } else {
                    a91Var.f158a.execSQL("PRAGMA temp_store = MEMORY;");
                    a91Var.f158a.execSQL("PRAGMA recursive_triggers='ON';");
                    a91Var.f158a.execSQL("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                    e02Var.m3266c(a91Var);
                    e02Var.f4004g = a91Var.m232o("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                    e02Var.f4003f = true;
                    Unit unit = Unit.INSTANCE;
                }
            }
            List list = ((WorkDatabase_Impl) kd1Var.f9110b).f1693f;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((C2441kz) ((WorkDatabase_Impl) kd1Var.f9110b).f1693f.get(i)).getClass();
                    a91Var.m230b();
                    try {
                        a91Var.f158a.execSQL("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + (System.currentTimeMillis() - 86400000) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                        a91Var.m229U();
                        a91Var.m233p();
                    } catch (Throwable th3) {
                        a91Var.m233p();
                        throw th3;
                    }
                }
            }
            this.f3874b = null;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC3062yw.m11776e(cursorM228T, th4);
                throw th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[LOOP:3: B:11:0x001e->B:107:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:18:0x0036 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    @Override // p000.ia4
    /* JADX INFO: renamed from: f */
    public final void mo3174f(a91 a91Var, int i, int i2) throws IOException {
        Set set;
        Iterable iterable;
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        boolean z;
        Integer num;
        int i3;
        int iIntValue;
        int iIntValue2;
        SQLiteDatabase sQLiteDatabase = a91Var.f158a;
        ah0 ah0Var = this.f3874b;
        boolean z2 = true;
        if (ah0Var != null) {
            r55 r55Var = ah0Var.f310d;
            r55Var.getClass();
            if (i == i2) {
                iterable = mr0.f10746a;
            } else {
                boolean z3 = i2 > i;
                ArrayList arrayList = new ArrayList();
                int iIntValue3 = i;
                while (true) {
                    if (z3) {
                        if (iIntValue3 < i2) {
                            treeMap = (TreeMap) ((LinkedHashMap) r55Var.f14600b).get(Integer.valueOf(iIntValue3));
                            if (treeMap != null) {
                                if (z3) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    num = (Integer) it.next();
                                    if (z3) {
                                        i3 = iIntValue3 + 1;
                                        num.getClass();
                                        iIntValue = num.intValue();
                                        if (i3 <= iIntValue && iIntValue <= i2) {
                                            Object obj = treeMap.get(num);
                                            obj.getClass();
                                            arrayList.add(obj);
                                            iIntValue3 = num.intValue();
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        num.getClass();
                                        iIntValue2 = num.intValue();
                                        if (i2 <= iIntValue2 && iIntValue2 < iIntValue3) {
                                            Object obj2 = treeMap.get(num);
                                            obj2.getClass();
                                            arrayList.add(obj2);
                                            iIntValue3 = num.intValue();
                                            z = true;
                                            break;
                                            break;
                                        }
                                    }
                                }
                                if (!z) {
                                }
                            }
                            iterable = null;
                        } else {
                            iterable = arrayList;
                        }
                    } else if (iIntValue3 > i2) {
                        treeMap = (TreeMap) ((LinkedHashMap) r55Var.f14600b).get(Integer.valueOf(iIntValue3));
                        if (treeMap != null) {
                            if (z3) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                    break;
                                }
                                num = (Integer) it.next();
                                if (z3) {
                                    i3 = iIntValue3 + 1;
                                    num.getClass();
                                    iIntValue = num.intValue();
                                    if (i3 <= iIntValue) {
                                        continue;
                                    }
                                } else {
                                    num.getClass();
                                    iIntValue2 = num.intValue();
                                    if (i2 <= iIntValue2) {
                                        continue;
                                    }
                                }
                            }
                            if (!z) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                }
            }
            if (iterable != null) {
                a82 a82VarM6405E = jd1.m6405E();
                Cursor cursorM228T = a91Var.m228T(new n34("SELECT name FROM sqlite_master WHERE type = 'trigger'"));
                while (cursorM228T.moveToNext()) {
                    try {
                        a82VarM6405E.add(cursorM228T.getString(0));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC3062yw.m11776e(cursorM228T, th);
                            throw th2;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                cursorM228T.close();
                ListIterator listIterator = jd1.m6422c(a82VarM6405E).listIterator(0);
                while (true) {
                    x72 x72Var = (x72) listIterator;
                    if (!x72Var.hasNext()) {
                        break;
                    }
                    String str = (String) x72Var.next();
                    str.getClass();
                    if (v74.m10604R0(str, "room_fts_content_sync_", false)) {
                        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((xl2) it2.next()).mo7806a(a91Var);
                }
                C1469g7 c1469g7M6734u = kd1.m6734u(a91Var);
                if (!c1469g7M6734u.f5665b) {
                    a73.m196g(c1469g7M6734u.f5666c, "Migration didn't properly handle: ");
                    return;
                } else {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
                    return;
                }
            }
        }
        ah0 ah0Var2 = this.f3874b;
        if (ah0Var2 != null) {
            if ((i > i2 && ah0Var2.f317k) || !ah0Var2.f316j || ((set = ah0Var2.f318l) != null && set.contains(Integer.valueOf(i)))) {
                z2 = false;
            }
            if (!z2) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Dependency`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkTag`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkName`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Preference`");
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f3875c.f9110b;
                List list = workDatabase_Impl.f1693f;
                if (list != null) {
                    int size = list.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        ((C2441kz) workDatabase_Impl.f1693f.get(i4)).getClass();
                    }
                }
                kd1.m6732n(a91Var);
                return;
            }
        }
        throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    @Override // p000.ia4
    /* JADX INFO: renamed from: b */
    public final void mo3170b(a91 a91Var) {
    }
}
