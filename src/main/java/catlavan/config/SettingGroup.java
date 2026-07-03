package catlavan.config;

import catlavan.render.FloatShaderUniform;
import catlavan.render.IntUniformShaderArg;
import catlavan.render.ShaderUniform;
import catlavan.render.ShaderUniformIVec4;
import catlavan.render.ShaderUniformVec3;
import catlavan.render.ShaderUniformVec4f;
import catlavan.render.UniformMatrix4fv;
import catlavan.render.UniformVec2i;
import java.util.ArrayList;
import java.util.List;

public class SettingGroup {
   List settings = new ArrayList();

   public void initAll() {
      for (int var1 = 0; var1 < this.settings.size(); var1++) {
         ShaderUniform var2 = (ShaderUniform)this.settings.get(var1);
         var2.ensureCapacity();
      }
   }

   public ShaderUniformVec4f addBooleanSetting(String var1) {
      ShaderUniformVec4f var2 = new ShaderUniformVec4f(var1);
      this.settings.add(var2);
      return var2;
   }

   public UniformVec2i addIntSetting(String var1) {
      UniformVec2i var2 = new UniformVec2i(var1);
      this.settings.add(var2);
      return var2;
   }

   public IntUniformShaderArg addFloatSetting(String var1) {
      IntUniformShaderArg var2 = new IntUniformShaderArg(var1);
      this.settings.add(var2);
      return var2;
   }

   public void setKeyAll(int var1) {
      for (int var2 = 0; var2 < this.settings.size(); var2++) {
         ShaderUniform var3 = (ShaderUniform)this.settings.get(var2);
         var3.useProgram(var1);
      }
   }

   public UniformMatrix4fv addStringSetting(String var1) {
      UniformMatrix4fv var2 = new UniformMatrix4fv(var1);
      this.settings.add(var2);
      return var2;
   }

   public ShaderUniformIVec4 addColorSetting(String var1) {
      ShaderUniformIVec4 var2 = new ShaderUniformIVec4(var1);
      this.settings.add(var2);
      return var2;
   }

   public ShaderUniformVec3 addEnumSetting(String var1) {
      ShaderUniformVec3 var2 = new ShaderUniformVec3(var1);
      this.settings.add(var2);
      return var2;
   }

   public FloatShaderUniform addDoubleSetting(String var1) {
      FloatShaderUniform var2 = new FloatShaderUniform(var1);
      this.settings.add(var2);
      return var2;
   }
}
