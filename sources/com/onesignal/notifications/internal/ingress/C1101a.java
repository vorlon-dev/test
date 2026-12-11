package com.onesignal.notifications.internal.ingress;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.media3.extractor.text.ttml.TtmlNode;
import p000.C0522cg;
import p000.rw1;
import p000.si0;
import p000.sw1;

/* JADX INFO: renamed from: com.onesignal.notifications.internal.ingress.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1101a extends SQLiteOpenHelper {
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a */
    public static volatile C1101a f3080a;

    private C1101a(Context context) {
        super(context.getApplicationContext(), "OneSignalIngress.db", (SQLiteDatabase.CursorFactory) null, 2);
    }

    /* JADX INFO: renamed from: b */
    public final void m2623b(String str) {
        str.getClass();
        getWritableDatabase().delete("notification_ingress", "id = ?", new String[]{str});
    }

    /* JADX INFO: renamed from: i */
    public final void m2624i(sw1 sw1Var) {
        ContentValues contentValues = new ContentValues();
        String str = sw1Var.f15720a;
        contentValues.put(TtmlNode.ATTR_ID, str);
        rw1 rw1Var = sw1Var.f15721b;
        if (rw1Var == null) {
            C0522cg.m1952l("Required value was null.");
            return;
        }
        contentValues.put("kind", rw1Var.name());
        contentValues.put("action", sw1Var.f15722c);
        contentValues.put("payload", sw1Var.f15723d);
        contentValues.put("created_at", Long.valueOf(sw1Var.f15724e));
        contentValues.put("attempt_count", Integer.valueOf(sw1Var.f15725f));
        if (getWritableDatabase().insertWithOnConflict("notification_ingress", null, contentValues, 4) == -1) {
            contentValues.remove("created_at");
            contentValues.remove("attempt_count");
            if (getWritableDatabase().update("notification_ingress", contentValues, "id = ?", new String[]{str}) == 1) {
                return;
            }
            C0522cg.m1953m("Unable to update notification ingress");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL("CREATE TABLE notification_ingress (\n    id TEXT PRIMARY KEY,\n    kind TEXT NOT NULL,\n    action TEXT,\n    payload TEXT NOT NULL,\n    created_at INTEGER NOT NULL,\n    attempt_count INTEGER NOT NULL DEFAULT 0\n)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        if (i < 2) {
            sQLiteDatabase.execSQL("ALTER TABLE notification_ingress ADD COLUMN attempt_count INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.ingress.a$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class a {
        public /* synthetic */ a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1101a m2625a(Context context) {
            C1101a c1101a;
            context.getClass();
            C1101a c1101a2 = C1101a.f3080a;
            if (c1101a2 != null) {
                return c1101a2;
            }
            synchronized (this) {
                c1101a = C1101a.f3080a;
                if (c1101a == null) {
                    c1101a = new C1101a(context, null);
                    C1101a.f3080a = c1101a;
                }
            }
            return c1101a;
        }

        private a() {
        }
    }

    public /* synthetic */ C1101a(Context context, si0 si0Var) {
        this(context);
    }
}
