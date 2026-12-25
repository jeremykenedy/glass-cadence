package com.jeremykenedy.glasscadence;

import java.util.Arrays;
import java.util.Random;

public final class CadenceTest {
  private static void check(boolean condition) {
    if (!condition) throw new AssertionError();
  }

  public static void main(String[] args) {
    String[] values = new String[CadenceOptions.SCHEMA.length];
    for (int row = 0; row < values.length; row++) values[row] = CadenceOptions.SCHEMA[row][2];
    CadenceOptions defaults = new CadenceOptions(values, new Random(1), false);
    check(
        defaults.palette == 0
            && defaults.density == 1
            && defaults.speed == 1
            && defaults.brightness == 1);
    check(!CadenceOptions.supported(null, "random"));
    check(!CadenceOptions.supported("palette", null));
    check(!CadenceOptions.supported("palette", "invalid"));
    check(!CadenceOptions.supported("randomize_all", "random"));
    check(CadenceOptions.supported("randomize_all", "true"));
    check(CadenceOptions.supported("randomize_all", "false"));
    for (int row = 0; row < values.length; row++) {
      String[] spec = CadenceOptions.SCHEMA[row];
      check(CadenceOptions.row(spec[0]) == row);
      for (int option = 3; option < spec.length; option++) {
        values[row] = spec[option];
        check(CadenceOptions.supported(spec[0], values[row]));
        CadenceOptions resolved = new CadenceOptions(values, new Random(1), false);
        check(resolved.speed > 0 && resolved.brightness > 0);
      }
      values[row] = null;
      CadenceOptions fallback = new CadenceOptions(values, new Random(1), false);
      check(fallback.speed > 0);
      values[row] = spec[2];
      check(CadenceOptions.supported(spec[0], "random"));
    }
    Arrays.fill(values, "random");

    values[4] = "on";
    values[5] = CadenceOptions.SCHEMA[5][4];
    CadenceOptions custom = new CadenceOptions(values, new Random(0), false);
    check(custom.reflections && !custom.wave);
    values[4] = "off";
    values[5] = CadenceOptions.SCHEMA[5][3];
    custom = new CadenceOptions(values, new Random(0), false);
    check(!custom.reflections && custom.wave);
    boolean slow = false, fast = false;
    for (int seed = 0; seed < 100; seed++) {
      CadenceOptions opts = new CadenceOptions(values, new Random(seed * 73), seed % 2 == 0);
      check(opts.palette >= 0 && opts.palette <= 2 && opts.density >= 0 && opts.density <= 2);
      slow |= opts.speed < 1;
      fast |= opts.speed > 1;
    }
    check(slow && fast);
    values[0] = "invalid";
    check(new CadenceOptions(values, new Random(5), false).palette == 0);
  }
}
