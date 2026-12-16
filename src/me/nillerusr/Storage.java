package me.nillerusr;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;

/**
 * Storage access helpers for Android 10 through Android 16.
 *
 * Android 10: legacy storage with the runtime WRITE_EXTERNAL_STORAGE permission.
 * Android 11+: the game data lives in a plain folder on shared storage
 * (/sdcard/srceng), which needs "All files access" (MANAGE_EXTERNAL_STORAGE).
 * That toggle is granted from the system settings screen, no computer needed.
 */
public class Storage {
	public static final int REQUEST_STORAGE = 43;

	public static boolean hasStorageAccess(Context context) {
		if (Build.VERSION.SDK_INT >= 30)
			return Environment.isExternalStorageManager();
		return context.checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
	}

	public static void requestStorageAccess(Activity activity, int requestCode) {
		if (Build.VERSION.SDK_INT >= 30) {
			Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,
					Uri.parse("package:" + activity.getPackageName()));
			try {
				activity.startActivity(intent);
			} catch (Exception e) {
				try {
					activity.startActivity(new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION));
				} catch (Exception ignored) {
				}
			}
		} else {
			activity.requestPermissions(new String[] { Manifest.permission.WRITE_EXTERNAL_STORAGE }, requestCode);
		}
	}
}
