package com.jeremykenedy.glasscadence;

import static android.opengl.GLES20.*;

import android.content.Context;
import android.opengl.GLSurfaceView;
import java.io.*;
import java.nio.*;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

final class CadenceRenderer implements GLSurfaceView.Renderer {
  private final Context context;
  private final CadenceOptions options;
  volatile float seconds;
  private int program, timeLocation;
  private FloatBuffer vertices;

  CadenceRenderer(Context context, CadenceOptions options) {
    this.context = context;
    this.options = options;
  }

  private int shader(int type, String file) {
    try (InputStream stream = context.getAssets().open(file)) {
      ByteArrayOutputStream bytes = new ByteArrayOutputStream();
      byte[] chunk = new byte[4096];
      for (int n; (n = stream.read(chunk)) != -1; ) bytes.write(chunk, 0, n);
      int shader = glCreateShader(type);
      glShaderSource(shader, bytes.toString("UTF-8"));
      glCompileShader(shader);
      int[] status = new int[1];
      glGetShaderiv(shader, GL_COMPILE_STATUS, status, 0);
      if (status[0] == 0) throw new IllegalStateException(file + " " + glGetShaderInfoLog(shader));
      return shader;
    } catch (IOException e) {
      throw new IllegalStateException(file, e);
    }
  }

  private int link(String fragment) {
    int p = glCreateProgram();
    int vs = shader(GL_VERTEX_SHADER, "scene.vert"), fs = shader(GL_FRAGMENT_SHADER, fragment);
    glAttachShader(p, vs);
    glAttachShader(p, fs);
    glBindAttribLocation(p, 0, "path");

    glLinkProgram(p);
    glDeleteShader(vs);
    glDeleteShader(fs);
    int[] status = new int[1];
    glGetProgramiv(p, GL_LINK_STATUS, status, 0);
    if (status[0] == 0) throw new IllegalStateException(glGetProgramInfoLog(p));
    glUseProgram(p);
    glUniform1f(glGetUniformLocation(p, "brightness"), options.brightness);
    glUniform1f(glGetUniformLocation(p, "columns"), columns);
    glUniform1f(glGetUniformLocation(p, "palette"), options.palette);
    return p;
  }

  private int columns;

  private void geometry() {
    columns = new int[] {19, 31, 47}[options.density];
    vertices =
        ByteBuffer.allocateDirect(columns * 6 * 16).order(ByteOrder.nativeOrder()).asFloatBuffer();
    int[] corners = {0, 1, 2, 2, 1, 3};
    java.util.Random random = new java.util.Random(191);
    for (int i = 0; i < columns; i++) {
      float phase = random.nextFloat();
      for (int k : corners) vertices.put(k % 2).put(k / 2).put(i).put(phase);
    }
    vertices.position(0);
  }

  @Override
  public void onSurfaceCreated(GL10 gl, EGLConfig config) {
    geometry();
    program = link("scene.frag");
    glEnableVertexAttribArray(0);

    glUniform1f(glGetUniformLocation(program, "rhythm"), options.wave ? 1 : 0);
    timeLocation = glGetUniformLocation(program, "t");
    glUniform1f(glGetUniformLocation(program, "reflections"), options.reflections ? 1 : 0);
  }

  @Override
  public void onSurfaceChanged(GL10 gl, int width, int height) {
    glViewport(0, 0, width, height);
    glUniform2f(glGetUniformLocation(program, "resolution"), width, height);
  }

  @Override
  public void onDrawFrame(GL10 gl) {
    glUniform1f(timeLocation, seconds * options.speed);
    glVertexAttribPointer(0, 4, GL_FLOAT, false, 0, vertices);
    glDrawArrays(GL_TRIANGLES, 0, columns * 6);
  }
}
