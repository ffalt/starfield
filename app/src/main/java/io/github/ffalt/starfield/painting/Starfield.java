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

package io.github.ffalt.starfield.painting;

import android.graphics.Canvas;

import io.github.ffalt.starfield.StarfieldOpts;
import io.github.ffalt.starfield.painting.effects.ConstellationCatalog;
import io.github.ffalt.starfield.painting.effects.ConstellationPaint;
import io.github.ffalt.starfield.painting.effects.MeteorsPaint;
import io.github.ffalt.starfield.painting.effects.NebulaPaint;
import io.github.ffalt.starfield.painting.effects.StarsPaint;

public class Starfield {
    private final StarfieldOpts opts;
    private final MeteorsPaint meteorsPaint;
    private final NebulaPaint nebulaPaint;
    private final StarsPaint starsPaint;

    public Starfield(StarfieldOpts opts, ConstellationCatalog constellations) {
        this.opts = opts;
        nebulaPaint = new NebulaPaint(opts);
        starsPaint = new StarsPaint(opts,
                constellations == null ? null : new ConstellationPaint(opts, constellations));
        meteorsPaint = new MeteorsPaint(opts);
        this.init();
    }

    private void init() {
        if (opts.nebulaEnabled) {
            nebulaPaint.init();
        }
        starsPaint.init();
        if (opts.meteorsEnabled) {
            meteorsPaint.init();
        }
    }

    public void move() {
        if (opts.nebulaEnabled) {
            nebulaPaint.move();
        }
        starsPaint.move();
        if (opts.meteorsEnabled) {
            meteorsPaint.move();
        }
    }

    public void draw(Canvas c) {
        if (opts.nebulaEnabled) {
            nebulaPaint.draw(c);
        }
        starsPaint.draw(c);
        if (opts.meteorsEnabled) {
            meteorsPaint.draw(c);
        }
    }

    public void setOffsets(float diffX, float diffY) {
        starsPaint.setOffsets(diffX, diffY);
        if (opts.nebulaEnabled) {
            nebulaPaint.setOffsets(diffX, diffY);
        }
    }

    public void clearScreenOffsets() {
        starsPaint.clearScreenOffsets();
        if (opts.nebulaEnabled) {
            nebulaPaint.clearScreenOffsets();
        }
    }

    public void clearOffsets() {
        starsPaint.clearOffsets();
        if (opts.nebulaEnabled) {
            nebulaPaint.clearOffsets();
        }
    }

    public void setTilt(float tiltX, float tiltY) {
        starsPaint.setTilt(tiltX, tiltY);
        if (opts.nebulaEnabled) {
            nebulaPaint.setTilt(tiltX, tiltY);
        }
    }

    public void setSpeedModifier(float mod) {
        this.starsPaint.setSpeedModifier(mod);
        if (opts.nebulaEnabled) {
            this.nebulaPaint.setSpeedModifier(mod);
        }
        if (opts.meteorsEnabled) {
            this.meteorsPaint.setSpeedModifier(mod);
        }
    }
}
