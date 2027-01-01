/*
 * Starfield - Android Live Wallpaper
 * Copyright (C) 2024 https://github.com/ffalt
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 * --
 *
 * The license text is available at: http://www.gnu.org/licenses/gpl-3.0.html
 *
 * If you use Starfield in your own project or redistribute a modified version,
 * ffalt would be happy to hear about it, but this is not required.
 *
 * If you would like to use Starfield under different terms, for example in a
 * closed-source application, contact ffalt at
 * https://github.com/ffalt/starfield
 */

package io.github.ffalt.starfield.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceManager;

import io.github.ffalt.starfield.R;
import io.github.ffalt.starfield.StarfieldOpts;
import io.github.ffalt.starfield.StarfieldPrefs;

public class StarfieldPreferencesFragment extends PreferenceFragmentCompat {
    public static final String RESET_PREFERENCE_KEY = "reset";
    private static final String RESET_DIALOG_TAG = "reset_dialog";
    public Preference minVPref;
    public Preference maxVPref;

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        PreferenceManager preferenceManager = getPreferenceManager();
        preferenceManager.setStorageDeviceProtected();
        preferenceManager.setSharedPreferencesName(StarfieldPrefs.SHARED_PREFS_NAME);
        setPreferencesFromResource(R.xml.preferences, rootKey);
        minVPref = findPreference(StarfieldPrefs.SHARED_PREFS_MIN_V);
        maxVPref = findPreference(StarfieldPrefs.SHARED_PREFS_MAX_V);
        Activity parent = getActivity();
        if (parent != null) {
            SharedPreferences prefs = StarfieldOpts.getPreferences(parent);
            Resources res = parent.getResources();
            if (minVPref != null) {
                minVPref.setOnPreferenceChangeListener((preference, newValue) -> {
                    int minV = (int) newValue;
                    int maxV = prefs.getInt(StarfieldPrefs.SHARED_PREFS_MAX_V, res.getInteger(R.integer.max_v_default));
                    updateVLabels(minV, maxV);
                    return true;
                });
            }
            if (maxVPref != null) {
                maxVPref.setOnPreferenceChangeListener((preference, newValue) -> {
                    int minV = prefs.getInt(StarfieldPrefs.SHARED_PREFS_MIN_V, res.getInteger(R.integer.min_v_default));
                    int maxV = (int) newValue;
                    updateVLabels(minV, maxV);
                    return true;
                });
            }
            Preference meteorPref = findPreference(StarfieldPrefs.SHARED_PREFS_METEORS_PROBABILITY);
            if (meteorPref != null) {
                meteorPref.setOnPreferenceChangeListener((preference, newValue) -> {
                    updateMeteorSummary(preference, (int) newValue);
                    return true;
                });
                updateMeteorSummary(meteorPref, prefs.getInt(StarfieldPrefs.SHARED_PREFS_METEORS_PROBABILITY,
                        res.getInteger(R.integer.meteor_spawn_probability_default)));
            }
            updateVLabels(prefs.getInt(StarfieldPrefs.SHARED_PREFS_MIN_V, res.getInteger(R.integer.min_v_default)),
                    prefs.getInt(StarfieldPrefs.SHARED_PREFS_MAX_V, res.getInteger(R.integer.max_v_default)));
        }
    }

    @Override
    public boolean onPreferenceTreeClick(@NonNull Preference preference) {
        if (RESET_PREFERENCE_KEY.equals(preference.getKey())) {
            askForResetPreference();
            return true;
        }
        return super.onPreferenceTreeClick(preference);
    }

    private void updateVLabels(int minV, int maxV) {
        if (minV > maxV) {
            minVPref.setTitle(getString(R.string.settings_max_speed));
            maxVPref.setTitle(getString(R.string.settings_min_speed));
        } else {
            minVPref.setTitle(getString(R.string.settings_min_speed));
            maxVPref.setTitle(getString(R.string.settings_max_speed));
        }
    }

    private void updateMeteorSummary(Preference preference, int probability) {
        int seconds = StarfieldOpts.averageSecondsBetweenMeteors(probability);
        String interval = MeasureFormat.getInstance(getResources().getConfiguration().getLocales().get(0), MeasureFormat.FormatWidth.SHORT)
                .format(new Measure(seconds, MeasureUnit.SECOND));
        preference.setSummary(getString(R.string.settings_meteor_spawn_probability_summary, interval));
    }

    public void askForResetPreference() {
        new ResetDialogFragment().show(getChildFragmentManager(), RESET_DIALOG_TAG);
    }

    public void resetPreference() {
        Activity parent = getActivity();
        if (parent == null) {
            return;
        }
        SharedPreferences prefs = StarfieldOpts.getPreferences(parent);
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.apply();
        parent.finish();
        startActivity(parent.getIntent());
    }

    public static class ResetDialogFragment extends DialogFragment {
        @NonNull
        @Override
        public Dialog onCreateDialog(Bundle savedInstanceState) {
            return new AlertDialog.Builder(requireContext())
                    .setTitle(R.string.reset_settings_title)
                    .setMessage(R.string.reset_settings_confirmation)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton(R.string.yes, (dialog, whichButton) ->
                            ((StarfieldPreferencesFragment) requireParentFragment()).resetPreference())
                    .setNegativeButton(R.string.no, null)
                    .create();
        }
    }
}
