package a4;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f1370b;

    private a(Context context) {
        super(context, "custom_contact.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + str + " ( number text primary key , name text, position integer, uDID text, " + HttpConstants.USER_ID + " text, sync_service integer, vip integer, edit_status integer  ) ");
    }

    public static synchronized a c(Context context) {
        try {
            if (f1370b == null) {
                f1370b = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1370b;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    public CustomContact d() throws Throwable {
        Cursor cursorQuery;
        Throwable th;
        SQLiteDatabase readableDatabase;
        CustomContact customContact;
        Exception e7;
        CustomContact customContact2 = null;
        try {
            readableDatabase = f1370b.getReadableDatabase();
            try {
                cursorQuery = readableDatabase.query("custom_contact", null, "vip= 1 or vip= 2 ", null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                customContact = new CustomContact();
                                while (cursorQuery.moveToNext()) {
                                    try {
                                        customContact.u(cursorQuery.getString(cursorQuery.getColumnIndex("name")));
                                        customContact.v(cursorQuery.getString(cursorQuery.getColumnIndex("number")));
                                        customContact.y(cursorQuery.getInt(cursorQuery.getColumnIndex("vip")));
                                        customContact.w(cursorQuery.getInt(cursorQuery.getColumnIndex("position")));
                                    } catch (Exception e8) {
                                        e7 = e8;
                                        L.e("CustomContactHelper", e7);
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (readableDatabase != null) {
                                            readableDatabase.close();
                                        }
                                        return customContact;
                                    }
                                }
                                customContact2 = customContact;
                            }
                        } catch (Exception e9) {
                            customContact = null;
                            e7 = e9;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (readableDatabase != null) {
                            readableDatabase.close();
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                readableDatabase.close();
                return customContact2;
            } catch (Exception e10) {
                customContact = null;
                e7 = e10;
                cursorQuery = null;
            } catch (Throwable th3) {
                cursorQuery = null;
                th = th3;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (readableDatabase != null) {
                    readableDatabase.close();
                }
                throw th;
            }
        } catch (Exception e11) {
            cursorQuery = null;
            customContact = null;
            e7 = e11;
            readableDatabase = null;
        } catch (Throwable th4) {
            cursorQuery = null;
            th = th4;
            readableDatabase = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x004a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.Cursor, android.database.sqlite.SQLiteClosable] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public boolean f(String str) throws Throwable {
        SQLiteDatabase readableDatabase;
        ?? Query = 0;
        Query = 0;
        boolean z6 = false;
        try {
            try {
                readableDatabase = f1370b.getReadableDatabase();
                try {
                    Query = readableDatabase.query("custom_contact", null, "number= ? ", new String[]{str}, null, null, null);
                    if (Query != 0 && Query.getCount() > 0) {
                        z6 = true;
                    }
                    if (Query != 0) {
                        Query.close();
                    }
                } catch (Exception e7) {
                    e = e7;
                    L.e("CustomContactHelper", e);
                    if (Query != 0) {
                        Query.close();
                    }
                    if (readableDatabase != null) {
                    }
                    return z6;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    Query.close();
                }
                if (0 != 0) {
                    Query.close();
                }
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
            readableDatabase = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                Query.close();
            }
            if (0 != 0) {
                Query.close();
            }
            throw th;
        }
        readableDatabase.close();
        return z6;
    }

    public void h(CustomContact customContact, boolean z6) throws Throwable {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                if (f(customContact.l())) {
                    i(customContact.l(), 2);
                } else {
                    SQLiteDatabase writableDatabase = f1370b.getWritableDatabase();
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("name", customContact.getName());
                        contentValues.put("number", customContact.l());
                        contentValues.put("position", Integer.valueOf(customContact.n()));
                        if (z6) {
                            contentValues.put("vip", (Integer) 1);
                        } else {
                            contentValues.put("vip", (Integer) 0);
                        }
                        writableDatabase.insert("custom_contact", null, contentValues);
                        sQLiteDatabase = writableDatabase;
                    } catch (Exception e7) {
                        e = e7;
                        sQLiteDatabase = writableDatabase;
                        L.e("CustomContactHelper", e);
                        if (sQLiteDatabase == null) {
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        sQLiteDatabase = writableDatabase;
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        throw th;
                    }
                }
                if (sQLiteDatabase == null) {
                    return;
                }
            } catch (Exception e8) {
                e = e8;
            }
            sQLiteDatabase.close();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void i(String str, int i7) {
        SQLiteDatabase writableDatabase = null;
        try {
            try {
                writableDatabase = f1370b.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("vip", Integer.valueOf(i7));
                writableDatabase.update("custom_contact", contentValues, "number = ?", new String[]{str});
            } catch (Exception e7) {
                L.e("CustomContactHelper", e7);
                if (writableDatabase == null) {
                    return;
                }
            }
            writableDatabase.close();
        } catch (Throwable th) {
            if (writableDatabase != null) {
                writableDatabase.close();
            }
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase, "custom_contact");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
    }
}
