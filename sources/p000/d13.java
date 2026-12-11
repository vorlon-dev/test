package p000;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class d13 extends SQLiteOpenHelper {
    public static final C1296a Companion = new C1296a(null);

    /* JADX INFO: renamed from: b */
    public static final Object f3377b = new Object();

    /* JADX INFO: renamed from: c */
    public static final String[] f3378c = {"CREATE INDEX notification_notification_id_idx ON notification(notification_id); ", "CREATE INDEX notification_android_notification_id_idx ON notification(android_notification_id); ", "CREATE INDEX notification_group_id_idx ON notification(group_id); ", "CREATE INDEX notification_collapse_id_idx ON notification(collapse_id); ", "CREATE INDEX notification_created_time_idx ON notification(created_time); ", "CREATE INDEX notification_expire_time_idx ON notification(expire_time); "};

    /* JADX INFO: renamed from: a */
    public final h83 f3379a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d13(h83 h83Var, Context context, int i) {
        super(context, "OneSignal.db", (SQLiteDatabase.CursorFactory) null, i);
        h83Var.getClass();
        this.f3379a = h83Var;
    }

    /* JADX INFO: renamed from: Q */
    public static void m2844Q(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL(str);
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: L */
    public final synchronized void m2845L(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 2 && i2 >= 2) {
            try {
                m2844Q(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN collapse_id TEXT;");
                m2844Q(sQLiteDatabase, "CREATE INDEX notification_group_id_idx ON notification(group_id); ");
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i < 3 && i2 >= 3) {
            m2844Q(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN expire_time TIMESTAMP;");
            m2844Q(sQLiteDatabase, "UPDATE notification SET expire_time = created_time + 259200;");
            m2844Q(sQLiteDatabase, "CREATE INDEX notification_expire_time_idx ON notification(expire_time); ");
        }
        if (i < 4 && i2 >= 4) {
            m2844Q(sQLiteDatabase, "CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_ids TEXT,name TEXT,session TEXT,params TEXT,timestamp TIMESTAMP);");
        }
        if (i < 5 && i2 >= 5) {
            m2844Q(sQLiteDatabase, "CREATE TABLE cached_unique_outcome_notification (_id INTEGER PRIMARY KEY,notification_id TEXT,name TEXT);");
            m2847T(sQLiteDatabase);
        }
        if (i == 5 && i2 >= 6) {
            m2847T(sQLiteDatabase);
        }
        if (i < 7 && i2 >= 7) {
            m2844Q(sQLiteDatabase, "CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
        }
        if (i < 8 && i2 >= 8) {
            synchronized (this) {
                this.f3379a.getClass();
                h83.m4446b(sQLiteDatabase);
                this.f3379a.getClass();
                h83.m4445a(sQLiteDatabase);
            }
        }
        if (i < 9 && i2 >= 9) {
            this.f3379a.getClass();
            try {
                try {
                    sQLiteDatabase.execSQL("BEGIN TRANSACTION;");
                    sQLiteDatabase.execSQL("ALTER TABLE outcome ADD COLUMN session_time INTEGER DEFAULT 1;");
                } catch (SQLiteException e) {
                    e.printStackTrace();
                }
                sQLiteDatabase.execSQL("COMMIT;");
            } catch (Throwable th2) {
                sQLiteDatabase.execSQL("COMMIT;");
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final int m2846S(String str, ContentValues contentValues, String str2, String[] strArr) {
        String str3;
        String str4;
        contentValues.getClass();
        String string = contentValues.toString();
        string.getClass();
        int iUpdate = 0;
        if (string.length() == 0) {
            return 0;
        }
        synchronized (f3377b) {
            SQLiteDatabase sQLiteDatabaseM2850o = m2850o();
            try {
                try {
                    sQLiteDatabaseM2850o.beginTransaction();
                    iUpdate = sQLiteDatabaseM2850o.update(str, contentValues, str2, strArr);
                    sQLiteDatabaseM2850o.setTransactionSuccessful();
                    try {
                        sQLiteDatabaseM2850o.endTransaction();
                    } catch (SQLiteException e) {
                        e = e;
                        str4 = "Error closing transaction! ";
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, str4, e);
                    } catch (IllegalStateException e2) {
                        e = e2;
                        str3 = "Error closing transaction! ";
                        qd2 qd2Var2 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, str3, e);
                    }
                } catch (Throwable th) {
                    try {
                        sQLiteDatabaseM2850o.endTransaction();
                    } catch (SQLiteException e3) {
                        qd2 qd2Var3 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Error closing transaction! ", e3);
                    } catch (IllegalStateException e4) {
                        qd2 qd2Var4 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Error closing transaction! ", e4);
                    }
                    throw th;
                }
            } catch (SQLiteException e5) {
                String str5 = "Error updating on table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr;
                qd2 qd2Var5 = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, str5, e5);
                try {
                    sQLiteDatabaseM2850o.endTransaction();
                } catch (SQLiteException e6) {
                    e = e6;
                    str4 = "Error closing transaction! ";
                    qd2.m9188c(gc2.ERROR, str4, e);
                } catch (IllegalStateException e7) {
                    e = e7;
                    str3 = "Error closing transaction! ";
                    qd2.m9188c(gc2.ERROR, str3, e);
                }
            } catch (IllegalStateException e8) {
                String str6 = "Error under update transaction under table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr;
                qd2 qd2Var6 = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, str6, e8);
                try {
                    sQLiteDatabaseM2850o.endTransaction();
                } catch (SQLiteException e9) {
                    e = e9;
                    str4 = "Error closing transaction! ";
                    qd2.m9188c(gc2.ERROR, str4, e);
                } catch (IllegalStateException e10) {
                    e = e10;
                    str3 = "Error closing transaction! ";
                    qd2.m9188c(gc2.ERROR, str3, e);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        return iUpdate;
    }

    /* JADX INFO: renamed from: T */
    public final void m2847T(SQLiteDatabase sQLiteDatabase) {
        this.f3379a.getClass();
        try {
            sQLiteDatabase.execSQL("BEGIN TRANSACTION;");
            sQLiteDatabase.execSQL("CREATE TEMPORARY TABLE outcome_backup(_id,session,notification_ids,name,timestamp);");
            sQLiteDatabase.execSQL("INSERT INTO outcome_backup SELECT _id,session,notification_ids,name,timestamp FROM outcome;");
            sQLiteDatabase.execSQL("DROP TABLE outcome;");
            sQLiteDatabase.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,session TEXT,notification_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT);");
            sQLiteDatabase.execSQL("INSERT INTO outcome (_id,session,notification_ids,name,timestamp, weight) SELECT _id,session,notification_ids,name,timestamp, 0 FROM outcome_backup;");
            sQLiteDatabase.execSQL("DROP TABLE outcome_backup;");
        } catch (SQLiteException e) {
            e.printStackTrace();
        } finally {
            sQLiteDatabase.execSQL("COMMIT;");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2848b(String str, String str2, String[] strArr) {
        String str3;
        String str4;
        synchronized (f3377b) {
            try {
                SQLiteDatabase sQLiteDatabaseM2850o = m2850o();
                try {
                    try {
                        try {
                            sQLiteDatabaseM2850o.beginTransaction();
                            sQLiteDatabaseM2850o.delete(str, str2, strArr);
                            sQLiteDatabaseM2850o.setTransactionSuccessful();
                            try {
                                try {
                                    sQLiteDatabaseM2850o.endTransaction();
                                } catch (IllegalStateException e) {
                                    e = e;
                                    str3 = "Error closing transaction! ";
                                    qd2 qd2Var = qd2.f14085a;
                                    qd2.m9188c(gc2.ERROR, str3, e);
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                str4 = "Error closing transaction! ";
                                qd2 qd2Var2 = qd2.f14085a;
                                qd2.m9188c(gc2.ERROR, str4, e);
                            }
                        } catch (SQLiteException e3) {
                            String str5 = "Error deleting on table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr;
                            qd2 qd2Var3 = qd2.f14085a;
                            qd2.m9188c(gc2.ERROR, str5, e3);
                            try {
                                sQLiteDatabaseM2850o.endTransaction();
                            } catch (SQLiteException e4) {
                                e = e4;
                                str4 = "Error closing transaction! ";
                                qd2.m9188c(gc2.ERROR, str4, e);
                            } catch (IllegalStateException e5) {
                                e = e5;
                                str3 = "Error closing transaction! ";
                                qd2.m9188c(gc2.ERROR, str3, e);
                            }
                        }
                    } catch (IllegalStateException e6) {
                        String str6 = "Error under delete transaction under table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr;
                        qd2 qd2Var4 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, str6, e6);
                        try {
                            sQLiteDatabaseM2850o.endTransaction();
                        } catch (SQLiteException e7) {
                            e = e7;
                            str4 = "Error closing transaction! ";
                            qd2.m9188c(gc2.ERROR, str4, e);
                        } catch (IllegalStateException e8) {
                            e = e8;
                            str3 = "Error closing transaction! ";
                            qd2.m9188c(gc2.ERROR, str3, e);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        sQLiteDatabaseM2850o.endTransaction();
                    } catch (SQLiteException e9) {
                        qd2 qd2Var5 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Error closing transaction! ", e9);
                    } catch (IllegalStateException e10) {
                        qd2 qd2Var6 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Error closing transaction! ", e10);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final SQLiteDatabase m2849i() {
        SQLiteDatabase writableDatabase;
        synchronized (f3377b) {
            try {
                writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
            } catch (SQLiteCantOpenDatabaseException e) {
                throw e;
            } catch (SQLiteDatabaseLockedException e2) {
                throw e2;
            }
        }
        return writableDatabase;
    }

    /* JADX INFO: renamed from: o */
    public final SQLiteDatabase m2850o() {
        SQLiteDatabase sQLiteDatabaseM2849i;
        synchronized (f3377b) {
            int i = 0;
            while (true) {
                try {
                    sQLiteDatabaseM2849i = this.m2849i();
                } catch (SQLiteCantOpenDatabaseException e) {
                    i++;
                    if (i >= 5) {
                        throw e;
                    }
                    SystemClock.sleep(i * 400);
                } catch (SQLiteDatabaseLockedException e2) {
                    i++;
                    if (i >= 5) {
                        throw e2;
                    }
                    SystemClock.sleep(i * 400);
                }
            }
        }
        return sQLiteDatabaseM2849i;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL("CREATE TABLE notification (_id INTEGER PRIMARY KEY,notification_id TEXT,android_notification_id INTEGER,group_id TEXT,collapse_id TEXT,is_summary INTEGER DEFAULT 0,opened INTEGER DEFAULT 0,dismissed INTEGER DEFAULT 0,title TEXT,message TEXT,full_data TEXT,created_time TIMESTAMP DEFAULT (strftime('%s', 'now')),expire_time TIMESTAMP);");
        sQLiteDatabase.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_influence_type TEXT,iam_influence_type TEXT,notification_ids TEXT,iam_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT,session_time INTEGER);");
        sQLiteDatabase.execSQL("CREATE TABLE cached_unique_outcome (_id INTEGER PRIMARY KEY,channel_influence_id TEXT,channel_type TEXT,name TEXT);");
        sQLiteDatabase.execSQL("CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
        for (String str : f3378c) {
            sQLiteDatabase.execSQL(str);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws IOException {
        sQLiteDatabase.getClass();
        qd2.m9189d("SDK version rolled back! Clearing OneSignal.db as it could be in an unexpected state.");
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
        try {
            ArrayList<String> arrayList = new ArrayList(cursorRawQuery.getCount());
            while (cursorRawQuery.moveToNext()) {
                String string = cursorRawQuery.getString(0);
                string.getClass();
                arrayList.add(string);
            }
            for (String str : arrayList) {
                if (!v74.m10604R0(str, "sqlite_", false)) {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
                }
            }
            Unit unit = Unit.INSTANCE;
            cursorRawQuery.close();
            onCreate(sQLiteDatabase);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "OneSignal Database onUpgrade from: " + i + " to: " + i2, null);
        try {
            m2845L(sQLiteDatabase, i, i2);
        } catch (SQLiteException e) {
            qd2.m9188c(gc2.ERROR, "Error in upgrade, migration may have already run! Skipping!", e);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m2851p(String str, ContentValues contentValues) {
        String str2;
        String str3;
        synchronized (f3377b) {
            SQLiteDatabase sQLiteDatabaseM2850o = m2850o();
            try {
                try {
                    sQLiteDatabaseM2850o.beginTransaction();
                    sQLiteDatabaseM2850o.insert(str, null, contentValues);
                    sQLiteDatabaseM2850o.setTransactionSuccessful();
                    try {
                        sQLiteDatabaseM2850o.endTransaction();
                    } catch (SQLiteException e) {
                        e = e;
                        str3 = "Error closing transaction! ";
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, str3, e);
                    } catch (IllegalStateException e2) {
                        e = e2;
                        str2 = "Error closing transaction! ";
                        qd2 qd2Var2 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, str2, e);
                    }
                } catch (SQLiteException e3) {
                    String str4 = "Error inserting on table: " + str + " with nullColumnHack: null and values: " + contentValues;
                    qd2 qd2Var3 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, str4, e3);
                    try {
                        sQLiteDatabaseM2850o.endTransaction();
                    } catch (SQLiteException e4) {
                        e = e4;
                        str3 = "Error closing transaction! ";
                        qd2.m9188c(gc2.ERROR, str3, e);
                    } catch (IllegalStateException e5) {
                        e = e5;
                        str2 = "Error closing transaction! ";
                        qd2.m9188c(gc2.ERROR, str2, e);
                    }
                } catch (IllegalStateException e6) {
                    String str5 = "Error under inserting transaction under table: " + str + " with nullColumnHack: null and values: " + contentValues;
                    qd2 qd2Var4 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, str5, e6);
                    try {
                        sQLiteDatabaseM2850o.endTransaction();
                    } catch (SQLiteException e7) {
                        e = e7;
                        str3 = "Error closing transaction! ";
                        qd2.m9188c(gc2.ERROR, str3, e);
                    } catch (IllegalStateException e8) {
                        e = e8;
                        str2 = "Error closing transaction! ";
                        qd2.m9188c(gc2.ERROR, str2, e);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    sQLiteDatabaseM2850o.endTransaction();
                } catch (SQLiteException e9) {
                    qd2 qd2Var5 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, "Error closing transaction! ", e9);
                } catch (IllegalStateException e10) {
                    qd2 qd2Var6 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, "Error closing transaction! ", e10);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m2852z(ContentValues contentValues) {
        String str;
        String str2;
        synchronized (f3377b) {
            SQLiteDatabase sQLiteDatabaseM2850o = m2850o();
            try {
                try {
                    try {
                        sQLiteDatabaseM2850o.beginTransaction();
                        sQLiteDatabaseM2850o.insertOrThrow("notification", null, contentValues);
                        sQLiteDatabaseM2850o.setTransactionSuccessful();
                        try {
                            sQLiteDatabaseM2850o.endTransaction();
                        } catch (SQLiteException e) {
                            e = e;
                            str2 = "Error closing transaction! ";
                            qd2 qd2Var = qd2.f14085a;
                            qd2.m9188c(gc2.ERROR, str2, e);
                        } catch (IllegalStateException e2) {
                            e = e2;
                            str = "Error closing transaction! ";
                            qd2 qd2Var2 = qd2.f14085a;
                            qd2.m9188c(gc2.ERROR, str, e);
                        }
                    } catch (IllegalStateException e3) {
                        qd2 qd2Var3 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Error under inserting or throw transaction under table: notification with nullColumnHack: null and values: " + contentValues, e3);
                        try {
                            sQLiteDatabaseM2850o.endTransaction();
                        } catch (SQLiteException e4) {
                            e = e4;
                            str2 = "Error closing transaction! ";
                            qd2.m9188c(gc2.ERROR, str2, e);
                        } catch (IllegalStateException e5) {
                            e = e5;
                            str = "Error closing transaction! ";
                            qd2.m9188c(gc2.ERROR, str, e);
                        }
                    }
                } catch (SQLiteException e6) {
                    qd2 qd2Var4 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, "Error inserting or throw on table: notification with nullColumnHack: null and values: " + contentValues, e6);
                    try {
                        sQLiteDatabaseM2850o.endTransaction();
                    } catch (SQLiteException e7) {
                        e = e7;
                        str2 = "Error closing transaction! ";
                        qd2.m9188c(gc2.ERROR, str2, e);
                    } catch (IllegalStateException e8) {
                        e = e8;
                        str = "Error closing transaction! ";
                        qd2.m9188c(gc2.ERROR, str, e);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    sQLiteDatabaseM2850o.endTransaction();
                } catch (SQLiteException e9) {
                    qd2 qd2Var5 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, "Error closing transaction! ", e9);
                } catch (IllegalStateException e10) {
                    qd2 qd2Var6 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, "Error closing transaction! ", e10);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d13$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1296a {
        public /* synthetic */ C1296a(si0 si0Var) {
            this();
        }

        private C1296a() {
        }
    }

    public /* synthetic */ d13(h83 h83Var, Context context, int i, int i2, si0 si0Var) {
        this(h83Var, context, (i2 & 4) != 0 ? 9 : i);
    }
}
