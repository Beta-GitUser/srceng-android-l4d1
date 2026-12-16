package me.nillerusr;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/**
 * Android 15+ draws apps edge-to-edge by default (enforced for targetSdk 35+).
 * These screens are normal windowed UI, so keep their content clear of the
 * system bars and display cutout.
 */
public class UiHelper {
	public static void applySystemBarInsets(Activity activity) {
		if (Build.VERSION.SDK_INT < 30)
			return;

		final View content = activity.findViewById(android.R.id.content);
		content.setBackgroundColor(0xFF000000);
		content.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
			@Override
			public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
				Insets bars = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
				v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
				return insets;
			}
		});
	}
}
