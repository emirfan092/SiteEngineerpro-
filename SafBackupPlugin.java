package com.haitech.siteengineer;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.UriPermission;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Base64;

import androidx.activity.result.ActivityResult;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* Backup into a folder or file the user picks with Android's own picker (SAF). The permission is kept. */
@CapacitorPlugin(name = "SafBackup")
public class SafBackupPlugin extends Plugin {
    private static final int RW = Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION;

    @PluginMethod
    public void pickFolder(PluginCall call) {
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
        i.addFlags(RW | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        try { startActivityForResult(call, i, "picked"); }
        catch (Exception e) { call.reject("This phone has no folder picker"); }
    }

    @PluginMethod
    public void pickFile(PluginCall call) {
        Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("application/json");
        i.putExtra(Intent.EXTRA_TITLE, call.getString("name", "SiteEngineerPro-backup.json"));
        i.addFlags(RW | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        try { startActivityForResult(call, i, "picked"); }
        catch (Exception e) { call.reject("This phone has no file picker"); }
    }

    @ActivityCallback
    private void picked(PluginCall call, ActivityResult result) {
        if (call == null) return;
        Intent data = result.getData();
        if (result.getResultCode() != Activity.RESULT_OK || data == null || data.getData() == null) {
            call.reject("Cancelled");
            return;
        }
        Uri uri = data.getData();
        try {
            getContext().getContentResolver().takePersistableUriPermission(uri, RW);
        } catch (Exception e) {
            call.reject("This place does not allow permanent access. Choose another one.");
            return;
        }
        boolean tree = "tree".equals(uri.getPathSegments().isEmpty() ? "" : uri.getPathSegments().get(0));
        Uri doc = tree ? DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)) : uri;
        JSObject r = new JSObject();
        r.put("uri", uri.toString());
        r.put("name", displayName(doc));
        call.resolve(r);
    }

    @PluginMethod
    public void writeFolder(PluginCall call) {
        Uri tree = Uri.parse(call.getString("uri", ""));
        String name = call.getString("name", "");
        String data = call.getString("data", "");
        if (!allowed(tree)) { call.reject("Folder access lost", "PERMISSION"); return; }
        List<String[]> existing;
        try { existing = children(tree); }
        catch (Exception e) { call.reject("The folder cannot be opened", "PERMISSION"); return; }
        try {
            ContentResolver cr = getContext().getContentResolver();
            Uri target = null;
            for (String[] c : existing) {
                if (name.equals(c[1])) target = DocumentsContract.buildDocumentUriUsingTree(tree, c[0]);
            }
            if (target == null) {
                Uri parent = DocumentsContract.buildDocumentUriUsingTree(tree, DocumentsContract.getTreeDocumentId(tree));
                target = DocumentsContract.createDocument(cr, parent, "application/json", name);
            }
            if (target == null) throw new Exception("Could not create the file");
            write(target, data);
            call.resolve();
        } catch (SecurityException e) {
            call.reject("Folder access lost", "PERMISSION");
        } catch (Exception e) {
            call.reject(String.valueOf(e.getMessage()));
        }
    }

    @PluginMethod
    public void writeFile(PluginCall call) {
        Uri uri = Uri.parse(call.getString("uri", ""));
        if (!allowed(uri)) { call.reject("File access lost", "PERMISSION"); return; }
        try {
            write(uri, call.getString("data", ""));
            call.resolve();
        } catch (SecurityException e) {
            call.reject("File access lost", "PERMISSION");
        } catch (java.io.FileNotFoundException e) {
            call.reject("The backup file was moved or deleted", "PERMISSION");
        } catch (Exception e) {
            call.reject(String.valueOf(e.getMessage()));
        }
    }

    /* keep only the newest files whose names start with prefix */
    @PluginMethod
    public void prune(PluginCall call) {
        Uri tree = Uri.parse(call.getString("uri", ""));
        String prefix = call.getString("prefix", "SiteEngineerPro-auto-");
        int keep = call.getInt("keep", 7);
        try {
            List<String> names = new ArrayList<>();
            List<String[]> all = children(tree);
            for (String[] c : all) if (c[1] != null && c[1].startsWith(prefix)) names.add(c[1]);
            Collections.sort(names);
            for (int n = 0; n < names.size() - keep; n++) {
                for (String[] c : all) {
                    if (names.get(n).equals(c[1])) {
                        DocumentsContract.deleteDocument(getContext().getContentResolver(),
                                DocumentsContract.buildDocumentUriUsingTree(tree, c[0]));
                        break;
                    }
                }
            }
        } catch (Exception e) {
            /* old files that cannot be removed are left alone */
        }
        call.resolve();
    }

    private boolean allowed(Uri uri) {
        for (UriPermission p : getContext().getContentResolver().getPersistedUriPermissions()) {
            if (p.getUri().equals(uri) && p.isWritePermission()) return true;
        }
        return false;
    }

    private void write(Uri uri, String base64) throws Exception {
        byte[] bytes = Base64.decode(base64, Base64.DEFAULT);
        ContentResolver cr = getContext().getContentResolver();
        OutputStream out;
        try { out = cr.openOutputStream(uri, "rwt"); }
        catch (SecurityException e) { throw e; }
        catch (Exception e) { out = cr.openOutputStream(uri, "wt"); }
        if (out == null) throw new Exception("Could not open the file");
        try (OutputStream o = out) { o.write(bytes); o.flush(); }
    }

    /* each item: document id, display name */
    private List<String[]> children(Uri tree) throws Exception {
        List<String[]> list = new ArrayList<>();
        Uri q = DocumentsContract.buildChildDocumentsUriUsingTree(tree, DocumentsContract.getTreeDocumentId(tree));
        try (Cursor c = getContext().getContentResolver().query(q, new String[]{
                DocumentsContract.Document.COLUMN_DOCUMENT_ID,
                DocumentsContract.Document.COLUMN_DISPLAY_NAME}, null, null, null)) {
            if (c == null) throw new Exception("Cannot read the folder");
            while (c.moveToNext()) list.add(new String[]{c.getString(0), c.getString(1)});
        }
        return list;
    }

    private String displayName(Uri doc) {
        try (Cursor c = getContext().getContentResolver().query(doc,
                new String[]{DocumentsContract.Document.COLUMN_DISPLAY_NAME}, null, null, null)) {
            if (c != null && c.moveToFirst() && c.getString(0) != null) return c.getString(0);
        } catch (Exception e) {
            /* name is only for display */
        }
        return "selected place";
    }
}
