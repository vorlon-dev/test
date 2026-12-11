package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pr5 extends wq5 {

    /* JADX INFO: renamed from: e */
    public static final String[] f13601e = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* JADX INFO: renamed from: c */
    public final nj5 f13602c;

    /* JADX INFO: renamed from: d */
    public boolean f13603d;

    public pr5(gu5 gu5Var) {
        super(gu5Var);
        this.f13602c = new nj5(this, ((gu5) this.f19021a).f6165a);
    }

    @Override // p000.wq5
    /* JADX INFO: renamed from: R */
    public final boolean mo93R() {
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final void m8933S() {
        int iDelete;
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        try {
            SQLiteDatabase sQLiteDatabaseM8935U = m8935U();
            if (sQLiteDatabaseM8935U == null || (iDelete = sQLiteDatabaseM8935U.delete("messages", null, null)) <= 0) {
                return;
            }
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12036b(Integer.valueOf(iDelete), "Reset local analytics data. records");
        } catch (SQLiteException e) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12036b(e, "Error resetting local analytics data. error");
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f A[PHI: r4
  0x006f: PHI (r4v4 int) = (r4v1 int), (r4v2 int), (r4v1 int) binds: [B:32:0x0080, B:28:0x006d, B:25:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: T */
    public final void m8934T() {
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        if (!this.f13603d && gu5Var.f6165a.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i = 5;
            for (int i2 = 0; i2 < 5; i2++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabaseM8935U = m8935U();
                        if (sQLiteDatabaseM8935U == null) {
                            this.f13603d = true;
                            return;
                        }
                        sQLiteDatabaseM8935U.beginTransaction();
                        sQLiteDatabaseM8935U.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                        sQLiteDatabaseM8935U.setTransactionSuccessful();
                        sQLiteDatabaseM8935U.endTransaction();
                        sQLiteDatabaseM8935U.close();
                        return;
                    } catch (SQLiteException e) {
                        if (0 != 0) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th) {
                                if (0 != 0) {
                                    sQLiteDatabase.close();
                                }
                                throw th;
                            }
                        }
                        cs5 cs5Var = gu5Var.f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3248f.m12036b(e, "Error deleting app launch break from local database");
                        this.f13603d = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i);
                    i += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e2) {
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12036b(e2, "Error deleting app launch break from local database");
                    this.f13603d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            cs5 cs5Var3 = gu5Var.f6170f;
            gu5.m4323m(cs5Var3);
            cs5Var3.f3251x.m12035a("Error deleting app launch break from local database in reasonable time");
        }
    }

    /* JADX INFO: renamed from: U */
    public final SQLiteDatabase m8935U() {
        if (this.f13603d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f13602c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f13603d = true;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:73:0x0120 A[Catch: all -> 0x0154, TRY_ENTER, TryCatch #10 {all -> 0x0154, blocks: (B:30:0x0088, B:32:0x008e, B:43:0x00ae, B:45:0x00cf, B:47:0x00d8, B:49:0x00de, B:59:0x00f8, B:73:0x0120, B:75:0x0126, B:76:0x0129, B:93:0x015b, B:83:0x0144), top: B:109:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0139  */
    /* JADX WARN: Code duplicated, block: B:86:0x014b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0150 A[PHI: r8 r10 r17
  0x0150: PHI (r8v5 int) = (r8v3 int), (r8v3 int), (r8v6 int) binds: [B:79:0x013c, B:96:0x016d, B:87:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r10v7 android.database.sqlite.SQLiteDatabase) = 
  (r10v5 android.database.sqlite.SQLiteDatabase)
  (r10v6 android.database.sqlite.SQLiteDatabase)
  (r10v8 android.database.sqlite.SQLiteDatabase)
 binds: [B:79:0x013c, B:96:0x016d, B:87:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r17v7 boolean) = (r17v4 boolean), (r17v5 boolean), (r17v8 boolean) binds: [B:79:0x013c, B:96:0x016d, B:87:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x016a  */
    /* JADX INFO: renamed from: V */
    public final boolean m8936V(int i, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseM8935U;
        boolean z;
        boolean z2;
        Cursor cursorRawQuery;
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        boolean z3 = false;
        z3 = false;
        if (!this.f13603d) {
            fh5 fh5Var = gu5Var.f6168d;
            cs5 cs5Var = gu5Var.f6170f;
            sq5 sq5Var = tq5.f16382W0;
            Cursor cursor = null;
            cursor = null;
            t56 t56VarM6577S = fh5Var.m3630Z(null, sq5Var) ? gu5Var.m4333r().m6577S(null) : null;
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(i));
            contentValues.put("entry", bArr);
            if (gu5Var.f6168d.m3630Z(null, sq5Var) && t56VarM6577S != null) {
                contentValues.put("app_version", t56VarM6577S.f15897c);
                contentValues.put("app_version_int", Long.valueOf(t56VarM6577S.f15904y));
            }
            int i2 = 5;
            int i3 = 0;
            for (int i4 = 5; i3 < i4; i4 = 5) {
                try {
                    sQLiteDatabaseM8935U = m8935U();
                    if (sQLiteDatabaseM8935U == null) {
                        this.f13603d = true;
                    } else {
                        try {
                            sQLiteDatabaseM8935U.beginTransaction();
                            cursorRawQuery = sQLiteDatabaseM8935U.rawQuery("select count(1) from messages", null);
                            long j = 0;
                            if (cursorRawQuery != null) {
                                try {
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            j = cursorRawQuery.getLong(z3 ? 1 : 0);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorRawQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseM8935U != null) {
                                            sQLiteDatabaseM8935U.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteDatabaseLockedException unused) {
                                    z = z3 ? 1 : 0;
                                    SystemClock.sleep(i2);
                                    i2 += 20;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM8935U != null) {
                                        sQLiteDatabaseM8935U.close();
                                    }
                                    i3++;
                                    z3 = z;
                                } catch (SQLiteFullException e) {
                                    e = e;
                                    z = z3 ? 1 : 0;
                                    gu5.m4323m(cs5Var);
                                    cs5Var.f3248f.m12036b(e, "Error writing entry; local database full");
                                    this.f13603d = true;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM8935U != null) {
                                        sQLiteDatabaseM8935U.close();
                                    }
                                    i3++;
                                    z3 = z;
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    z = z3 ? 1 : 0;
                                    z2 = true;
                                    if (sQLiteDatabaseM8935U != null) {
                                        sQLiteDatabaseM8935U.endTransaction();
                                    }
                                    gu5.m4323m(cs5Var);
                                    cs5Var.f3248f.m12036b(e, "Error writing entry to local database");
                                    this.f13603d = z2;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM8935U != null) {
                                        sQLiteDatabaseM8935U.close();
                                    }
                                    i3++;
                                    z3 = z;
                                }
                            }
                            if (j >= SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) {
                                gu5.m4323m(cs5Var);
                                cs5Var.f3248f.m12035a("Data loss, local db full");
                                long j2 = 100001 - j;
                                long jDelete = sQLiteDatabaseM8935U.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                if (jDelete != j2) {
                                    gu5.m4323m(cs5Var);
                                    zr5 zr5Var = cs5Var.f3248f;
                                    z = z3 ? 1 : 0;
                                    try {
                                        try {
                                            z2 = true;
                                            try {
                                                zr5Var.m12038d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                            } catch (SQLiteFullException e3) {
                                                e = e3;
                                                gu5.m4323m(cs5Var);
                                                cs5Var.f3248f.m12036b(e, "Error writing entry; local database full");
                                                this.f13603d = true;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabaseM8935U != null) {
                                                    sQLiteDatabaseM8935U.close();
                                                }
                                                i3++;
                                                z3 = z;
                                            } catch (SQLiteException e4) {
                                                e = e4;
                                                if (sQLiteDatabaseM8935U != null) {
                                                    sQLiteDatabaseM8935U.endTransaction();
                                                }
                                                gu5.m4323m(cs5Var);
                                                cs5Var.f3248f.m12036b(e, "Error writing entry to local database");
                                                this.f13603d = z2;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabaseM8935U != null) {
                                                    sQLiteDatabaseM8935U.close();
                                                }
                                                i3++;
                                                z3 = z;
                                            }
                                        } catch (SQLiteDatabaseLockedException unused2) {
                                            SystemClock.sleep(i2);
                                            i2 += 20;
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            if (sQLiteDatabaseM8935U != null) {
                                                sQLiteDatabaseM8935U.close();
                                            }
                                            i3++;
                                            z3 = z;
                                        }
                                    } catch (SQLiteFullException e5) {
                                        e = e5;
                                        gu5.m4323m(cs5Var);
                                        cs5Var.f3248f.m12036b(e, "Error writing entry; local database full");
                                        this.f13603d = true;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseM8935U != null) {
                                            sQLiteDatabaseM8935U.close();
                                        }
                                        i3++;
                                        z3 = z;
                                    } catch (SQLiteException e6) {
                                        e = e6;
                                        z2 = true;
                                        if (sQLiteDatabaseM8935U != null && sQLiteDatabaseM8935U.inTransaction()) {
                                            sQLiteDatabaseM8935U.endTransaction();
                                        }
                                        gu5.m4323m(cs5Var);
                                        cs5Var.f3248f.m12036b(e, "Error writing entry to local database");
                                        this.f13603d = z2;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseM8935U != null) {
                                            sQLiteDatabaseM8935U.close();
                                        }
                                        i3++;
                                        z3 = z;
                                    }
                                } else {
                                    z = z3 ? 1 : 0;
                                    z2 = true;
                                }
                            } else {
                                z = z3 ? 1 : 0;
                                z2 = true;
                            }
                            sQLiteDatabaseM8935U.insertOrThrow("messages", null, contentValues);
                            sQLiteDatabaseM8935U.setTransactionSuccessful();
                            sQLiteDatabaseM8935U.endTransaction();
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            sQLiteDatabaseM8935U.close();
                            return z2;
                        } catch (SQLiteDatabaseLockedException unused3) {
                            z = z3 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteFullException e7) {
                            e = e7;
                            z = z3 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteException e8) {
                            e = e8;
                            z = z3 ? 1 : 0;
                            z2 = true;
                            cursorRawQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused4) {
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseM8935U = null;
                    cursorRawQuery = null;
                } catch (SQLiteFullException e9) {
                    e = e9;
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseM8935U = null;
                    cursorRawQuery = null;
                } catch (SQLiteException e10) {
                    e = e10;
                    z = z3 ? 1 : 0;
                    z2 = true;
                    sQLiteDatabaseM8935U = null;
                    cursorRawQuery = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabaseM8935U = null;
                }
            }
            boolean z4 = z3 ? 1 : 0;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12035a("Failed to write entry to local database");
            return z4;
        }
        return z3;
    }
}
