package p000;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nj5 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11202a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xj0 f11203b;

    public nj5(Context context, String str) {
        super(context, true == str.equals("") ? null : str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        int i = this.f11202a;
        xj0 xj0Var = this.f11203b;
        switch (i) {
            case 0:
                qj5 qj5Var = (qj5) xj0Var;
                gu5 gu5Var = (gu5) qj5Var.f19021a;
                gu5 gu5Var2 = (gu5) qj5Var.f19021a;
                gu5Var.getClass();
                C2562nf c2562nf = qj5Var.f14213e;
                if (c2562nf.f11122a != 0) {
                    ((jc4) c2562nf.f11123b).getClass();
                    if (SystemClock.elapsedRealtime() - c2562nf.f11122a < 3600000) {
                        throw new SQLiteException("Database open failed");
                    }
                }
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteException unused) {
                    ((jc4) c2562nf.f11123b).getClass();
                    c2562nf.f11122a = SystemClock.elapsedRealtime();
                    cs5 cs5Var = gu5Var2.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3248f.m12035a("Opening the database failed, dropping and recreating it");
                    if (!gu5Var2.f6165a.getDatabasePath("google_app_measurement.db").delete()) {
                        cs5 cs5Var2 = gu5Var2.f6170f;
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3248f.m12036b("google_app_measurement.db", "Failed to delete corrupted db file");
                    }
                    try {
                        SQLiteDatabase writableDatabase = super.getWritableDatabase();
                        c2562nf.f11122a = 0L;
                        return writableDatabase;
                    } catch (SQLiteException e) {
                        cs5 cs5Var3 = gu5Var2.f6170f;
                        gu5.m4323m(cs5Var3);
                        cs5Var3.f3248f.m12036b(e, "Failed to open freshly created database");
                        throw e;
                    }
                }
            default:
                pr5 pr5Var = (pr5) xj0Var;
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteDatabaseLockedException e2) {
                    throw e2;
                } catch (SQLiteException unused2) {
                    gu5 gu5Var3 = (gu5) pr5Var.f19021a;
                    cs5 cs5Var4 = gu5Var3.f6170f;
                    gu5.m4323m(cs5Var4);
                    cs5Var4.f3248f.m12035a("Opening the local database failed, dropping and recreating it");
                    if (!gu5Var3.f6165a.getDatabasePath("google_app_measurement_local.db").delete()) {
                        cs5 cs5Var5 = gu5Var3.f6170f;
                        gu5.m4323m(cs5Var5);
                        cs5Var5.f3248f.m12036b("google_app_measurement_local.db", "Failed to delete corrupted local db file");
                    }
                    try {
                        return super.getWritableDatabase();
                    } catch (SQLiteException e3) {
                        cs5 cs5Var6 = ((gu5) pr5Var.f19021a).f6170f;
                        gu5.m4323m(cs5Var6);
                        cs5Var6.f3248f.m12036b(e3, "Failed to open local database. Events will bypass local storage");
                        return null;
                    }
                }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        int i = this.f11202a;
        xj0 xj0Var = this.f11203b;
        switch (i) {
            case 0:
                cs5 cs5Var = ((gu5) ((qj5) xj0Var).f19021a).f6170f;
                gu5.m4323m(cs5Var);
                pd6.m8869h0(cs5Var, sQLiteDatabase);
                break;
            default:
                cs5 cs5Var2 = ((gu5) ((pr5) xj0Var).f19021a).f6170f;
                gu5.m4323m(cs5Var2);
                pd6.m8869h0(cs5Var2, sQLiteDatabase);
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        int i3 = this.f11202a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) throws Throwable {
        int i = this.f11202a;
        xj0 xj0Var = this.f11203b;
        switch (i) {
            case 0:
                gu5 gu5Var = (gu5) ((qj5) xj0Var).f19021a;
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                pd6.m8863e0(cs5Var, sQLiteDatabase, "events", "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp", qj5.f14206f);
                cs5 cs5Var2 = gu5Var.f6170f;
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "events_snapshot", "CREATE TABLE IF NOT EXISTS events_snapshot ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, last_bundled_timestamp INTEGER, last_bundled_day INTEGER, last_sampled_complex_event_id INTEGER, last_sampling_rate INTEGER, last_exempt_from_sampling INTEGER, current_session_count INTEGER, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp,last_bundled_timestamp,last_bundled_day,last_sampled_complex_event_id,last_sampling_rate,last_exempt_from_sampling,current_session_count", null);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "conditional_properties", "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active INTEGER NOT NULL, trigger_event_name TEXT, trigger_timeout INTEGER NOT NULL, timed_out_event BLOB,triggered_event BLOB, triggered_timestamp INTEGER NOT NULL, time_to_live INTEGER NOT NULL, expired_event BLOB, PRIMARY KEY (app_id, name)) ;", "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event", null);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "user_attributes", "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,set_timestamp,value", qj5.f14208w);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "apps", "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;", "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp", qj5.f14209x);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "queue", "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,bundle_end_timestamp,data", qj5.f14211z);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "raw_events_metadata", "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));", "app_id,metadata_fingerprint,metadata", null);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "raw_events", "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,name,timestamp,metadata_fingerprint,data", qj5.f14210y);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "event_filters", "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));", "app_id,audience_id,filter_id,event_name,data", qj5.f14201A);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "property_filters", "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));", "app_id,audience_id,filter_id,property_name,data", qj5.f14202B);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "audience_filter_values", "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));", "app_id,audience_id,current_results", null);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "app2", "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));", "app_id,first_open_count", qj5.f14203C);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "main_event_params", "CREATE TABLE IF NOT EXISTS main_event_params ( app_id TEXT NOT NULL, event_id TEXT NOT NULL, children_to_process INTEGER NOT NULL, main_event BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,event_id,children_to_process,main_event", null);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "default_event_params", "CREATE TABLE IF NOT EXISTS default_event_params ( app_id TEXT NOT NULL, parameters BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,parameters", null);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "consent_settings", "CREATE TABLE IF NOT EXISTS consent_settings ( app_id TEXT NOT NULL, consent_state TEXT NOT NULL, PRIMARY KEY (app_id));", "app_id,consent_state", qj5.f14204D);
                ze5.m11973a();
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "trigger_uris", "CREATE TABLE IF NOT EXISTS trigger_uris ( app_id TEXT NOT NULL, trigger_uri TEXT NOT NULL, timestamp_millis INTEGER NOT NULL, source INTEGER NOT NULL);", "app_id,trigger_uri,source,timestamp_millis", qj5.f14205E);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "upload_queue", "CREATE TABLE IF NOT EXISTS upload_queue ( app_id TEXT NOT NULL, upload_uri TEXT NOT NULL, upload_headers TEXT NOT NULL, upload_type INTEGER NOT NULL, measurement_batch BLOB NOT NULL, retry_count INTEGER NOT NULL, creation_timestamp INTEGER NOT NULL );", "app_id,upload_uri,upload_headers,upload_type,measurement_batch,retry_count,creation_timestamp", qj5.f14207v);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "diagnostic_signals", "CREATE TABLE IF NOT EXISTS diagnostic_signals ( app_id TEXT NOT NULL, signal_name TEXT NOT NULL, metadata TEXT NOT NULL, count INTEGER NOT NULL, last_increment_timestamp INTEGER NOT NULL);", "app_id,signal_name,metadata,count,last_increment_timestamp", null);
                gu5.m4323m(cs5Var2);
                pd6.m8863e0(cs5Var2, sQLiteDatabase, "no_data_mode_events", "CREATE TABLE IF NOT EXISTS no_data_mode_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, data BLOB NOT NULL, timestamp_millis INTEGER NOT NULL);", "app_id,name,data,timestamp_millis", null);
                break;
            default:
                cs5 cs5Var3 = ((gu5) ((pr5) xj0Var).f19021a).f6170f;
                gu5.m4323m(cs5Var3);
                pd6.m8863e0(cs5Var3, sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", pr5.f13601e);
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        int i3 = this.f11202a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nj5(pr5 pr5Var, Context context) {
        this(context, "google_app_measurement_local.db");
        this.f11202a = 1;
        this.f11203b = pr5Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nj5(qj5 qj5Var, Context context) {
        this(context, "google_app_measurement.db");
        this.f11202a = 0;
        this.f11203b = qj5Var;
    }

    /* JADX INFO: renamed from: b */
    private final void m7757b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX INFO: renamed from: i */
    private final void m7758i(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX INFO: renamed from: o */
    private final void m7759o(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX INFO: renamed from: p */
    private final void m7760p(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
