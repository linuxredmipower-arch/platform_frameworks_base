/*
 * Copyright (C) 2026 Miku UI
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.wm.shell.startingsurface;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;

/**
 * Reads the Launcher-selected adaptive icon mask for the splash screen.
 *
 * <p>Launcher owns the per-user icon shape setting; WM Shell only needs the
 * resulting path so the splash icon uses the same mask.  The framework
 * {@code config_icon_mask} remains the fallback, which keeps this a soft
 * dependency: if Launcher has never written the setting, splash behavior is
 * unchanged.
 */
final class IconMaskProvider {
    /** Keep in sync with ThemeManager.ICON_MASK_SETTING in Launcher3. */
    static final String SETTING_KEY = "miku_icon_mask";

    private IconMaskProvider() {
    }

    static String getMaskPath(Context context) {
        try {
            final String path = Settings.Secure.getString(
                    context.getContentResolver(), SETTING_KEY);
            return TextUtils.isEmpty(path) ? null : path;
        } catch (Exception e) {
            return null;
        }
    }
}
